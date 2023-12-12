package application;

import java.util.EmptyStackException;

/**
 * Evaluates an expression - the evaluation can be Standard (infix) or reverse polish.
 */
public class CalcModel implements Calculator {
  private OpType currentOpType;

  /**
   * Constructs a CalcModel object with default operation as STANDARD.
   */
  public CalcModel() {
    this.currentOpType = OpType.STANDARD;
  }

  /**
   * Evaluates the provided expression based on specific notation given.
   * 
   * @param expression The expression that needs evaluation.
   * @param infix Boolean checking if the expression is in infix notation.
   * @return The result of the evaluated expression.
   * @throws InvalidExpression if the expression is Invalid or cannot be evaluated.
   */
  @Override
  public float evaluate(String expression, Boolean infix) throws InvalidExpression {
    // Evaluates the expression based on the specified notation given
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

  /**
   * Sets the current operation type for evaluation.
   * 
   * @param opType The operation type to be set.
   */
  public void setCurrentOpType(OpType opType) {
    this.currentOpType = opType;

  }

  /**
   * Gets the current type of the operation being used for evaluation.
   * 
   * @return The current operation type.
   */
  public OpType getCurrentOpType() {
    return this.currentOpType;
  }
}
