package esiea.td;
import esiea.td.vector3d.Vector3D;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class Vector3DTest{
    @Test
    public void Vector3D_DotProduct_IsCorrect(){
        // Arrange
        Vector3D vectorA = new Vector3D(1.0, 2.0, 3.0);
        Vector3D vectorB = new Vector3D(4.0, -5.0, 6.0);

        double expectedDotProduct = 12.0; // 1*4 + 2*(-5) + 3*6

        // Act
        double actualDotProduct = vectorA.Dot(vectorB);

        // Assert
        assertEquals(expectedDotProduct, actualDotProduct, 1e-9);
    }

    @Test
    public void Vector3D_CrossProduct_IsCorrect(){
        // Arrange
        Vector3D vectorA = new Vector3D(1.0, 2.0, 3.0);
        Vector3D vectorB = new Vector3D(4.0, 5.0, 6.0);
        Vector3D resultVector = new Vector3D();

        double expectedX = -3.0; // 2*6 - 3*5
        double expectedY = 6.0;  // 3*4 - 1*6
        double expectedZ = -3.0; // 1*5 - 2*4
        // Act
        resultVector.Cross(vectorA, vectorB);
        // Assert
        assertEquals(expectedX, resultVector.getX(), 1e-9);
        assertEquals(expectedY, resultVector.getY(), 1e-9);
        assertEquals(expectedZ, resultVector.getZ(), 1e-9);
    }

    @Test
    public void Vector3D_Length_IsCorrect(){
        // Arrange
        Vector3D vector = new Vector3D(3.0, 4.0, 12.0);
        double expectedLength = 13.0; // sqrt(3^2 + 4^2 + 12^2)
        // Act
        double actualLength = vector.Length();
        // Assert
        assertEquals(expectedLength, actualLength, 1e-9);
    }
        
}
