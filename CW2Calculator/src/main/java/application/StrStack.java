package application;

import java.util.EmptyStackException;

/**
 * The StrStack class represents a stack for strings. It uses the initial Stack2 class to manage
 * string elements.
 * 
 * @author Razvan
 */
public class StrStack {
  private Stack2 strStack;

  public StrStack() {
    this.strStack = new Stack2(); // test 2
  }

  public int size() {
    return strStack.size(); // test 1 faked 0 but then changed
  }

  public void push(String str) {
    strStack.push(new Entry(str));

  }

  /**
   * Gets the top string from the stack and returns it.
   * 
   * @return The top string element of the stack.
   * @throws EmptyStackException If the stack is empty when trying to get the top element.
   * @throws BadType If there's a type issue while trying to get the top element
   */
  public String top() throws EmptyStackException, BadType {
    if (strStack.size() == 0) {
      throw new EmptyStackException();
    }
    Entry entry = strStack.top(); // added entry for 6th test to pass to have real entries
    return entry.getString();
  } // faked return result from null for 4th test to pass to "Test" to pass 5th test

  /**
   * Removes and returns the top string of the stack.
   * 
   * @return The removed top string element from the stack.
   * @throws EmptyStackException If the stack is empty when popping from the stack.
   * @throws BadType If there's a type issue when popping from the stack.
   */
  public String pop() throws EmptyStackException, BadType {
    if (strStack.size() == 0) {
      throw new EmptyStackException();
    }
    Entry entry = strStack.pop();
    return entry.getString(); /*
                               * faked return null for test 7 to work. Then changed to entry to get
                               * real string entry for test 8.
                               */



  }
}

