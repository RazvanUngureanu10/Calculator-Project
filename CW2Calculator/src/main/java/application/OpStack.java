package application;

import java.util.EmptyStackException;

/**
 * The OpStack class represents a stack for symbols. It uses the functions of the Stack2 class to
 * manage symbol elements.
 * 
 * @author Razvan
 */
public class OpStack {

  private Stack2 opStack;

  public OpStack() { // test 2
    this.opStack = new Stack2();
  }

  public int size() { // test 1
    return opStack.size(); // test 2, changed to return opstack size instead of a fake 0
  }

  /**
   * Pushes a new symbol onto the top of the stack.
   * 
   * @param symbol The symbol to be pushed onto the stack.
   */
  public void push(Symbol symbol) {
    Entry entry = new Entry(symbol); // test 2,3
    opStack.push(entry);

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
      throw new EmptyStackException();
    }
    Entry entry = opStack.top(); // fake minus return as symbol for test
    return entry.getSymbol();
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
      throw new EmptyStackException();
    }
    Entry entry = opStack.pop();
    return entry.getSymbol();


  }

  public boolean isEmpty() {
    return opStack.size() == 0;

  }
}
