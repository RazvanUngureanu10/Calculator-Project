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

  /**
   * Constructs a new CalcController with a provided model and view. Sets up observation for
   * calculation and type change events in the view.
   * 
   * @param model The calculator model used to evaluate.
   * @param view The view interface that represents what the calculator shows/displays.
   */
  public CalcController(CalcModel model, ViewInterface view) {
    this.myModel = model;
    this.myView = view;

    this.myView.addCalculateObserver(this::handleCalculation);
    this.myView.addTypeObserver(this::handleTypeChange);
  }

  /**
   * Handles the calculation event triggered from the view. Evaluates expression written in view
   * using model and updates the view with the new evaluated result.
   * 
   */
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

  /**
   * Handles the type change even triggered from view.
   * Updates the current operation type in model.
   * 
   * @param type The new operation type selected.
   */
  private void handleTypeChange(OpType type) {
    myModel.setCurrentOpType(type);
  }
}
