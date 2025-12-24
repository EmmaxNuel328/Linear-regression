package LinearRegression;
import java.util.ArrayList;
import java.util.List;

public class LinearRegressionCompilation extends LinearRegression {

    public LinearRegressionCompilation(List<Integer> firstNumbers, List<Integer> secondNumbers) {
        setSumOfFirstNumber(firstNumbers);
        setSumOfSecondNumber(secondNumbers);
        setProductsOfxAndy(firstNumbers, secondNumbers);
        setSquareOfx(firstNumbers);

        setSumOfxy(getProductsOfxandy());
        setM(numberOfProducts,getSumOfFirstNumber(),getSumOfSecondNumber(),getSumOfxy(),getSumOfSquareOfx());
        System.out.println("M = " + getM());
        setB();
        System.out.println("B = " + getB());
    }

}
