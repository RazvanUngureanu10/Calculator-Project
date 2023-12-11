package application;

import static org.junit.jupiter.api.Assertions.*;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class TestCalcModel {

  @Test // Test to check if the model is empty or not
  public void testCreateCalcModel() {
    CalcModel model = new CalcModel();
    assertNotNull(model);
  }

  @Test // Checks if the model evaluates the expression correctly. Faked 12.0f.
  public void testEvaluateInfixAddition()
      throws InvalidExpression, EmptyStackException, BadType {
    CalcModel model = new CalcModel();
    String expression = "5 + 7";
    float result = model.evaluate(expression, true);
    assertEquals(12.0f, result);
  }

  @Test // Checks if the model evaluates a different expression correctly using '-'. Changed faked
        // value from last test and implemented real values being returned for infix expressions.
  public void testEvaluateInfixSubtraction()
      throws InvalidExpression, EmptyStackException, BadType {
    CalcModel model = new CalcModel();
    String expression = "10 - 3";
    float result = model.evaluate(expression, true);
    assertEquals(7.0f, result);
  }



}
