package application;

import static org.junit.jupiter.api.Assertions.*;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class TestCalcModel {

  @Test // Test to check if the model is empty or not.
  public void testCreateCalcModel() {
    CalcModel model = new CalcModel();
    assertNotNull(model);
  }

  @Test // Test checks if the model evaluates the expression correctly. Faked 12.0f.
  public void testEvaluateInfixAddition() throws InvalidExpression, EmptyStackException, BadType {
    CalcModel model = new CalcModel();
    String expression = "5 + 7";
    float result = model.evaluate(expression, true);
    assertEquals(12.0f, result);
  }

  @Test // Test checks if the model evaluates a different expression correctly using '-'. Changed
        // faked
        // value from last test and implemented real values being returned for infix expressions.
  public void testEvaluateInfixSubtraction()
      throws InvalidExpression, EmptyStackException, BadType {
    CalcModel model = new CalcModel();
    String expression = "10 - 3";
    float result = model.evaluate(expression, true);
    assertEquals(7.0f, result);
  }

  @Test // Test checks if the model evaluates the postfix expression with addition correctly. Faked
        // 8.0f.
  public void testEvaluatePostfixAddition() throws EmptyStackException, InvalidExpression, BadType {
    CalcModel model = new CalcModel();
    String expression = "5 3 +";
    float result = model.evaluate(expression, false);
    assertEquals(8.0f, result);
  }

  @Test // Test checks if subtraction also works for postfix to evaluate. Changed faked value from
        // before to return actual evaluation of postfix expression using RevPolishCalc evaluation
        // methods.
  public void testEvaluatePostfixSubtraction()
      throws EmptyStackException, InvalidExpression, BadType {
    CalcModel model = new CalcModel();
    String expression = "5 3 -";
    float result = model.evaluate(expression, false);
    assertEquals(2.0f, result);
  }



}
