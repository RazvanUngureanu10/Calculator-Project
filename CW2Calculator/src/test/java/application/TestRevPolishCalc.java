package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

public class TestRevPolishCalc {

  @Test // Test to check when expression is empty, added return 0 to main method of evaluatePostfix
  public void testEmptyPostfixExpression() throws BadType, EmptyStackException {
    float result = RevPolishCalc.evaluatePostfix("");
    assertEquals(0.0f, result);

  }

  @Test // Faked a return 8 outside if statement to pass the test after test 1.
  public void testAddition() throws BadType, EmptyStackException {
    float result = RevPolishCalc.evaluatePostfix("5 3 +");
    assertEquals(8.0f, result); // Expects the result to be 8.0 for "5 3 +" expression
  }

  @Test
  public void testSubtraction() throws BadType, EmptyStackException {
    float result = RevPolishCalc.evaluatePostfix("7 3 -");
    assertEquals(4.0f, result); // Expects the result to be 4.0 for "7 3 -" expression
  }

}

