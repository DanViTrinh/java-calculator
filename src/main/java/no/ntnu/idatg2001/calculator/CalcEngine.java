package no.ntnu.idatg2001.calculator;

/**
 * The main part of the calculator doing the calculations.
 *
 * @author: (none yet)
 * @version 0.1 (incomplete)
 */
public class CalcEngine
{
    // Put instance variables here.
    private static final String TITLE ="Calculator";
    private static final String AUTHOR ="IDATG2001";
    private static final String VERSION ="v1.0-SNAPSHOT";

    private int displayValue;
    private int firstStoredValue;
    private String arithmeticOperator;
    //keeps previous number on display;
    private boolean newNumber;



    /**
     * Create a CalcEngine.
     */
    public CalcEngine()
    {
        displayValue = 0;
        firstStoredValue = 0;
        arithmeticOperator = "none";
        newNumber = false;
    }

    /**
     * @return The value that should currently be displayed
     * on the calculator display.
     */
    public int getDisplayValue()
    {
        return this.displayValue;
    }

    /**
     * A number button was pressed.
     * Either start a new operand, or incorporate this number as
     * the least significant digit of an existing one.
     * @param number The number pressed on the calculator.
     */
    public void numberPressed(int number)
    {
        if(newNumber){
            displayValue = 0;
            newNumber = false;
        }
        displayValue = displayValue*10 + validNumber(number);

    }

    /**
     * Checks if the number given is between 0 and 9
     * @param number to be checked
     * @return either 0 or 10 for wrong numbers and the given number for correct numbers
     */
    public int validNumber(int number){
        if(number > 9 ){
            return 9;
        } else if (number <0){
            return 0;
        }
        return number;
    }

    /**
     * The 'plus' button was pressed.
     */
    public void plus()
    {
        firstStoredValue = displayValue;
        arithmeticOperator = "plus";
        newNumber = true;

    }

    /**
     * The 'minus' button was pressed.
     */
    public void minus()
    {
        firstStoredValue = displayValue;
        arithmeticOperator = "minus";
        newNumber = true;
    }

    /**
     * The '=' button was pressed.
     */
    public void equals()
    {
        if(arithmeticOperator.equals("plus")){
            displayValue = firstStoredValue + displayValue;
        } else if(arithmeticOperator.equals("minus")){
            displayValue = firstStoredValue -displayValue;
        }
        resetStorage();
        newNumber = true;
    }

    /**
     * resets the storage
     */
    public void resetStorage(){
        arithmeticOperator = "none";
        firstStoredValue = 0;
    }
    /**
     * The 'C' (clear) button was pressed.
     */
    public void clear()
    {
        displayValue = 0;
        resetStorage();
    }

    /**
     * @return The title of this calculation engine.
     */
    public String getTitle()
    {
        return TITLE;
    }

    /**
     * @return The author of this engine. This string is displayed as it is,
     * so it should say something like "Written by H. Simpson".
     */
    public String getAuthor()
    {
        return AUTHOR;
    }

    /**
     * @return The version number of this engine. This string is displayed as
     * it is, so it should say something like "Version 1.1".
     */
    public String getVersion()
    {
        return VERSION;
    }
}
