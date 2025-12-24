package LinearRegression;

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
    public void xIs1_2_3andTheSumIs6Test() {
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(1,2,3));
        lr.setSumOfFirstNumber(x);
        assertEquals(6, lr.getSumOfFirstNumber());
    }

    @Test
    public void yIs3_4_5andTheSumIs12Test() {
        ArrayList<Integer> y = new ArrayList<Integer>(List.of(3,4,5));
        lr.setSumOfSecondNumber(y);
        assertEquals(12, lr.getSumOfSecondNumber());
    }

    @Test
    public void xIs1AndyIs3TheirProductIs3Test() {
        int x = 1;
        int y = 3;
        lr.setProductOfxAndy(x, y);
        assertEquals(3, lr.getProductOfxAndy());
    }

    @Test
    public void xis1_2andyIs3_4AndProductOfxAndyIs3_8Test() {
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(1,2));
        ArrayList<Integer> y = new ArrayList<Integer>(List.of(3,4));
        ArrayList<Integer> xy = new ArrayList<Integer>(List.of(3,8));
        lr.setSumOfFirstNumber(x);
        lr.setSumOfSecondNumber(y);
        assertEquals(3, lr.getSumOfFirstNumber());
        assertEquals(7, lr.getSumOfSecondNumber());

        lr.setProductsOfxAndy(x,y);
        assertEquals(xy, lr.getProductsOfxandy());
    }

    @Test
    public void xIs1_2andyIs3_4AndProductOfxAndyIs3_8sumOfxyIs11Test() {
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(1,2));
        ArrayList<Integer> y = new ArrayList<Integer>(List.of(3,4));
        ArrayList<Integer> xy = new ArrayList<Integer>(List.of(3,8));
        lr.setSumOfFirstNumber(x);
        lr.setSumOfSecondNumber(y);
        assertEquals(3, lr.getSumOfFirstNumber());
        assertEquals(7, lr.getSumOfSecondNumber());


        lr.setProductsOfxAndy(x,y);
        assertEquals(xy, lr.getProductsOfxandy());


        lr.setSumOfxy(xy);
        assertEquals(11, lr.getSumOfxy());
    }

    @Test
    public void xIs2AndSquareOfxIs4Test(){
        int x = 2;
        lr.setSquareOfAnumber(x);
        assertEquals(4,lr.getSquareOfaNumber());
    }

    @Test
    public void xIs2_3AndSquareOfxIs4_9Test(){
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(2,3));
        ArrayList<Integer> squareOfx = new ArrayList<Integer>(List.of(4,9));
        lr.setSquareOfx(x);
        assertEquals(squareOfx, lr.getSquareOfx());
    }

    @Test
    public void xIs2_3AndSquareOfxIs4_9SumOfSquareIs13Test(){
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(2,3));
        ArrayList<Integer> squareOfx = new ArrayList<Integer>(List.of(4,9));
        int sumOfSquareOfx = 13;
        assertEquals(sumOfSquareOfx, lr.getSumOfSquareOfx(squareOfx));
    }

    @Test
    public void mGivesCorrectValues(){
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(2,4,6,8));
        ArrayList<Integer> y = new ArrayList<Integer>(List.of(50,60,70,80));



        lr.setSumOfFirstNumber(x);
        lr.setSumOfSecondNumber(y);
        assertEquals(20, lr.getSumOfFirstNumber());
        assertEquals(260, lr.getSumOfSecondNumber());

        lr.setProductsOfxAndy(x,y);
        ArrayList<Integer> xy = new ArrayList<Integer>(List.of(100,240,420,640));
        assertEquals(xy, lr.getProductsOfxandy());

        lr.setSumOfxy(lr.getProductsOfxandy());
        assertEquals(1400, lr.getSumOfxy());

        lr.setSquareOfx(x);
        ArrayList<Integer> squareOfx = new ArrayList<Integer>(List.of(4,16,36,64));
        assertEquals(squareOfx, lr.getSquareOfx());

        assertEquals(120, lr.getSumOfSquareOfx(lr.getSquareOfx()));

        lr.setM();
        lr.setB();
        assertEquals(5,lr.getM());
        assertEquals(40,lr.getB());
        lr.toString();


    }

    @Test
    public void Test(){
        ArrayList<Integer> x = new ArrayList<Integer>(List.of(2,4,6,8));
        ArrayList<Integer> y = new ArrayList<Integer>(List.of(50,60,70,80));
        LinearRegressionCompilation lrc = new LinearRegressionCompilation(x,y);

    }






}
