package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class TestStrStack {

  @Test
  public void testStrStackSizeZero() {
      StrStack strStack = new StrStack();
      assertEquals(0, strStack.size());
  }

}
