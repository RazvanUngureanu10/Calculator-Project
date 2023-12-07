package application;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class TestStandardCalc {

  @Test
  public void testEvaluateEmptyExpression() {
    assertThrows(InvalidExpression.class, () -> {
      StandardCalc.evaluateInfix("");
    });
  }
}
