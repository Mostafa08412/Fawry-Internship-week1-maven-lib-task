
import org.mylibs.Calculator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class CalculatorTest {


    Calculator calculator;

    @Test
    public  void GivenValidInputsWhenAddThenReturnExpected(){

        //Arrange
        double num1 = 5;
        double num2 = 10;


        //Act
        calculator = new Calculator();

        double result = calculator.Add(num1,num2);


        //Assert
        Assertions.assertEquals(15,result);


    }

    @Test
    public  void GivenValidInputsWhenSubThenReturnExpected(){

        //Arrange
        double num1 = 5;
        double num2 = 10;


        //Act
        calculator = new Calculator();

        double result = calculator.Subtract(num1,num2);


        //Assert
        Assertions.assertEquals(-5,result);


    }

    @Test
    public  void GivenSecondNumberZeroWhenDivideThenReturnZero(){

        //Arrange
        double num1 = 10;
        double num2 = 0;


        //Act
        calculator = new Calculator();

        double result = calculator.Divide(num1,num2);


        //Assert
        Assertions.assertEquals(0,result);


    }



}
