package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
    assertEquals(8.0f, result);
  }

  @Test // Implemented token loop where expression is split into tokens, and loop iterates
        // through the tokens. It checks with parsefloat if token is numeric or an operator using
        // 'NumberFormatException'. Added return."
  public void testSubtraction() throws BadType, EmptyStackException {
    float result = RevPolishCalc.evaluatePostfix("7 3 -");
    assertEquals(4.0f, result);
  }

  @Test // Added case "*" for getSymbol and case "TIME" in perform operation in order to pass.
  public void testMultiplication() throws BadType, EmptyStackException {
    float result = RevPolishCalc.evaluatePostfix("5 3 *");
    assertEquals(15.0f, result);
  }

  @Test // Added case "/" for getSymbol and case "DIVIDE" in perform operation. Also needed to add
        // an if statement for non divisible by 0 to pass test as it was making multiplication test
        // fail before
        // without it.
  public void testDivision() throws BadType, EmptyStackException {
    float result = RevPolishCalc.evaluatePostfix("15 3 /");
    assertEquals(5.0f, result);
  }

  @Test // Added test to check if division by 0 if statement is working in order to prevent it.
  public void testDivisionByZero() {
    assertThrows(ArithmeticException.class, () -> {
      RevPolishCalc.evaluatePostfix("5 0 /");
    });
  }

  @Test // Added test for complex postfix expression is functioning well and gives the desired output.
  public void testComplexPostfixEvaluation() throws BadType, EmptyStackException {
    float result = RevPolishCalc.evaluatePostfix("5 6 7 + * 2 -");
    assertEquals(63.0f, result);
  }
}


