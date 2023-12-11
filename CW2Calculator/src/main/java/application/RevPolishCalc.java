package application;

import java.util.EmptyStackException;

/**
 * The RevPolishCalc class provides methods to evaluate math expressions using postfix notation by
 * using stack operations.
 * 
 * @author Razvan
 */
public class RevPolishCalc {

  /**
   * Evaluates a postfix expression and returns the result.
   *
   * @param expression The postfix expression to be evaluated.
   * @return The result of the evaluated expression.
   * @throws BadType If there's a type issue during the evaluation.
   * @throws EmptyStackException If attempts to pop from an empty stack during evaluation.
   */
  public static float evaluatePostfix(String expression) throws BadType, EmptyStackException {
    if (expression.isEmpty()) {
      return 0.0f;
    }

    NumStack numStack = new NumStack();
    String[] tokens = expression.split("\\s+");

    for (String token : tokens) {
      try {
        float value = Float.parseFloat(token);
        numStack.push(value);
      } catch (NumberFormatException e) {
        Symbol symbol = getSymbol(token);
        performOperation(numStack, symbol);
      }
    }

    return numStack.pop();
  }

  private static Symbol getSymbol(String token) {
    switch (token) {
      case "+":
        return Symbol.PLUS;
      case "-":
        return Symbol.MINUS;
      case "*":
        return Symbol.TIME;
      case "/":
        return Symbol.DIVIDE;

      default:
        return null;
    }
  }

  private static void performOperation(NumStack numStack, Symbol symbol)
      throws BadType, EmptyStackException {
    float b = numStack.pop();
    float a = numStack.pop();

    switch (symbol) {
      case PLUS:
        numStack.push(a + b);
        break;
      case MINUS:
        numStack.push(a - b);
        break;
      case TIME:
        numStack.push(a * b);
        break;
      case DIVIDE:
        if (b == 0) {
          throw new ArithmeticException("Cannot divide by 0");
        }
        numStack.push(a / b);
        break;
      default:
        break;
    }
  }
}


