//package application;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//import java.util.EmptyStackException;
//import org.junit.jupiter.api.Test;
//
//class TestStrStack {
//
//  @Test // 1
//  public void testStrStackSizeZero() {
//    StrStack strStack = new StrStack();
//    assertEquals(0, strStack.size());
//  }
//
//  @Test // 2
//  public void testStrPushStringCheckSize() {
//    StrStack strStack = new StrStack();
//    strStack.push("Hello");
//    assertEquals(1, strStack.size());
//  }
//
//  @Test // 3
//  public void testStrPushFiveStringEntriesCheckSize() {
//    StrStack strStack = new StrStack();
//    assertEquals(0, strStack.size());
//
//    strStack.push("One");
//    assertEquals(1, strStack.size());
//
//    strStack.push("Two");
//    assertEquals(2, strStack.size());
//
//    strStack.push("Three");
//    assertEquals(3, strStack.size());
//
//    strStack.push("Four");
//    assertEquals(4, strStack.size());
//
//    strStack.push("Five");
//    assertEquals(5, strStack.size());
//  }
//
//  @Test // 4
//  public void testTopWhenStrStackIsEmpty() {
//    StrStack strStack = new StrStack();
//    assertThrows(EmptyStackException.class, strStack::top);
//  }
//
//  @Test // 5
//  public void testTopAfterPushingString() throws EmptyStackException, BadType {
//    StrStack strStack = new StrStack();
//    strStack.push("Test");
//    assertEquals("Test", strStack.top());
//  }
//
//  @Test // 6
//  public void testTopRealStringAfterPushingDifferentStrings() throws EmptyStackException, BadType {
//    StrStack strStack = new StrStack();
//    strStack.push("One");
//    strStack.push("Two");
//    strStack.push("Three");
//    assertEquals("Three", strStack.top());
//  }
//
//  @Test // 7
//  public void testPopWhenStrStackIsEmpty() {
//    StrStack strStack = new StrStack();
//    assertThrows(EmptyStackException.class, strStack::pop);
//  }
//  
//  @Test // 8
//  public void testPopReturnsString() throws EmptyStackException, BadType {
//      StrStack strStack = new StrStack();
//      strStack.push("Last");
//      assertEquals("Last", strStack.pop());
//  }
//
//
//
//}
