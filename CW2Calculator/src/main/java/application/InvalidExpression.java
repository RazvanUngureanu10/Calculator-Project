package application;

/**
 * An expression was passed to a method that could not be evaluated.
 */

public class InvalidExpression extends Exception {

  /**
   * Serial version.
   */
  private static final long serialVersionUID = 1L;

  /** 
   * Constructs an InvalidExpression object with the specified message.
   * 
   * @param message A message indicating the reason for the invalid expression.
   */
  public InvalidExpression(String message) {
    super(message);
  }
}


