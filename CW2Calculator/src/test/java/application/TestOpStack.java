package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class TestOpStack {

  @Test // 1
  public void testStackSizeZero() {
    OpStack opStack = new OpStack();
    assertEquals(0, opStack.size());
  }

  @Test // 2
  public void testPushSymbolCheckSize() {
    OpStack opStack = new OpStack();
    opStack.push(Symbol.PLUS);
    assertEquals(1, opStack.size());
  }

  @Test // 3
  public void testOpPushFiveSymbolEntriesCheckSize() {
    OpStack opStack = new OpStack();
    assertEquals(0, opStack.size());

    opStack.push(Symbol.LEFT_BRACKET);
    assertEquals(1, opStack.size());

    opStack.push(Symbol.RIGHT_BRACKET);
    assertEquals(2, opStack.size());

    opStack.push(Symbol.PLUS);
    assertEquals(3, opStack.size());

    opStack.push(Symbol.MINUS);
    assertEquals(4, opStack.size());

    opStack.push(Symbol.TIME);
    assertEquals(5, opStack.size());
  }

  @Test // 4
  public void testOpTopWhenOpStackIsEmpty() {
    OpStack opStack = new OpStack();
    assertThrows(EmptyStackException.class, opStack::top);
  }

  @Test // 5
  public void testOpTopAfterPushingSymbol() throws EmptyStackException, BadType {
    OpStack opStack = new OpStack();
    opStack.push(Symbol.MINUS);
    assertEquals(Symbol.MINUS, opStack.top());
  }



  @Test // 6
  public void testOpTopRealSymbolAfterPushingDifferentSymbols()
      throws EmptyStackException, BadType {
    OpStack opStack = new OpStack();
    opStack.push(Symbol.PLUS);
    opStack.push(Symbol.MINUS);
    opStack.push(Symbol.TIME);

    assertEquals(Symbol.TIME, opStack.top()); // Asserts the top symbol is TIME even if more symbols
                                              // are pushed to the stack
  }

  @Test // 7
  public void testOpPopWhenOpStackIsEmpty() {
    OpStack opStack = new OpStack();
    assertThrows(EmptyStackException.class, opStack::pop);
  }

  @Test // 8
  public void testOpPopReturnsSymbol() throws EmptyStackException, BadType {
    OpStack opStack = new OpStack();
    opStack.push(Symbol.MINUS);
    assertEquals(Symbol.MINUS, opStack.pop());

  }
}
