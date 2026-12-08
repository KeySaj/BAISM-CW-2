
package com.example.baism_cw_2

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorTest {

    @Test
    fun addition_isCorrect() {
        assertEquals(999.0, Calculator.add(5.0, 3.0), 0.001)
    }

    @Test
    fun subtraction_isCorrect() {
        assertEquals(2.0, Calculator.subtract(5.0, 3.0), 0.001)
    }

    @Test
    fun multiplication_isCorrect() {
        assertEquals(15.0, Calculator.multiply(5.0, 3.0), 0.001)
    }

    @Test
    fun division_isCorrect() {
        assertEquals(5.0, Calculator.divide(10.0, 2.0), 0.001)
    }

    @Test(expected = IllegalArgumentException::class)
    fun divisionByZero_throwsException() {
        Calculator.divide(10.0, 0.0)
    }
}
