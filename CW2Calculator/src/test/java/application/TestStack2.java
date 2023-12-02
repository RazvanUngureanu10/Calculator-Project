package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.EmptyStackException;
import org.junit.jupiter.api.Test;

class TestStack2 {

  @Test // Test 1 Private List<Entry> and public int size method is created assigning size to 0.

  public void testStackSizeZero() {
    Stack2 stack = new Stack2();
    assertEquals(0, stack.size());
  }

  @Test // Test 2 push() method is added to Stack2 class. Adds entry to the stack and checks if it
  // as anything in the stack (faked value of 1).
  public void testPushFiveStackSizeIsOne() {
    Stack2 stack = new Stack2();
    Entry entry = new Entry(5); // Added entry to support entries for code to compile for next test
    stack.push(entry);
    assertEquals(1, stack.size());
  }

  @Test // Test 3 push(method) now increments the size each time an entry is added onto the stack to
  // pass.
  public void testPushFiveEntriesCheckSize() {
    Stack2 stack = new Stack2();
    assertEquals(0, stack.size());

    stack.push(new Entry(10));
    assertEquals(1, stack.size());

    stack.push(new Entry(20));
    assertEquals(2, stack.size());

    stack.push(new Entry(30));
    assertEquals(3, stack.size());

    stack.push(new Entry(40));
    assertEquals(4, stack.size());

    stack.push(new Entry(50));
    assertEquals(5, stack.size());
  }

  @Test // Test 4 Implemented top() to check with an if statement, if the stack is empty with
  // stack.isEmpty, to throw an EmptyStackException.
  public void testTopWhenStackIsEmpty() {
    Stack2 stack = new Stack2();

    assertThrows(EmptyStackException.class, stack::top);
  }

  @Test // Test 5 top() to get fake value at the top of the stack(current entry).
  public void testTopAfterPushingFive() throws BadType {
    Stack2 stack = new Stack2();
    Entry entry = new Entry(5);
    stack.push(entry);

    assertEquals(5, stack.top().getValue());
  }

  @Test // Test 6 Implement pop() method in Stack2 class for size > 0 and to decrement the size in
  // the if statement.Added entries.remove.
  public void testPopAfterPushTen() throws BadType {
    Stack2 stack = new Stack2();
    Entry entry = new Entry(10);
    stack.push(entry);

    Entry poppedEntry = stack.pop();

    assertEquals(10, poppedEntry.getValue());
  }

  @Test // Test 7 Added EmptyStackException if popping from empty stack in order to pass test.
  public void testPopWhenStackIsEmpty() {
    Stack2 stack = new Stack2();

    assertThrows(EmptyStackException.class, stack::pop);
  }


  @Test // Test 8 Added if statement and return entries.get(size - 1) if stack is not empty.
  public void testTopPushFive() throws BadType {
    Stack2 stack = new Stack2();
    Entry entry1 = new Entry(10);
    Entry entry2 = new Entry(20);
    Entry entry3 = new Entry(30);
    Entry entry4 = new Entry(40);
    Entry entry5 = new Entry(50);

    stack.push(entry1);
    stack.push(entry2);
    stack.push(entry3);
    stack.push(entry4);
    stack.push(entry5);

    assertEquals(entry5, stack.top());
  }

  @Test // Test 9 Added to fix pop method that would not work on second pop. Reworked pop method to
  // decrement in size.
  public void testPop() {
    Stack2 stack = new Stack2();
    Entry entry1 = new Entry("First");
    Entry entry2 = new Entry("Second");
    stack.push(entry1);
    stack.push(entry2);
    Entry poppedEntry = stack.pop();
    assertEquals(entry2, poppedEntry);
    assertEquals(1, stack.size());
    poppedEntry = stack.pop();
    assertEquals(entry1, poppedEntry);
    assertEquals(0, stack.size());
    assertThrows(EmptyStackException.class, () -> stack.pop());
  }


}


