import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.StringTokenizer;

public class Main {

    static class Point {
        double x, y;
        Point(double x, double y) { this.x = x; this.y = y; }
    }

    // Cross product (O->A) x (O->B)
    static double cross(Point O, Point A, Point B) {
        return (A.x - O.x) * (B.y - O.y) - (A.y - O.y) * (B.x - O.x);
    }

    static double dist(Point a, Point b) {
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        return Math.hypot(dx, dy);
    }

    // Andrew's monotone chain convex hull. Returns points in CCW order without repeating first point.
    static Point[] convexHull(Point[] pts) {
        int n = pts.length;
        if (n <= 1) return pts.clone();

        Arrays.sort(pts, new Comparator<Point>() {
            public int compare(Point a, Point b) {
                if (a.x == b.x) return Double.compare(a.y, b.y);
                return Double.compare(a.x, b.x);
            }
        });

        ArrayList<Point> lower = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            while (lower.size() >= 2 && cross(lower.get(lower.size()-2), lower.get(lower.size()-1), pts[i]) <= 0) {
                lower.remove(lower.size()-1);
            }
            lower.add(pts[i]);
        }

        ArrayList<Point> upper = new ArrayList<>();
        for (int i = n-1; i >= 0; i--) {
            while (upper.size() >= 2 && cross(upper.get(upper.size()-2), upper.get(upper.size()-1), pts[i]) <= 0) {
                upper.remove(upper.size()-1);
            }
            upper.add(pts[i]);
        }

        // Concatenate lower and upper to form full hull; omit last point of each because it's duplicated
        lower.remove(lower.size()-1);
        upper.remove(upper.size()-1);
        ArrayList<Point> hull = new ArrayList<>(lower);
        hull.addAll(upper);

        return hull.toArray(new Point[0]);
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();
        int N = Integer.parseInt(fs.next());
        Point[] pts = new Point[N*4];
        for (int i = 0; i < N; i++) {
            double x1 = Double.parseDouble(fs.next());
            double y1 = Double.parseDouble(fs.next());
            double x2 = Double.parseDouble(fs.next());
            double y2 = Double.parseDouble(fs.next());
            double lx = Math.min(x1, x2);
            double rx = Math.max(x1, x2);
            double by = Math.min(y1, y2);
            double ty = Math.max(y1, y2);
            pts[i*4 + 0] = new Point(lx, by);
            pts[i*4 + 1] = new Point(lx, ty);
            pts[i*4 + 2] = new Point(rx, by);
            pts[i*4 + 3] = new Point(rx, ty);
        }

        Point[] hull = convexHull(pts);
        double perim = 0.0;
        int m = hull.length;
        if (m == 0) {
            System.out.println("0.0");
            return;
        }
        for (int i = 0; i < m; i++) {
            perim += dist(hull[i], hull[(i+1)%m]);
        }

        System.out.printf(Locale.ROOT, "%.10f\n", perim);
    }

    // Simple fast scanner using BufferedReader and StringTokenizer
    static class FastScanner {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer("");
        String next() throws IOException {
            while (!st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) return null;
                st = new StringTokenizer(line);
            }
            return st.nextToken();
        }
    }
}
