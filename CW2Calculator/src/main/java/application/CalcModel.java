package application;

import java.util.EmptyStackException;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 */
public class CalcModel implements Calculator {
  private OpType currentOpType;

  public CalcModel() {
    this.currentOpType = OpType.STANDARD;
  }

  @Override
  public float evaluate(String expression, Boolean infix) throws InvalidExpression {
    if (infix) {
      try {
        return StandardCalc.evaluateInfix(expression);
      } catch (EmptyStackException | BadType e) {
        throw new InvalidExpression("Invalid expression in infix evaluation: " + e.getMessage());
      }
    } else {
      try {
        return RevPolishCalc.evaluatePostfix(expression);
      } catch (EmptyStackException | BadType e) {
        throw new InvalidExpression(
            "Invalid expression in reverse Polish evaluation: " + e.getMessage());
      }
    }
  }

  public void setCurrentOpType(OpType opType) {
    this.currentOpType = opType;

  }

  public OpType getCurrentOpType() {
    return this.currentOpType;
  }
}
