package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

public class TestStandardCalc {

  @Test // Added evaluateInfix method in new StandardCalc class to handle single number
  // expressions and return value directly
  void testEvaluateInfixSingleNumber() throws InvalidExpression, EmptyStackException, BadType {
    float result = StandardCalc.evaluateInfix("5");
    assertEquals(5, result);
  }

  @Test // Added functionality to handle addition between two operands by implementing
  // addition. Using tokens to split expression into operands and operators and identifying
  // operator. Implemented addition.
  void testEvaluateInfixSimpleAddition() throws InvalidExpression, EmptyStackException, BadType {
    float resultAddition = StandardCalc.evaluateInfix("5 + 3");
    assertEquals(8, resultAddition);
  }

  @Test // Added elseif statement to handle subtraction operation
  void testEvaluateInfixSimpleSubtraction() throws InvalidExpression, EmptyStackException, BadType {
    float resultSubtraction = StandardCalc.evaluateInfix("5 - 3");
    assertEquals(2, resultSubtraction);
  }

  @Test // Refactored to different method of evaluateInfix using numStack and OpStack.
        // Handles multiplication operation.Implemented new methods such as precendance, isOperator
        // and perform operation.
  void testEvaluateInfixSimpleMultiplication()
      throws InvalidExpression, EmptyStackException, BadType {
    float resultMultiplication = StandardCalc.evaluateInfix("5 * 3");
    assertEquals(15, resultMultiplication);
  }

  @Test // Test Handles division operation,
  void testEvaluateInfixSimpleDivision() throws InvalidExpression, EmptyStackException, BadType {
    float resultDivision = StandardCalc.evaluateInfix("6 / 2");
    assertEquals(3, resultDivision);
  }

  @Test // Test Handles multiple operations (addition and subtraction)
  void testEvaluateInfixMultipleOperations()
      throws InvalidExpression, EmptyStackException, BadType {
    float resultMultiple = StandardCalc.evaluateInfix("5 + 3 - 2");
    assertEquals(6, resultMultiple);
  }

  @Test // Test Handles operations with brackets
  void testEvaluateInfixParentheses() throws InvalidExpression, EmptyStackException, BadType {
    float resultParentheses = StandardCalc.evaluateInfix("( 5 + 3 ) * 2");
    assertEquals(16, resultParentheses);
  }

  @Test // Tests for division by 0, refactored in evaluateInfix method
  void testEvaluateInfixDivisionByZero() {
    assertThrows(InvalidExpression.class, () -> StandardCalc.evaluateInfix("5 / 0"));
  }

}
