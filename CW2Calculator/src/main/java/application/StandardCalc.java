package application;

import java.util.EmptyStackException;

public class StandardCalc {
  public static float evaluateInfix(String expression)
      throws InvalidExpression, EmptyStackException, BadType {
    if (expression.isEmpty()) {
      throw new InvalidExpression("Empty expression");
    }
    return 0;
  }
}
