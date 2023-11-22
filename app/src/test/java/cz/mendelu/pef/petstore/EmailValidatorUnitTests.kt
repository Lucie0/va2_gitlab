package cz.mendelu.pef.petstore

import cz.mendelu.pef.petstore.extension.isValidEmail
import org.junit.Test
import org.junit.Assert.*

class EmailValidatorUnitTests {

    @Test
    fun email_is_valid() {
        val emailInput = "email@domain.com"
        assertEquals(/*expected*/ true, /*actual*/ emailInput.isValidEmail())
    }

    @Test
    fun email_is_invalid_1() {
        val emailInput = "emaildomain.com"
        assertEquals(/*expected*/ false, /*actual*/ emailInput.isValidEmail())
    }

    @Test
    fun email_is_invalid_2() {
        val emailInput = "email@domaincom"
        assertEquals(/*expected*/ false, /*actual*/ emailInput.isValidEmail())
    }

    @Test
    fun email_is_invalid_3() {
        val emailInput = ".@domain.com"
        assertEquals(/*expected*/ false, /*actual*/ emailInput.isValidEmail())
    }

    @Test
    fun email_is_invalid_4() {
        val emailInput = "email@dg."
        assertEquals(/*expected*/ false, /*actual*/ emailInput.isValidEmail())
    }

    @Test
    fun email_is_invalid_5() {
        val emailInput = ".@."
        assertEquals(/*expected*/ false, /*actual*/ emailInput.isValidEmail())
    }

    @Test
    fun email_is_invalid_6() {
        val emailInput = "a.@domain.c"
        assertEquals(/*expected*/ false, /*actual*/ emailInput.isValidEmail())
    }



}