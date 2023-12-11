package application;

import java.util.EmptyStackException;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 */
public class CalcModel implements Calculator {

  @Override
  public float evaluate(String expression, Boolean infix)
      throws InvalidExpression, EmptyStackException, BadType {
    if (infix) {
      return StandardCalc.evaluateInfix(expression);
    } else {
      return RevPolishCalc.evaluatePostfix(expression);
    }
  }
}
