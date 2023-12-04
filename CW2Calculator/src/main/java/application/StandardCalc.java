package application;

public class StandardCalc {

  public static float evaluateInfix(String expression) throws InvalidExpression {
    String[] tokens = expression.split("\\s+");
    float result = Float.parseFloat(tokens[0]);

    for (int i = 1; i < tokens.length; i += 2) {
      String operator = tokens[i];
      float operand = Float.parseFloat(tokens[i + 1]);

      if (operator.equals("+")) {
        result += operand;
      } else if (operator.equals("-")) {
        result -= operand;
      } else {
        throw new InvalidExpression("Invalid expression: " + expression);
      }
    }
    return result;
  }
}
