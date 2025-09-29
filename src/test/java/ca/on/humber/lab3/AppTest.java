package ca.on.humber.lab3;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

/**
 * Unit test for simple App.
 * Using JUnit 5 (Jupiter)
 */
public class AppTest 
{
    @Test
    @DisplayName("Should answer with true")
    public void shouldAnswerWithTrue()
    {
        assertTrue( true );
    }
    
    @Test
    @DisplayName("Basic arithmetic test")
    public void basicArithmeticTest()
    {
        assertEquals( 4, 2 + 2 );
    }
    
    @Test
    @DisplayName("String concatenation test")
    public void stringConcatenationTest()
    {
        String result = "Hello" + " " + "World";
        assertEquals( "Hello World", result );
    }
}