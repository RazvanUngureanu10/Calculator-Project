package application;

import java.util.EmptyStackException;

public class OpStack {

  private Stack2 opStack;

  public OpStack() { // test 2
    this.opStack = new Stack2();
  }

  public int size() { // test 1
    return opStack.size(); // test 2, changed to return opstack size instead of a fake 0
  }

  public void push(Symbol symbol) {
    Entry entry = new Entry(symbol); // test 2,3
    opStack.push(entry);

  }

  public Symbol top() throws EmptyStackException, BadType {
    if (opStack.size() == 0) {
      throw new EmptyStackException();
    }
    Entry entry = opStack.top(); // fake minus return as symbol for test
    return entry.getSymbol();
  }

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
