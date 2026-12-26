package com.nit.GitProj01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void testSumWithPositives() {
    	App a = new App();
    	int expected=300;
    	int actual=a.sum(100, 200);
        assertEquals(expected, actual);
    }
    @Test
    public void testSumWithNegetives() {
    	App a = new App();
    	int expected=-300;
    	int actual=a.sum(-100, -200);
        assertEquals(expected, actual);
    }
    @Test
    public void testSumWithMixedValues() {
    	App a = new App();
    	int expected=100;
    	int actual=a.sum(-100, 200);
        assertEquals(expected, actual);
    }
    @Test
    public void testSumWithZeros() {
    	App a = new App();
    	int expected=0;
    	int actual=a.sum(0,0);
        assertEquals(expected, actual);
    }
}
