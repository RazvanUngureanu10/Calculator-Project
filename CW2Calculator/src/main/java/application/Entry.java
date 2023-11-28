package application;

/**
 * @author Razvan Represents entry in the calculator which contains a float number, a symbol, a
 *         string and a type.
 */
public class Entry {
  private float number; // Value associated with entry.
  private Symbol other; // Symbol associated with entry.
  private String str; // String associated with entry.
  private Type type; // Type of current entry(STRING, NUMBER, SYMBOL OR INVALID).

  /**
   * Constructs an entry object with a number value.
   * 
   * @param value The numerical value of Entry.
   * 
   */
  public Entry(float value) { // Constructs an entry object with a number value.
    this.number = value;
    this.type = Type.NUMBER;

  }

  /**
   * Constructs an entry object with string value.
   * 
   * @param str The string value created of the Entry.
   * 
   */
  public Entry(String str) { // Constructs an entry object with string value.
    this.str = str;
    this.type = Type.STRING;
  }

  /**
   * Constructs an entry object for symbol.
   * 
   * @param which The symbol of Entry.
   * 
   */
  public Entry(Symbol which) { // Constructs an entry object for a symbol.
    this.other = which;
    this.type = Type.SYMBOL;
  }

  /**
   * Gets the type of the Entry.
   * 
   * @return The type of Entry.
   * 
   */
  public Type getType() { // Gets the type of entry.
    return type;
  }

  /**
   * Gets the string value of entry.
   * 
   * @return The string value of entry.
   * @throws BadType If the Entry is not STRING type.
   */
  public String getString() throws BadType { // Gets string value of the entry.
    if (type == Type.STRING) { // Throws BadType if Entry is not of type STRING.
      return str;
    } else {
      throw new BadType("Invalid type: Expected STRING");
    }
  }

  /**
   * Gets symbol of entry.
   * 
   * @return The symbol of Entry.
   * @throws BadType If the entry is not SYMBOL type.
   */
  public Symbol getSymbol() throws BadType { // Gets the symbol of entry.
    if (this.type == Type.SYMBOL) { // Throws BadType if Entry is not of SYMBOL type.
      return this.other;
    } else {
      throw new BadType("Invalid type: Expected SYMBOL");
    }
  }

  /**
   * Gets numeric value of Entry.
   * 
   * @return The numeric value of entry.
   * @throws BadType if Entry is not NUMBER type.
   */
  public float getValue() throws BadType { // Gets numeric value of the Entry
    if (this.type == Type.NUMBER) { // Throws BadType if Entry is not NUMBER type.
      return this.number;
    } else {
      throw new BadType("Invalid type: Expected NUMBER");
    }


  }
}


