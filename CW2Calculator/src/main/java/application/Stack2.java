package application;

import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * @author Razvan Stack2 is a stack implementation using ArrayList to store elements inside of it.
 */
public class Stack2 { //Stack implementation which takes ArrayList<Entry> and size as fields.
  private ArrayList<Entry> entries;
  private int size;

  /**
   * Constructs a new Stack2 with empty ArrayList and a size of 0.
   */
  public Stack2() { // Constructs a new Stack2 with an ArrayList that is empty and size 0.
    this.entries = new ArrayList<>();
    this.size = 0;
  }

  /**
   * Returns the size of the stack.
   * 
   * @return The size of the stack.
   * 
   */
  public int size() { // Method return the size of the stack.
    return size;
  }

  /**
   * @author dave
   * 
   *         Pushes an entry onto the stack.
   * @param entry The Entry to be pushed onto the stack.
   * 
   */
  public void push(Entry entry) { // Take an entry and pushes it onto the stack.
    entries.add(entry);
    size++;
  }

  /**
   * Returns the top Entry of the stack without removing it as it the current one.
   * 
   * @return The top Entry of the stack.
   * @throws EmptyStackException If the stack is empty.
   */
  public Entry top() { // Returns the current entry at the top of the stack.
    if (size > 0) {
      return entries.get(size - 1);
    } else {
      throw new EmptyStackException();
    }
  }

  /**
   * Removes and returns the top Entry of the stack.
   * 
   * @return The top Entry of the stack that was removed.
   * @throws EmptyStackException If the stack is empty.
   */
  public Entry pop() { // Removes the entry at the top of the stack.
    if (size > 0) {
      return entries.remove(size - 1);
    } else {
      throw new EmptyStackException();
    }
  }



}

