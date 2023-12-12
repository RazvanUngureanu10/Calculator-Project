package application;

import java.util.EmptyStackException;

/**
 * The OpStack class represents a stack for symbols. It uses the functions of the Stack2 class to
 * manage symbol elements.
 * 
 * @author Razvan
 */
public class OpStack {

  private Stack2 opStack; // Stack for managing symbol elements

  /**
   * Constructs OpStack object by initialising the internal stack.
   */
  public OpStack() { 
    this.opStack = new Stack2(); // Initialises the internal stack
  }

  /**
   * Retrieves the size of the symbol stack.
   * 
   * @return The size of the symbol stack.
   */
  public int size() { 
    return opStack.size(); // Returns the size of the symbol stack
  }

  /**
   * Pushes a new symbol onto the top of the stack.
   * 
   * @param symbol The symbol to be pushed onto the stack.
   */
  public void push(Symbol symbol) {
    Entry entry = new Entry(symbol); // Creates a new entry for the symbol
    opStack.push(entry); // Pushes the symbol onto the stack

  }

  /**
   * Gets the symbol from the top of the stack and returns it without removing it.
   * 
   * @return The top symbol element of the stack.
   * @throws EmptyStackException If the stack is empty when attempting to get the top element of the
   *         stack.
   * @throws BadType If there's a type issue when attempting to get the top element in the stack.
   */
  public Symbol top() throws EmptyStackException, BadType {
    if (opStack.size() == 0) {
      throw new EmptyStackException(); // Throws an exception if the stack is empty
    }
    Entry entry = opStack.top(); // Gets the top entry
    return entry.getSymbol(); // Returns the symbol from the top of the stack
  }

  /**
   * Removes and returns top symbol from the stack.
   * 
   * @return The removed top symbol element from the stack.
   * @throws EmptyStackException If the stack is empty when attempting to pop from the stack.
   * @throws BadType If there is a type problem when popping from the stack.
   */
  public Symbol pop() throws EmptyStackException, BadType {
    if (opStack.size() == 0) {
      throw new EmptyStackException(); // Throws an exception if stack is empty
    }
    Entry entry = opStack.pop(); // Removes the top entry
    return entry.getSymbol(); // Returns the symbol removed from the top of the stack


  }

  /**
   * Checks if the symbol stack is empty using boolean.
   * 
   * @return True if the symbol stack is empty, otherwise false.
   */
  public boolean isEmpty() {
    return opStack.size() == 0; // Checks if symbol stack is empty

  }
}
