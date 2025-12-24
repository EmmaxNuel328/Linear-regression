package LinearRegression;

import java.util.ArrayList;
import java.util.List;

public class LinearRegression {
    private int firstNumber;
    private int secondNumber;
    private List<Integer> firstNumbers = new ArrayList<Integer>();
    private List<Integer> secondNumbers = new ArrayList<Integer>();
    private List<Integer> squareOfFirstNumbers = new ArrayList<Integer>();
    private int sumOfFirstNumber;
    private int sumOfSecondNumber;
    private int sumOfSquareOfx;
    private int productOfxAndy;
    private List<Integer> productsOfxandy = new ArrayList<Integer>();
    int numberOfProducts;
    private int count;
    private int sumOfxy;
    private int squareOfaNumber;
    private int M;
    private int B;


    void setSumOfFirstNumber(List<Integer> firstNumbers) {
        this.firstNumbers = firstNumbers;
        for (Integer number : this.firstNumbers) {
            sumOfFirstNumber += number;
        }
    }

    public int getSumOfFirstNumber() {
        return sumOfFirstNumber;
    }

    void setSumOfSecondNumber(List<Integer> secondNumbers) {
        this.secondNumbers = secondNumbers;
        for (Integer number : this.secondNumbers) {
            sumOfSecondNumber += number;
        }
    }

    public int getSumOfSecondNumber() {
        return sumOfSecondNumber;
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
       while(count < firstNumbers.size()) {
           setProductOfxAndy(firstNumbers.get(count), secondNumbers.get(count));
           count++;
           numberOfProducts =  firstNumbers.size();
           productsOfxandy.add(productOfxAndy);
       }
    }

    public List<Integer> getProductsOfxandy() {
        return productsOfxandy;
    }

    void setSumOfxy(List<Integer> productsOfxy) {
       this.productsOfxandy = productsOfxy;
       for (int number : this.productsOfxandy) {
           sumOfxy += number;
       }
    }

    public int getSumOfxy() {
        return sumOfxy;
    }

    void setSquareOfAnumber(int firstNumber) {
        squareOfaNumber = firstNumber  * firstNumber;
    }

    public int getSquareOfaNumber() {
        return squareOfaNumber;
    }

    public void setSquareOfx(List<Integer> firstNumbers) {
        this.firstNumbers = firstNumbers;
        for (int number : this.firstNumbers) {
            setSquareOfAnumber(number);
            squareOfFirstNumbers.add(squareOfaNumber);
        }
    }

    public List<Integer> getSquareOfx() {
        return squareOfFirstNumbers;
    }

    public int getSumOfSquareOfx(List<Integer> squareOfFirstNumbers) {
        this.squareOfFirstNumbers =  squareOfFirstNumbers;
        for (Integer number : this.squareOfFirstNumbers) {
            sumOfSquareOfx += number;
        }
        return sumOfSquareOfx;
    }

    public void setM(int numberOfProducts, int sumOfFirstNumber, int sumOfSecondNumber,int sumOfxy,int sumOfSquareOfx) {
        this.numberOfProducts = numberOfProducts;
        this.sumOfFirstNumber = sumOfFirstNumber;
        this.sumOfSecondNumber = sumOfSecondNumber;
        this.sumOfSquareOfx = sumOfSquareOfx;
        this.sumOfxy = sumOfxy;
        M = ((this.numberOfProducts * this.sumOfxy) - (sumOfFirstNumber) * (sumOfSecondNumber))/((firstNumbers.size() * sumOfSquareOfx) - (sumOfFirstNumber * sumOfFirstNumber));
    }

    public double getM() {
        System.out.println(M);
        return M;
    }


    public void setB(){
        B = (sumOfSecondNumber - (M * sumOfFirstNumber)) /(firstNumbers.size());
    }

    public double getB(){
        System.out.println(B);
        return B;
    }
    public String toString(){
        System.out.println("y = " + M + "x + " + B);
        return "y = " + M + "x + " + B;
    }

}
