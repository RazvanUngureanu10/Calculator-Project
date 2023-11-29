package application;

public class OpStack {

  private Stack2 opStack;
  
  public OpStack() {  //test 2
    this.opStack = new Stack2();
  }

  public int size() { //test 1
    return opStack.size(); //test 2, changed to return opstack size instead of a fake 0
  }

  public void push(Symbol symbol) {
    Entry entry = new Entry (symbol); //test 2
    opStack.push(entry);
    
  }
  
  
  
  

}
