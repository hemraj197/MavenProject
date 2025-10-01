/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.mavenproject1;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author hrkha
 */
public class JunitClassTest {
    
    public JunitClassTest() {
    }

    @Test
    public void testVariable() {
        JunitClass myUnit = new JunitClass();
        assertTrue(myUnit.variable1 < myUnit.variable2);
    }
    
    @Test
    public void testArray(){
        JunitClass myUnit = new JunitClass();
        assertArrayEquals(myUnit.array1, myUnit.array2);
    }
    
    @org.junit.Test
    public void testConcatenate(){
        System.out.println("concatenate");
        String firstString = "one";
        String secondString = "two";
        JunitClass instance = new JunitClass();
        String expResult = "onetwo";
        String result = instance.concatenate(firstString, secondString);
        assertEquals(expResult, result);
    }
    
}
