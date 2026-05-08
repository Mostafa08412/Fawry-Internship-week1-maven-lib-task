package org.mylibs;

public class Calculator {

    public double Add(double firstNum , double secondNum) {

        return firstNum+secondNum;
    }


    public double Subtract(double firstNum , double secondNum){

        return  firstNum-secondNum;
    }


    public double Divide(double firstNum , double secondNum){

        if(secondNum != 0)
            return  firstNum-secondNum;
        else
            return 0;
    }



}
