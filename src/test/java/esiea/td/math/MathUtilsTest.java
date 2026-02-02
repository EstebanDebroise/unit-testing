package esiea.td;
import esiea.td.math.MathUtils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class MathUtilsTest{
    @ParameterizedTest
    @CsvSource({
        "3, 4",
        "0, 0",
        "-8, -6",
        "-4, 0"
    })
    public void Ints_AdditionResults_AreCorrect(int firstValue, int secondValue){
        // Arrange
        int cSharpSum = firstValue + secondValue;

        // Act
        int ourSum = MathUtils.Add(firstValue, secondValue);

        // Assert
        assertEquals(cSharpSum, ourSum);
    }
    @ParameterizedTest
    @CsvSource({
        "2.5, 4.5",
        "0.0, 0.0",
        "-3.5, -6.5",
        "-4.0, 0.0"
    })
    public void Floats_AdditionResults_AreCorrect(float firstValue, float secondValue){
        // Arrange
        float cSharpSum = firstValue + secondValue;
        // Act
        float ourSum = MathUtils.Add(firstValue, secondValue);
        // Assert
        assertEquals(cSharpSum, ourSum);
    }

    @ParameterizedTest
    @CsvSource({
        "5, 3",
        "0, 0",
        "-2, -6",
        "-4, 0"
    })
    public void Int_SubtractionResults_AreCorrect(int firstValue, int secondValue){
        // Arrange
        int cSharpDifference = firstValue - secondValue;
        // Act
        int ourDifference = MathUtils.Subtract(firstValue, secondValue);
        // Assert
        assertEquals(cSharpDifference, ourDifference);
    }

    @ParameterizedTest
    @CsvSource({
        "5.5, 2.5",
        "0.0, 0.0",
        "-3.5, -6.5",
        "-4.0, 0.0"
    })
    public void Float_SubtractionResults_AreCorrect(float firstValue, float secondValue){
        // Arrange
        float cSharpDifference = firstValue - secondValue;
        // Act
        float ourDifference = MathUtils.Subtract(firstValue, secondValue);
        // Assert
        assertEquals(cSharpDifference, ourDifference);
    }

    @ParameterizedTest
    @CsvSource({
        "3, 4",
        "0, 5",
        "-2, -6",
        "-4, 0"
    })
    public void Int_MultiplicationResults_AreCorrect(int firstValue, int secondValue){
        // Arrange
        int cSharpProduct = firstValue * secondValue;
        // Act
        int ourProduct = MathUtils.Multiply(firstValue, secondValue);
        // Assert
        assertEquals(cSharpProduct, ourProduct);
    }

    @ParameterizedTest
    @CsvSource({
        "3.5, 2.0",
        "0.0, 0.0",
        "-3.5, -6.5",
        "-4.0, 0.0"
    })
    public void Float_MultiplicationResults_AreCorrect(float firstValue, float secondValue){
        // Arrange
        float cSharpProduct = firstValue * secondValue;
        // Act
        float ourProduct = MathUtils.Multiply(firstValue, secondValue);
        // Assert
        assertEquals(cSharpProduct, ourProduct);
    }

    @ParameterizedTest
    @CsvSource({
        "15, 3",
        "10, 2",
        "-20, -4",
        "-8, 2"
    })
    public void Int_DivisionResults_AreCorrect(int firstValue, int secondValue){
        // Arrange
        float cSharpQuotient = (float) firstValue / secondValue;
        // Act
        float ourQuotient = MathUtils.Divide(firstValue, secondValue);
        // Assert
        assertEquals(cSharpQuotient, ourQuotient);
    }

    @ParameterizedTest
    @CsvSource({
        "7.5, 2.5"
    })
    public void Float_DivisionResults_AreCorrect(float firstValue, float secondValue){
        // Arrange
        float cSharpQuotient = firstValue / secondValue;

        // Act
        float ourQuotient = MathUtils.Divide(firstValue, secondValue);

        // Assert
        assertEquals(cSharpQuotient, ourQuotient);
    }

    @ParameterizedTest
    @CsvSource({
        "10, 0"
    })
    public void Int_DivisionByZero_ThrowsArithmeticException(int dividend, int divisor){
        // Act & Assert
        assertThrows(ArithmeticException.class, () -> MathUtils.Divide(dividend, divisor));
    }
    @ParameterizedTest
    @CsvSource({
        "7.5, 0.0"
    })
    public void Float_DivisionByZero_ThrowsArithmeticException(float dividend, float divisor){
        // Act & Assert
        assertThrows(ArithmeticException.class, () -> MathUtils.Divide(dividend, divisor));
    }

}