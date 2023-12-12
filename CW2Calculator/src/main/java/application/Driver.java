package application;

/**
 * A driver class that sets up the MVC framework and begins the application.
 */
public class Driver {

  /**
   * The entry point for the calculator.
   * 
   * @param args ignored - could be used to choose which view to load in future?
   */
  public static void main(String[] args) {
    CalcModel model = new CalcModel();
    ViewInterface view = CalcView.getInstance(); // Use CalcView as the primary view

    new CalcController(model, view);
    view.startView();
  }
}
