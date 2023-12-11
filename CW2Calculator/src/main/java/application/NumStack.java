package application;

import java.util.EmptyStackException;

/**
 * The NumStack class represents a stack for float numbers. It uses the initial Stack2 class to
 * manage numbers.
 * 
 * @author Razvan
 */
public class NumStack {

  private Stack2 numStack; // test1

  public NumStack() {
    this.numStack = new Stack2(); // test1
  }

  public int size() {
    return numStack.size(); // test1
  }

  /**
   * Pushes a new float value onto the top of the number stack.
   *
   * @param value The float value to be pushed onto the stack.
   */
  public void push(float value) { // test2
    Entry entry = new Entry(value);
    numStack.push(entry);

  }

  /**
   * Retrieves the top float value from the stack without removing it.
   *
   * @return The top float value of the stack.
   * @throws EmptyStackException If the stack is empty when trying to get top element.
   * @throws BadType If there's a type problem while getting top element.
   */
  public float top() throws EmptyStackException, BadType { // test4
    if (numStack.size() == 0) {
      throw new EmptyStackException(); // test5
    }
    Entry entry = numStack.top(); // test 6
    return entry.getValue(); // faked 5.5 to return for test to push 5 entries.
  }

  /**
   * Removes and returns the top float value from the stack.
   *
   * @return The removed top float value of the stack.
   * @throws EmptyStackException If the stack is empty when attempting to pop an element.
   * @throws BadType If there is a type problem while popping from the stack.
   */
  public float pop() throws EmptyStackException, BadType {
    if (numStack.size() == 0) {
      throw new EmptyStackException(); // test 7
    }
    Entry entry = numStack.pop();
    return entry.getValue(); // faked return float 10.5, then changed to return real get value

  }


}


