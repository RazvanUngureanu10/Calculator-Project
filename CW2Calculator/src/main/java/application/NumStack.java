package application;

import java.util.EmptyStackException;

/**
 * The NumStack class represents a stack for float numbers. It uses the initial Stack2 class to
 * manage numbers.
 * 
 * @author Razvan
 */
public class NumStack {

  private Stack2 numStack; // Contained stack for float numbers

  /**
   * Constructs a NumStack object by initialising the contained stack.
   */
  public NumStack() {
    this.numStack = new Stack2(); // Initialises internal stack
  }

  /**
   * Retrieves the size of the number stack.
   * 
   * @return The size of the number stack.
   */
  public int size() {
    return numStack.size(); // Returns the size of the internal stack
  }

  /**
   * Pushes a new float value onto the top of the number stack.
   *
   * @param value The float value to be pushed onto the stack.
   */
  public void push(float value) { 
    Entry entry = new Entry(value);
    numStack.push(entry); // Pushes a new entry onto the stack

  }

  /**
   * Retrieves the top float value from the stack without removing it.
   *
   * @return The top float value of the stack.
   * @throws EmptyStackException If the stack is empty when trying to get top element.
   * @throws BadType If there's a type problem while getting top element.
   */
  public float top() throws EmptyStackException, BadType { 
    if (numStack.size() == 0) {
      throw new EmptyStackException(); // Throws an exception if stack is empty
    }
    Entry entry = numStack.top(); 
    return entry.getValue(); // Returns the top float value of the stack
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
      throw new EmptyStackException(); // Throws an exception if the stack is empty
    }
    Entry entry = numStack.pop();
    return entry.getValue(); // Removes and returns the top float value from the stack

  }


}


