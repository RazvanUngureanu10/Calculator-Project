package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class TestNumStack {

  @Test // 1
  public void testStackSizeZero() {
    NumStack numStack = new NumStack();
    assertEquals(0, numStack.size());
  }

  @Test // 2
  public void testPushFloatCheckSize() {
    NumStack numStack = new NumStack();
    numStack.push(5.5f);
    assertEquals(1, numStack.size());
  }

  @Test // 3(2)
  public void testPushFiveFloatEntriesCheckSize() {
    NumStack numStack = new NumStack();
    assertEquals(0, numStack.size());

    numStack.push(10.5f);
    assertEquals(1, numStack.size());

    numStack.push(20.7f);
    assertEquals(2, numStack.size());

    numStack.push(30.2f);
    assertEquals(3, numStack.size());

    numStack.push(40.0f);
    assertEquals(4, numStack.size());

    numStack.push(50.9f);
    assertEquals(5, numStack.size());
  }

  @Test // 4
  public void testTopWhenNumStackIsEmpty() {
    NumStack numStack = new NumStack();
    assertThrows(EmptyStackException.class, numStack::top);
  }

  @Test // 5
  public void testTopAfterPushingFloat() throws EmptyStackException, BadType {
    NumStack numStack = new NumStack();
    numStack.push(5.5f);
    assertEquals(5.5f, numStack.top());
  }

  @Test // 6
  public void testTopRealEntryAndValueAfterPushingFloat() throws BadType {
    NumStack numStack = new NumStack();
    numStack.push(8.9f);
    Entry entry = new Entry(8.9f);
    assertEquals(entry.getValue(), numStack.top());

  }

  @Test // 7
  public void testPopWhenNumStackIsEmpty() {
    NumStack numStack = new NumStack();
    assertThrows(EmptyStackException.class, numStack::pop);
  }

  @Test // 8
  public void testPopAfterPushFloat() throws EmptyStackException, BadType {
    NumStack numStack = new NumStack();
    numStack.push(10.5f);
    assertEquals(10.5f, numStack.pop());
  }

}


