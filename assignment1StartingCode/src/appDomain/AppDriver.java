package appDomain;

import shapes.*;
import utilities.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.Scanner;

public class AppDriver {

    public static void main(String[] args) {
        // Parse command line arguments
        String filePath = null;
        char sortType = 'h';    // default to height
        char sortAlgo = 'b';    // default bubble sort

        for (int i = 0; i < args.length; i++) {
            String arg = args[i].toLowerCase();
            if (arg.startsWith("-f")) {
                filePath = arg.substring(2);
            } else if (arg.startsWith("-t")) {
                sortType = arg.charAt(2);
            } else if (arg.startsWith("-s")) {
                sortAlgo = arg.charAt(2);
            }
        }

        if (filePath == null) {
            System.err.println("ERROR: Missing input file (-f option).");
            return;
        }

        // Read shapes from file
        Shape[] shapes = null;
        try {
            shapes = loadShapesFromFile(filePath);
        } catch (Exception e) {
            System.err.println("ERROR reading shapes file: " + e.getMessage());
            return;
        }

        // Select comparator or rely on Comparable (height)
        Comparator<Shape> comparator = null;
        switch (sortType) {
            case 'a':  // base area
                comparator = new BaseAreaComparator();
                break;
            case 'v':  // volume
                comparator = new VolumeComparator();
                break;
            case 'h':  // height (natural order)
            default:
                comparator = null;  // use Comparable (compareTo)
        }

        // Perform sorting and timing
        long startTime = System.currentTimeMillis();

        switch (sortAlgo) {
            case 'b':
                Sort.bubbleSort(shapes, comparator);
                break;
            case 's':
                Sort.selectionSort(shapes, comparator);
                break;
            case 'i':
                Sort.insertionSort(shapes, comparator);
                break;
            case 'm':
                Sort.mergeSort(shapes, comparator);
                break;
            case 'q':
                Sort.quickSort(shapes, comparator);
                break;
//            case 'z':
//                SortingAlgorithms.yourChosenSort(shapes, comparator);
//                break;
            default:
                System.err.println("Unknown sorting algorithm option: " + sortAlgo);
                return;
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Sorting time: " + (endTime - startTime) + " ms");

        // Output first, last, and every 1000th shape
        printSelectedShapes(shapes);
    }

    private static Shape[] loadShapesFromFile(String filePath) throws Exception {
        File file = new File(filePath);
        Scanner scanner = new Scanner(file);

        int numShapes = scanner.nextInt();
        Shape[] shapes = new Shape[numShapes];

        for (int i = 0; i < numShapes; i++) {
            String shapeType = scanner.next();

            switch (shapeType.toLowerCase()) {
                case "cylinder":
                case "cone": {
                    double height = scanner.nextDouble();
                    double radius = scanner.nextDouble();
                    if (shapeType.equalsIgnoreCase("cylinder")) {
                        shapes[i] = new Cylinder(height, radius);
                    } else {
                        shapes[i] = new Cone(height, radius);
                    }
                    break;
                }
                case "pyramid": {
                    double height = scanner.nextDouble();
                    double edge = scanner.nextDouble();
                    shapes[i] = new Pyramid(height, edge);
                    break;
                }
                case "squareprism":
                case "triangularprism":
                case "pentagonalprism":
                case "octagonalprism": {
                    double height = scanner.nextDouble();
                    double edge = scanner.nextDouble();
                    switch (shapeType.toLowerCase()) {
                        case "squareprism":
                            shapes[i] = new SquarePrism(height, edge);
                            break;
                        case "triangularprism":
                            shapes[i] = new TriangularPrism(height, edge);
                            break;
                        case "pentagonalprism":
                            shapes[i] = new PentagonalPrism(height, edge);
                            break;
                        case "octagonalprism":
                            shapes[i] = new OctagonalPrism(height, edge);
                            break;
                    }
                    break;
                }
                default:
                    throw new IllegalArgumentException("Unknown shape type: " + shapeType);
            }
        }

        scanner.close();
        return shapes;
    }

    private static void printSelectedShapes(Shape[] shapes) {
        int n = shapes.length;
        if (n == 0) {
            System.out.println("No shapes to display.");
            return;
        }

        // Print first shape
        System.out.println("First shape: " + shapes[0]);

        // Print every 1000th shape (if any)
        for (int i = 1000; i < n; i += 1000) {
            System.out.println("Shape " + i + ": " + shapes[i]);
        }

        // Print last shape
        System.out.println("Last shape: " + shapes[n - 1]);
    }
}
