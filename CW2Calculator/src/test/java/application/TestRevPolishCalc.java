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
}
