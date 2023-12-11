package application;

import java.util.EmptyStackException;

/**
 * The CalcTestTemp class contains test cases for various functionalities of the calculator such as
 * methods to test stack operations and tests for different types of evaluation.
 * 
 * @author Razvan
 */
public class CalcTestTemp {
  /**
   * The TestCalculator class contains methods to perform specific tests on calculator
   * functionalities.
   */
  public static class TestCalculator {

    /**
     * Runs various tests to check different stack operations and evaluation methods.
     *
     * @param args Command-line arguments.
     * @throws InvalidExpression If there is a problem with the expression evaluation during
     *         tests.
     */
    public static void main(String[] args) throws InvalidExpression {
      testNumStack();
      testOpStack();
      testStrStack();
      testStandardCalc();
      testRevPolishCalc();
    }

    private static void testNumStack() {
      NumStack numStack = new NumStack();
      try {
        numStack.push(10.0f);
        System.out.println("Top value in NumStack: " + numStack.top());
        System.out.println("Popped value from NumStack: " + numStack.pop());
      } catch (EmptyStackException | BadType e) {
        e.printStackTrace();
      }
    }

    private static void testOpStack() {
      OpStack opStack = new OpStack();
      try {
        opStack.push(Symbol.MINUS);
        System.out.println("Top value in OpStack: " + opStack.top());
        System.out.println("Popped value from OpStack: " + opStack.pop());
      } catch (EmptyStackException | BadType e) {
        e.printStackTrace();
      }
    }

    private static void testStrStack() {
      StrStack strStack = new StrStack();
      try {
        strStack.push("World");
        System.out.println("Top value in StrStack: " + strStack.top());
        System.out.println("Popped value from StrStack: " + strStack.pop());
      } catch (EmptyStackException | BadType e) {
        e.printStackTrace();
      }
    }

    private static void testStandardCalc() throws InvalidExpression {
      String infixExpression = "( 5 * ( 6 + 7 ) ) - 2";
      try {
        float result = StandardCalc.evaluateInfix(infixExpression);
        System.out.println("Result of infix expression: " + result);
      } catch (EmptyStackException | BadType e) {
        e.printStackTrace();
      }
    }

    private static void testRevPolishCalc() throws InvalidExpression {
      String reversePolishExpression = "5 6 7 + * 2 -";
      try {
        float result = RevPolishCalc.evaluatePostfix(reversePolishExpression);
        System.out.println("Result of reverse Polish expression: " + result);
      } catch (EmptyStackException | BadType e) {
        e.printStackTrace();
      }
    }

  }

}
