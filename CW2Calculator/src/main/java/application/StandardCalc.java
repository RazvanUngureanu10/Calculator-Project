package application;

import java.util.EmptyStackException;

public class StandardCalc {
  public static float evaluateInfix(String expression)
      throws InvalidExpression, EmptyStackException, BadType {
    NumStack numStack = new NumStack();
    OpStack opStack = new OpStack();

    String[] tokens = expression.split("\\s+");

    for (String token : tokens) {
      if (token.equals("(")) {
        opStack.push(Symbol.LEFT_BRACKET);
      } else if (token.equals(")")) {
        while (!opStack.isEmpty() && opStack.top() != Symbol.LEFT_BRACKET) {
          performOperation(numStack, opStack.pop());
        }
        if (!opStack.isEmpty()) {
          opStack.pop(); // Remove the LEFT_BRACKET from the stack
        } else {
          throw new InvalidExpression("Mismatched brackets");
        }
      } else if (isOperator(token)) {
        Symbol currentSymbol = getSymbol(token);
        while (!opStack.isEmpty() && precedence(opStack.top()) >= precedence(currentSymbol)) {
          performOperation(numStack, opStack.pop());
        }
        opStack.push(currentSymbol);
      } else {
        try {
          float value = Float.parseFloat(token);
          numStack.push(value);
        } catch (NumberFormatException e) {
          throw new InvalidExpression("Invalid token encountered");
        }
      }
    }

    while (!opStack.isEmpty()) {
      Symbol symbol = opStack.pop();
      if (symbol == Symbol.LEFT_BRACKET) {
        throw new InvalidExpression("Mismatched brackets");
      }
      performOperation(numStack, symbol);
    }

    return numStack.pop(); // Return the final result from the stack
  }

  private static int precedence(Symbol symbol) {
    if (symbol == Symbol.PLUS || symbol == Symbol.MINUS) {
      return 1;
    } else if (symbol == Symbol.TIME || symbol == Symbol.DIVIDE) {
      return 2;
    }
    return -1;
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
        return Symbol.INVALID;
    }
  }

  private static boolean isOperator(String token) {
    return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
  }

  private static void performOperation(NumStack numStack, Symbol symbol)
      throws InvalidExpression, BadType {
    try {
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
            throw new InvalidExpression("Division by zero");
          }
          numStack.push(a / b);
          break;
        default:
          throw new InvalidExpression("Invalid symbol encountered");
      }
    } catch (EmptyStackException e) {
      throw new InvalidExpression("Invalid expression");
    }
  }
}
