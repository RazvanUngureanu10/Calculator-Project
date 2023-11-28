package application;

/**
 * @author Razvan
 * 
 *         Exception class representing a type error. This is BadType is thrown when an attempt is
 *         incompatible.
 * 
 */
public class BadType extends Exception {
  /**
   * SerialVersion.
   */
  private static final long serialVersionUID = 1L;

  /**
   * New BadType exception with specific error message.
   * 
   * @param message The error message linked with this exception.
   */
  public BadType(String message) {
    super(message);

  }
}
