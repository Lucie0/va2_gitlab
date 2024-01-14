package cz.mendelu.pef.thoughtsreader

import cz.mendelu.pef.thoughtsreader.ui.extension.removeDashesFromText
import org.junit.Assert
import org.junit.Test


class StringUnitTest {
    @Test
    fun removing_dashes_from_string_correct() {
        val str1 = "train_string"
        val str2 = str1.removeDashesFromText()
        Assert.assertEquals("train string", str2)
    }
}