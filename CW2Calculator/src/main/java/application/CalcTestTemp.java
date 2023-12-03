package application;

import java.util.EmptyStackException;

public class CalcTestTemp {
  public static class TestCalculator {

    public static void main(String[] args) {
      testNumStack();
      testOpStack();
      testStrStack();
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

  }

}
