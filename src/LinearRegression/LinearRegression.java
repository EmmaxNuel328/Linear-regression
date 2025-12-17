package LinearRegression;

import java.util.ArrayList;
import java.util.List;

public class LinearRegression {
    private int firstNumber;
    private int secondNumber;
    private List<Integer> firstNumbers = new ArrayList<Integer>();
    private List<Integer> secondNumbers = new ArrayList<Integer>();
    private int sumOfx;
    private int sumOfy;
    private int productOfxAndy;
    private List<Integer> productsOfxandy = new ArrayList<Integer>();

    /*public LinearRegression(int firstNumber, int secondNumber) {
        this.firstNumber = firstNumber;
        this.secondNumber = secondNumber;

        firstNumbers.add(firstNumber);
        secondNumbers.add(secondNumber);
        setSumOfx(this.firstNumbers);
        setSumOfy(this.secondNumbers);
        setProductOfxAndy(firstNumber,secondNumber);


    }*/

    void setSumOfx(List<Integer> firstNumbers) {
        this.firstNumbers = firstNumbers;
        for (Integer number : this.firstNumbers) {
            sumOfx += number;

        }
    }

    public int getSumOfx() {
        return sumOfx;
    }

    void setSumOfy(List<Integer> secondNumbers) {
        this.secondNumbers = secondNumbers;
        for (Integer number : this.secondNumbers) {
            sumOfy += number;
        }
    }

    public int getSumOfy() {
        return sumOfy;
    }

    void setProductOfxAndy(int x, int y) {
        this.firstNumber = x;
        this.secondNumber = y;
        productOfxAndy = firstNumber * secondNumber;
    }

    public int getProductOfxAndy() {
        return productOfxAndy;
    }

    void setProductsOfxAndy(List<Integer> firstNumbers, List<Integer> secondNumbers) {
        this.firstNumbers = firstNumbers;
        this.secondNumbers = secondNumbers;

        int index = 0;
        for  (int firstValue : this.firstNumbers) {
            for  (int secondValue : this.secondNumbers) {
                setProductOfxAndy(firstValue, secondValue);

            }
            productsOfxandy.add(productOfxAndy);



        }
    }

    public List<Integer> getProductsOfxandy() {
        return productsOfxandy;
    }
}
