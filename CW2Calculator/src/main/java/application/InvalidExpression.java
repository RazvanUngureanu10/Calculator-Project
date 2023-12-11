package application;

/**
 * An expression was passed to a method that could not be evaluated.
 */

public class InvalidExpression extends Exception {

  /**
   * Serial version.
   */
  private static final long serialVersionUID = 1L;

  public InvalidExpression(String message) {
    super(message);
  }
}


