package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

public class TestStandardCalc {

  @Test // Test Added if statement to check if expression is empty in evaluateInfix
  public void testEmptyExpression() {
    assertThrows(InvalidExpression.class, () -> {
      StandardCalc.evaluateInfix("");
    });
  }

  @Test // Faked if statement to return 5 to pass addition test first. Then modified after
        // testSubtraction by adding "PLUS" symbol to be checked in the for-loop to be tokenized.
  public void testAddition() throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("2 + 3");
    assertEquals(5.0f, result);


  }

  @Test // Split expression into tokens. Wrote for-loop to iterate through tokens by checking
        // opStack. Added performOperation method that pops two numbers from numStack and performs
        // operation indicated by symbol. Result is pushed back on numStack. Added "MINUS" in
        // for-loop.
  public void testSubtraction() throws EmptyStackException, InvalidExpression, BadType {
    String expression = ("10 - 3");
    float result = StandardCalc.evaluateInfix(expression);
    assertEquals(7.0f, result);
  }

  @Test // Added multiplication to the for loop to push "TIME" onto opStack if "*" token is found in
        // expression. Also added "*" in performOperation.
  public void testMultiplication() throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("2 * 3");
    assertEquals(6.0f, result);

  }

  @Test // Added division to the for loop to push "DIVIDE" onto opStack if "/" token is found in
        // expression. Also added "/" in performOperation.
  public void testDivision() throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("12 / 3");
    assertEquals(4.0f, result);
  }

  @Test // Added prescendence method in order to evaluate the order in which the operators should
        // come in, in order to give the correct result. Added 'TIME' to check the priority of '*'
        // operator over '+' in an expression.
  public void testPrecedenceOrder() throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("2 + 4 * 4");
    assertEquals(18.0f, result);

  }

  @Test // Added DIVIDE to precendence to evaluate order of division with higher priority than other
        // operators other than TIME which is on the same priority.
  public void testPrecedenceOrder2() throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("3 + 16 / 4");
    assertEquals(7.0f, result);

  }

  @Test // Added test to verify more complex expressions with plus and multiply to check for bugs
  public void testComplexExpressionWithPLUS()
      throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("2 * 3 + 4");
    assertEquals(10.0f, result);
  }

  @Test // Added test to verify more complex expressions with minus and multiply to check for bugs
  public void testComplexExpressionWithMINUS()
      throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("2 * 3 - 4");
    assertEquals(2.0f, result);
  }

  @Test // Added test to verify more complex expressions with multiply two times to check for bugs
  public void testComplexExpressionWithTIME()
      throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("2 * 3 * 4");
    assertEquals(24.0f, result);
  }

  @Test // Added test to verify more complex expressions divide two times to check for bugs
  public void testComplexExpressionWithDIVIDE()
      throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("24 / 4 / 2");
    assertEquals(3.0f, result);
  }

  @Test // Added test to verify if brackets work within expression and added brackets in token loop
        // and added another while loop to check if top is not equal to left_bracket, to pop the
        // stack.
  public void testExpressionWithBrackets() throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("( 2 + 3 ) * 4");
    assertEquals(20.0f, result);
  }

  @Test // Added test to verify a complex infix expression and to make sure functionality is
  // correct.
  public void testComplexInfixExpression() throws EmptyStackException, InvalidExpression, BadType {
    float result = StandardCalc.evaluateInfix("( 5 * ( 6 + 7 ) ) - 2");
    assertEquals(63.0f, result);
  }


}


