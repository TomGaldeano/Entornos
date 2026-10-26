package pruebas;
import manhattanKata.Point;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class Testear {
    @Test
    public void test1(){
        ArrayList<Integer> listA = new ArrayList<Integer>();
        listA.add(0);
        listA.add(0);
        ArrayList<Integer> listB = new ArrayList<Integer>();
        listB.add(2);
        listB.add(2);
        Point a = new Point(listA), b = new Point(listB);
        Assertions.assertNotNull(a);
        Assertions.assertNotNull(b);
        Assertions.assertEquals(Point.manhattanDistance(a,b),4);
    }
    @Test
    public void negativo(){
        ArrayList<Integer> listA = new ArrayList<Integer>();
        listA.add(2);
        listA.add(2);
        ArrayList<Integer> listB = new ArrayList<Integer>();
        listB.add(0);
        listB.add(-5);
        Point a = new Point(listA), b = new Point(listB);
        Assertions.assertNotNull(a);
        Assertions.assertNotNull(b);
        Assertions.assertEquals(Point.manhattanDistance(a,b),9);
    }
    @Test
    public void longitud_lista(){
        ArrayList<Integer> listA = new ArrayList<Integer>();
        listA.add(2);
        ArrayList<Integer> listB = new ArrayList<Integer>();
        listB.add(0);
        listB.add(-5);
        Point a = new Point(listA), b = new Point(listB);
        Exception exception = Assertions.assertThrows(IndexOutOfBoundsException.class,()-> {
            Point.manhattanDistance(a,b);
        });
        Assertions.assertNotNull(a);
        Assertions.assertNotNull(b);
    }
    @Test
    public void valores_raros(){

        Exception exception = Assertions.assertThrows(Exception.class,()-> {
            ArrayList listA = new ArrayList<>();
            listA.add(2);
            listA.add(2.4);
            ArrayList listB = new ArrayList<>();
            listB.add("s");
            listB.add(-5);
            Point a = new Point(listA), b = new Point(listB);
            Point.manhattanDistance(a,b);
        });
    }
}
