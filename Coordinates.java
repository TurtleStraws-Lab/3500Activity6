//Moises Gonzalez
//Activity 5
//Date: 09/10/09
//mgonzalez207
//Name: Moises Gonzalez
//Description: Activity 5 Requirements


import java.util.*;
import java.io.*;

// 2D Point class
class Point {
    private int x, y;

    public Point() { this(0, 0); }
    public Point(int x, int y) { this.x = x; this.y = y; }

    public int getX() { return x; }
    public int getY() { return y; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }

    public double distance(Point p) {
        int dx = x - p.x;
        int dy = y - p.y;
        return Math.sqrt(dx*dx + dy*dy);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Point)) return false;
        Point p = (Point) o;
        return x == p.x && y == p.y;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}

// 3D Point class
class Point3D extends Point {
    private int z;

    public Point3D() { this(0,0,0); }
    public Point3D(int x, int y, int z) {
        super(x,y);
        this.z = z;
    }

    public int getZ() { return z; }
    public void setZ(int z) { this.z = z; }

    @Override
    public double distance(Point p) {
        if (!(p instanceof Point3D)) return super.distance(p);
        Point3D other = (Point3D) p;
        int dx = getX() - other.getX();
        int dy = getY() - other.getY();
        int dz = z - other.z;
        return Math.sqrt(dx*dx + dy*dy + dz*dz);
    }

    @Override
    public String toString() {
        return "(" + getX() + "," + getY() + "," + z + ")";
    }
}

// Manager for 2D points
class PointSet {
    private List<Point> points = new ArrayList<>();

    public void loadFromFile(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line=br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] t = line.split("\\s+|,");
                int x = Integer.parseInt(t[0]);
                int y = Integer.parseInt(t[1]);
                points.add(new Point(x,y));
            }
        }
    }

    public List<Point> getPoints() { return points; }

    public List<int[]> minDistancePairs() {
        List<int[]> pairs = new ArrayList<>();
        double min = Double.POSITIVE_INFINITY;
        for (int i=0;i<points.size();i++) {
            for (int j=i+1;j<points.size();j++) {
                double d = points.get(i).distance(points.get(j));
                if (d < min) { min=d; pairs.clear(); pairs.add(new int[]{i,j}); }
                else if (Math.abs(d-min)<1e-9) pairs.add(new int[]{i,j});
            }
        }
        return pairs;
    }

    public List<int[]> maxDistancePairs() {
        List<int[]> pairs = new ArrayList<>();
        double max = Double.NEGATIVE_INFINITY;
        for (int i=0;i<points.size();i++) {
            for (int j=i+1;j<points.size();j++) {
                double d = points.get(i).distance(points.get(j));
                if (d > max) { max=d; pairs.clear(); pairs.add(new int[]{i,j}); }
                else if (Math.abs(d-max)<1e-9) pairs.add(new int[]{i,j});
            }
        }
        return pairs;
    }

    public double largestTriangleArea() {
        double maxArea = 0;
        for (int i=0;i<points.size();i++) {
            for (int j=i+1;j<points.size();j++) {
                for (int k=j+1;k<points.size();k++) {
                    double area = Coordinates.computeTriangleArea(points.get(i), points.get(j), points.get(k));
                    if (area > maxArea) maxArea = area;
                }
            }
        }
        return maxArea;
    }

    public List<int[]> largestTriangleIndices() {
        double maxArea = largestTriangleArea();
        List<int[]> result = new ArrayList<>();
        for (int i=0;i<points.size();i++) {
            for (int j=i+1;j<points.size();j++) {
                for (int k=j+1;k<points.size();k++) {
                    double area = Coordinates.computeTriangleArea(points.get(i), points.get(j), points.get(k));
                    if (Math.abs(area-maxArea)<1e-9) result.add(new int[]{i,j,k});
                }
            }
        }
        return result;
    }
}

// Manager for 3D points
class PointSet3D {
    private List<Point3D> points = new ArrayList<>();

    public void loadFromFile(String filename) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line=br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] t = line.split("\\s+|,");
                int x = Integer.parseInt(t[0]);
                int y = Integer.parseInt(t[1]);
                int z = Integer.parseInt(t[2]);
                points.add(new Point3D(x,y,z));
            }
        }
    }

    public List<Point3D> getPoints() { return points; }

    public List<int[]> minDistancePairs() {
        List<int[]> pairs = new ArrayList<>();
        double min = Double.POSITIVE_INFINITY;
        for (int i=0;i<points.size();i++) {
            for (int j=i+1;j<points.size();j++) {
                double d = points.get(i).distance(points.get(j));
                if (d < min) { min=d; pairs.clear(); pairs.add(new int[]{i,j}); }
                else if (Math.abs(d-min)<1e-9) pairs.add(new int[]{i,j});
            }
        }
        return pairs;
    }

    public List<int[]> maxDistancePairs() {
        List<int[]> pairs = new ArrayList<>();
        double max = Double.NEGATIVE_INFINITY;
        for (int i=0;i<points.size();i++) {
            for (int j=i+1;j<points.size();j++) {
                double d = points.get(i).distance(points.get(j));
                if (d > max) { max=d; pairs.clear(); pairs.add(new int[]{i,j}); }
                else if (Math.abs(d-max)<1e-9) pairs.add(new int[]{i,j});
            }
        }
        return pairs;
    }

    public double largestTriangleArea() {
        double maxArea = 0;
        for (int i=0;i<points.size();i++) {
            for (int j=i+1;j<points.size();j++) {
                for (int k=j+1;k<points.size();k++) {
                    double area = Coordinates.computeTriangleArea(points.get(i), points.get(j), points.get(k));
                    if (area > maxArea) maxArea = area;
                }
            }
        }
        return maxArea;
    }

    public List<int[]> largestTriangleIndices() {
        double maxArea = largestTriangleArea();
        List<int[]> result = new ArrayList<>();
        for (int i=0;i<points.size();i++) {
            for (int j=i+1;j<points.size();j++) {
                for (int k=j+1;k<points.size();k++) {
                    double area = Coordinates.computeTriangleArea(points.get(i), points.get(j), points.get(k));
                    if (Math.abs(area-maxArea)<1e-9) result.add(new int[]{i,j,k});
                }
            }
        }
        return result;
    }
}

// Helper class for triangle area
public class Coordinates {
    public static double computeTriangleArea(Point p1, Point p2, Point p3) {
        double a = p1.distance(p2);
        double b = p2.distance(p3);
        double c = p3.distance(p1);
        double s = (a+b+c)/2;
        return Math.sqrt(s*(s-a)*(s-b)*(s-c));
    }

    public static double computeTriangleArea(Point3D p1, Point3D p2, Point3D p3) {
        double a = p1.distance(p2);
        double b = p2.distance(p3);
        double c = p3.distance(p1);
        double s = (a+b+c)/2;
        return Math.sqrt(s*(s-a)*(s-b)*(s-c));
    }
}

