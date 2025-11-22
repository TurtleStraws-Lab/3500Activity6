//Moises Gonzalez
//Activity 5
//Date: 09/10/09
//mgonzalez207
//Name: Moises Gonzalez
//Description: Activity 5 Requirements



import java.util.*;

public class MainCoordinates {
    public static void main(String[] args) throws Exception {

        // ********** Testing 2D Points **********
        System.out.println("\nTesting 2D Points:");
        System.out.println("******************");

        PointSet set2D = new PointSet();
        set2D.loadFromFile("2dinputpoint.txt");
        List<Point> pts2D = set2D.getPoints();

        // Print first 4 points only (example)
        Point p1 = pts2D.get(0);
        Point p2 = pts2D.get(1);
        Point p3 = pts2D.get(2);
        Point p4 = pts2D.get(3);

        System.out.println("\nObjects (Points) created from Point class:");
        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
        System.out.println("p3: " + p3);
        System.out.println("p4: " + p4);

        System.out.println("\nComparing Points:");
        System.out.println("p1 == p1? " + (p1 == p1));
        System.out.println("p1 == p2? " + (p1 == p2));
        System.out.println("p2 == p3? " + (p2 == p3));
        System.out.println("p1 == p4? " + (p1 == p4));

        System.out.println("\nThe distance between p1 and p2 is: " + p1.distance(p2));

        // Update coordinates
        System.out.println("\nSetting new coordinates for point 1:");
        p1.setX(-99);
        p1.setY(-1);
        System.out.println("p1: " + p1);

        System.out.println("\nChanging some values at the object level:");
        p1.setX(5);
        p1 = new Point(7,8);
        System.out.println("p1: " + p1);
        System.out.println("p4: " + p4);
        System.out.println("p1.equals(p1)? " + p1.equals(p1));
        System.out.println("p1.equals(p2)? " + p1.equals(p2));
        System.out.println("p2.equals(p3)? " + p2.equals(p3));
        System.out.println("p1.equals(p4)? " + p1.equals(p4));

        // Closest Points
        System.out.println("\nClosest Points:");
        System.out.println("--------------");
        double min2D = pts2D.get(set2D.minDistancePairs().get(0)[0]).distance(
                pts2D.get(set2D.minDistancePairs().get(0)[1]));
        System.out.println("All points closest to each other at a minimum distance of " + min2D + " are:");
        for (int[] pair : set2D.minDistancePairs()) {
            System.out.println(pts2D.get(pair[0]) + ", " + pts2D.get(pair[1]));
        }

        // Farthest Points
        System.out.println("\nFarthest Points:");
        System.out.println("---------------");
        double max2D = pts2D.get(set2D.maxDistancePairs().get(0)[0]).distance(
                pts2D.get(set2D.maxDistancePairs().get(0)[1]));
        System.out.println("All points farthest to each other at a maximum distance of " + max2D + " are:");
        for (int[] pair : set2D.maxDistancePairs()) {
            System.out.println(pts2D.get(pair[0]) + ", " 
                    + pts2D.get(pair[1]));
        }

        // Largest Triangle
        System.out.println("\nLargest Triangle Area:");
        System.out.println("---------------------");
        double area2D = set2D.largestTriangleArea();
        System.out.println("All points from all triangles of maximum area of " 
                + area2D + " are:");
        for (int[] tri : set2D.largestTriangleIndices()) {
            System.out.println(pts2D.get(tri[0]) + ", " + pts2D.get(tri[1]) 
                    + ", " + pts2D.get(tri[2]));
        }

        // ********** Testing 3D Points **********
        System.out.println("\n\nTesting 3D Points:");
        System.out.println("******************");

        PointSet3D set3D = new PointSet3D();
        set3D.loadFromFile("3dinputpoint.txt");
        List<Point3D> pts3D = set3D.getPoints();

        Point3D p3d1 = pts3D.get(0);
        Point3D p3d2 = pts3D.get(1);
        Point3D p3d3 = pts3D.get(2);
        Point3D p3d4 = pts3D.get(3);

        System.out.println("\nObjects (Points) created from Point3D class:");
        System.out.println("p1: " + p3d1);
        System.out.println("p2: " + p3d2);
        System.out.println("p3: " + p3d3);
        System.out.println("p4: " + p3d4);

        System.out.println("\nComparing Point3Ds:");
        System.out.println("p1 == p1? " + (p3d1 == p3d1));
        System.out.println("p1 == p3d2? " + (p3d1 == p3d2));
        System.out.println("p3d2 == p3d3? " + (p3d2 == p3d3));
        System.out.println("p3d1 == p3d4? " + (p3d1 == p3d4));

        System.out.println("\nThe distance between p1 and p2 is: " 
                + p3d1.distance(p3d2));

        System.out.println("\nSetting new coordinates for Point3D 1:");
        p3d1.setX(-99);
        p3d1.setY(-1);
        p3d1.setZ(3);
        System.out.println("p1: " + p3d1);

        System.out.println("\nChanging some values at the object level:");
        p3d1.setX(10);
        p3d1.setY(11);
        p3d1.setZ(12);
        System.out.println("p1: " + p3d1);
        System.out.println("p4: " + p3d4);
        System.out.println("p1.equals(p1)? " + p3d1.equals(p3d1));
        System.out.println("p1.equals(p3d2)? " + p3d1.equals(p3d2));
        System.out.println("p3d2.equals(p3d3)? " + p3d2.equals(p3d3));
        System.out.println("p1.equals(p3d4)? " + p3d1.equals(p3d4));

        // Closest Points 3D
        System.out.println("\nClosest Points:");
        System.out.println("***************");
        double min3D = pts3D.get(set3D.minDistancePairs().get(0)[0]).distance(
                pts3D.get(set3D.minDistancePairs().get(0)[1]));
        System.out.println("All points closest to each other at a minimum distance of " 
                + min3D + " are:");
        for (int[] pair : set3D.minDistancePairs()) {
            System.out.println(pts3D.get(pair[0]) + ", " + pts3D.get(pair[1]));
        }

        // Farthest Points 3D
        System.out.println("\nFarthest Points:");
        System.out.println("***************");
        double max3D = pts3D.get(set3D.maxDistancePairs().get(0)[0]).distance(
                pts3D.get(set3D.maxDistancePairs().get(0)[1]));
        System.out.println("All points farthest to each other at a maximum distance of " 
                + max3D + " are:");
        for (int[] pair : set3D.maxDistancePairs()) {
            System.out.println(pts3D.get(pair[0]) + ", " + pts3D.get(pair[1]));
        }

        // Largest Triangle 3D
        System.out.println("\nLargest Triangle Area:");
        System.out.println("---------------------");
        double area3D = set3D.largestTriangleArea();
        System.out.println("All points from all 3D triangles of maximum area of " 
                + area3D + " are:");
        for (int[] tri : set3D.largestTriangleIndices()) {
            System.out.println(pts3D.get(tri[0]) + ", " + pts3D.get(tri[1]) + 
                    ", " + pts3D.get(tri[2]));
        }
    }
}

