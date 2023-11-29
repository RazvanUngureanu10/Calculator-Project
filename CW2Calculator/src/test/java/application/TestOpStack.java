package application;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class TestOpStack {

  @Test //1
  public void testStackSizeZero() {
      OpStack opStack = new OpStack();
      assertEquals(0, opStack.size());
  }
  
  @Test //2
  public void testPushSymbolCheckSize() {
      OpStack opStack = new OpStack();
      opStack.push(Symbol.PLUS);
      assertEquals(1, opStack.size());
  }

}
