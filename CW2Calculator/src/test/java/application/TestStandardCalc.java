package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

public class TestStandardCalc {

  @Test // Test 1 Added evaluateInfix method in new StandardCalc class to handle single number
  // expressions and return value directly
  void testEvaluateInfixSingleNumber() throws InvalidExpression {
    float result = StandardCalc.evaluateInfix("5");
    assertEquals(5, result);
  }

  @Test // Test 2 Added functionality to handle addition between two operands by implementing
  // addition. Using tokens to split expression into operands and operators and identifying
  // operator. Implemented addition.
  void testEvaluateInfix_SimpleAddition() throws InvalidExpression, EmptyStackException, BadType {
    float resultAddition = StandardCalc.evaluateInfix("5 + 3");
    assertEquals(8, resultAddition);
  }
  
  @Test // Test 3 Added elseif statement to handle subtraction operation
  void testEvaluateInfix_SimpleSubtraction()
      throws InvalidExpression, EmptyStackException, BadType {
    float resultSubtraction = StandardCalc.evaluateInfix("5 - 3");
    assertEquals(2, resultSubtraction);
  }



}
