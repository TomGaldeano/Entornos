package manhattanKata;

import com.sun.source.tree.NewArrayTree;

import java.util.ArrayList;

public class Point {
    public static int manhattanDistance(Point a, Point b) {
        return Math.toIntExact(Math.round(Math.sqrt(Math.pow(a.punto.get(0)- b.punto.get(0), 2)) + Math.sqrt(Math.pow(a.punto.get(1) - b.punto.get(1), 2))));
    }
    private ArrayList<Integer> punto;

    public Point(ArrayList<Integer> pnt){
        this.punto = pnt;
    }

}
