package application;

/**
 * The controller that sits between the calculator model that does actual evaluation and the view
 * that is the part the user interfaces with.
 * 
 * @author Dave @author Razvan
 */
public class CalcController {
  private CalcModel myModel;
  private ViewInterface myView;

  public CalcController(CalcModel model, ViewInterface view) {
    this.myModel = model;
    this.myView = view;

    this.myView.addCalculateObserver(this::handleCalculation);
    this.myView.addTypeObserver(this::handleTypeChange);
  }

  private void handleCalculation() {
    String expression = myView.getExpression();
    if (expression != null && !expression.isEmpty()) {
      try {
        float result;
        OpType type = myModel.getCurrentOpType();

        if (type == OpType.STANDARD) {
          result = myModel.evaluate(expression, true); // Assuming infix expression
        } else {
          result = myModel.evaluate(expression, false); // Assuming postfix expression
        }

        myView.setAnswer(Float.toString(result));
      } catch (InvalidExpression e) {
        myView.setAnswer("Error: " + e.getMessage());
      }
    } else {
      myView.setAnswer("Invalid expression");
    }
  }

  private void handleTypeChange(OpType type) {
    myModel.setCurrentOpType(type);
  }
}
