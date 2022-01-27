package no.ntnu.idatg2001.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TestCalcEngine {


    @Test
    void testClearGivenZero(){
        CalcEngine calc = new CalcEngine();
        calc.numberPressed(5);
        calc.clear();
        assertEquals(0, calc.getDisplayValue());
    }

    @Test
    void testSingleDigitPressed(){
        CalcEngine calc = new CalcEngine();
        calc.numberPressed(5);
        assertEquals(5, calc.getDisplayValue());
    }

    @Test
    void testMultipleDigitsPressed(){
        CalcEngine calc = new CalcEngine();
        calc.numberPressed(5);
        calc.numberPressed(3);
        assertEquals(53, calc.getDisplayValue());
    }

    @Test
    void testInvalidDigit(){
        CalcEngine calc = new CalcEngine();
        calc.numberPressed(10);
        assertEquals(9, calc.getDisplayValue());
        calc.clear();
        calc.numberPressed(-1);
        assertEquals(0,calc.getDisplayValue());
    }


    @Test
    void testAddNumber(){
        CalcEngine calc = new CalcEngine();
        calc.numberPressed(5);
        calc.numberPressed(3);
        calc.plus();
        assertEquals(53, calc.getDisplayValue());

        calc.numberPressed(1);
        calc.numberPressed(2);
        assertEquals(12, calc.getDisplayValue());
        calc.equals();
        assertEquals(65 ,calc.getDisplayValue());


    }

}