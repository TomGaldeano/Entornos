package manhattanKata;

public class Point {
    public static int manhattanDistance(Point a, Point b) {
        return 0;
    }
    private int[] punto = {0,0};
    public Point(int x, int y){
        this.punto[0] = x;
        this.punto[1] = y;
    }

    public int[] getPunto(){
        return this.punto;
    }
}
