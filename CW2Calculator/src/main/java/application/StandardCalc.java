package application;

import java.util.EmptyStackException;

public class StandardCalc {
  public static float evaluateInfix(String expression)
      throws InvalidExpression, EmptyStackException, BadType {
    NumStack numStack = new NumStack();
    OpStack opStack = new OpStack();


    String[] tokens = expression.split("\\s+");

    for (String token : tokens) {
      if (token.equals("+")) {
        while (!opStack.isEmpty() && opStack.top() != Symbol.LEFT_BRACKET) {
          performOperation(numStack, opStack.pop());
        }
        opStack.push(Symbol.PLUS);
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
      } else if (token.equals("(")) {
        opStack.push(Symbol.LEFT_BRACKET);
      } else if (token.equals(")")) {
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
    return numStack.pop();

  }


  private static int precendence(Symbol symbol) {
    if (symbol == Symbol.TIME || symbol == Symbol.DIVIDE) {
      return 2;
    } else if (symbol == Symbol.PLUS || symbol == Symbol.MINUS) {
      return 1;
    }
    return 0;
  }



  private static void performOperation(NumStack numStack, Symbol symbol)
      throws InvalidExpression, EmptyStackException, BadType {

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
        numStack.push(a / b);
        break;
      default:
        throw new InvalidExpression("Invalid symbol encountered");



    }
  }

}

