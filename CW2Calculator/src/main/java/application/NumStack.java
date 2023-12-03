package application;

import java.util.EmptyStackException;

public class NumStack {

  private Stack2 numStack; // test1

  public NumStack() {
    this.numStack = new Stack2(); // test1
  }

  public int size() {
    return numStack.size(); // test1
  }

  public void push(float value) { // test2
    Entry entry = new Entry(value);
    numStack.push(entry);

  }

  public float top() throws EmptyStackException, BadType { // test4
    if (numStack.size() == 0) {
      throw new EmptyStackException(); // test5
    }
    Entry entry = numStack.top(); // test 6
    return entry.getValue(); // faked 5.5 to return for test to push 5 entries.
  }

  public float pop() throws EmptyStackException, BadType {
    if (numStack.size() == 0) {
      throw new EmptyStackException(); // test 7
    }
    Entry entry = numStack.pop();
    return entry.getValue(); // faked return float 10.5, then changed to return real get value

  }


}


