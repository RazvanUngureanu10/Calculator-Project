package application;

import java.util.EmptyStackException;

/**
 * The StandardCalc class provides methods to evaluate math expressions using infix notation by
 * using stack operations.
 * 
 * @author Razvan
 */
public class StandardCalc {
  /**
   * Evaluates an infix expression and returns the result.
   * 
   * @param expression The infix expression to be evaluated.
   * @return The result of the evaluated expression.
   * @throws InvalidExpression When given expression is not valid to be evaluated.
   * @throws EmptyStackException If tried to pop from an empty stack during evaluation.
   * @throws BadType If there's a type issue during evaluation.
   */
  public static float evaluateInfix(String expression)
      throws InvalidExpression, EmptyStackException, BadType {
    NumStack numStack = new NumStack(); // Stack for numbers
    OpStack opStack = new OpStack(); // Stack for operators


    String[] tokens = expression.split("\\s+");

    for (String token : tokens) {
      // Handles different tokens in the expression
      if (token.equals("+")) {
        while (!opStack.isEmpty() && opStack.top() != Symbol.LEFT_BRACKET) {
          performOperation(numStack, opStack.pop());
        }
        opStack.push(Symbol.PLUS);
        /*
         * Performed addition operation (same for all symbol methods below but with a different
         * operator)
         */
      } else if (token.equals("-")) {
        while (!opStack.isEmpty() && opStack.top() != Symbol.LEFT_BRACKET) {
          performOperation(numStack, opStack.pop());
        }
        opStack.push(Symbol.MINUS);
      } else if (token.equals("*")) {
        while (!opStack.isEmpty() && precendence(opStack.top()) >= precendence(Symbol.TIME)) {
          performOperation(numStack, opStack.pop());
        }
        opStack.push(Symbol.TIME);
      } else if (token.equals("/")) {
        while (!opStack.isEmpty() && precendence(opStack.top()) >= precendence(Symbol.DIVIDE)) {
          performOperation(numStack, opStack.pop());
        }
        opStack.push(Symbol.DIVIDE);
      } else if (token.equals("(")) { // Handles left bracket
        opStack.push(Symbol.LEFT_BRACKET);
      } else if (token.equals(")")) { // Handles right bracket
        while (!opStack.isEmpty() && opStack.top() != Symbol.LEFT_BRACKET) {
          performOperation(numStack, opStack.pop());
        }
        if (!opStack.isEmpty()) {
          opStack.pop();
        } else {
          throw new InvalidExpression("Incorrect brackets ");
        }
      } else {
        try {
          // Push numbers onto the number stack
          float value = Float.parseFloat(token);
          numStack.push(value);
        } catch (NumberFormatException e) {
          throw new InvalidExpression("Invalid token entered");
        }
      }
    }
    while (!opStack.isEmpty()) {
      Symbol symbol = opStack.pop();
      performOperation(numStack, symbol);
    }
    return numStack.pop(); // Return the final result after evaluating

  }


  private static int precendence(Symbol symbol) {
    if (symbol == Symbol.TIME || symbol == Symbol.DIVIDE) {
      return 2; // Multiply and Divide have higher precendence
    } else if (symbol == Symbol.PLUS || symbol == Symbol.MINUS) {
      return 1; // Addition and subtraction have lower precendece   
    }
    return 0;
  }



  private static void performOperation(NumStack numStack, Symbol symbol)
      throws InvalidExpression, EmptyStackException, BadType {

    float b = numStack.pop(); // Retrieves the second operand
    float a = numStack.pop(); // Retrieves the first operand

    switch (symbol) {
      case PLUS:
        numStack.push(a + b); // Perform addition
        break;
      case MINUS:
        numStack.push(a - b); // Perform subtraction
        break;
      case TIME:
        numStack.push(a * b); // Perform Multiplication
        break;
      case DIVIDE:
        numStack.push(a / b); // Perform Divison
        break;
      default:
        throw new InvalidExpression("Invalid symbol encountered"); // Handle invalid symbols



    }
  }

}

