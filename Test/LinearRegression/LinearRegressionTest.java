package LinearRegression;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LinearRegressionTest {
    LinearRegression lr;
    @BeforeEach
    void setUp() {
        lr = new LinearRegression();
    }
    @Test
    public void xIs123andTheSumIs6Test() {
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(1,2,3));
        lr.setSumOfx(x);
        assertEquals(6, lr.getSumOfx());
    }

    @Test
    public void yIs345andTheSumIs12Test() {
        ArrayList<Integer> y = new ArrayList<Integer>(List.of(3,4,5));
        lr.setSumOfy(y);
        assertEquals(12, lr.getSumOfy());
    }

    @Test
    public void xIs1AndyIs3TheirProductIs3Test() {
        int x = 1;
        int y = 3;
        lr.setProductOfxAndy(x, y);
        assertEquals(3, lr.getProductOfxAndy());
    }

    @Test
    public void xis12andyIs34AndproductOfxAndyIs38Test() {
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(1,2));
        ArrayList<Integer> y = new ArrayList<Integer>(List.of(3,4));
        ArrayList<Integer> xy = new ArrayList<Integer>(List.of(3,8));
        lr.setSumOfx(x);
        lr.setSumOfy(y);
        assertEquals(3, lr.getSumOfx());
        assertEquals(7, lr.getSumOfy());

        lr.setProductsOfxAndy(x,y);
        assertEquals(xy, lr.getProductsOfxandy());
    }



}
