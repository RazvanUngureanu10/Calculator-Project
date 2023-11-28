package application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TestEntry {

  @Test // Test 1 Created constructor for float value with private fields number and type in new
  // Entry class. Implemented a getValue and getType method to pass the test. BadType modified
  // from later test.
  public void testFloatValue() throws BadType {
    float floatValue = 5.5f;
    Entry entry = new Entry(floatValue);

    assertEquals(floatValue, entry.getValue(), 0.001);
    assertEquals(Type.NUMBER, entry.getType());
  }

  @Test // Test 2 Created constructor for symbol with private fields other and type in new Entry
  // class. Implemented a getSymbol method to return the symbol and pass the test. BadType
  // modified from later test.
  public void testSymbol() throws BadType {
    Symbol expectedSymbol = Symbol.PLUS;
    Entry entry = new Entry(expectedSymbol);

    assertEquals(expectedSymbol, entry.getSymbol());
    assertEquals(Type.SYMBOL, entry.getType());
  }

  @Test // Test 3 Entry class constructor for float value already sets type to Type.NUMBER so test
  // passes.
  public void getTypeReturnsGoodType() {
    Entry entry = new Entry(5.5f);
    Type type = entry.getType();
    assertNotNull(type);
    assertEquals(Type.NUMBER, type);
  }

  @Test // Test 4String entries added and getString added to be able to get the string value.
  public void getStringReturnsGoodString() throws BadType {
    Entry entry = new Entry("Hello");
    String str = entry.getString();
    assertEquals("Hello", str);
  }

  @Test // Test 5 Modified getString method to throw BadType for entries that are non string.
  public void getStringThrowsBadTypeForNonString() {
    Entry entry = new Entry(5.5f);
    assertThrows(BadType.class, entry::getString);
  }

  @Test // Test 6 Updated getSymbol method to throw BadType if symbol is not Type.SYMBOL.
  public void getSymbolThrowsBadTypeForNonSymbol() {
    Entry entry = new Entry(10.5f);
    assertThrows(BadType.class, entry::getSymbol);
  }

  @Test // Test 7 Modified getValue method to throw BadType for non number entries.
  public void getValueThrowsBadType() {
    Entry entry = new Entry(Symbol.PLUS);
    assertThrows(BadType.class, entry::getValue);
  }

}
