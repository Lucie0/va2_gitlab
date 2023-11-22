package cz.mendelu.pef.petstore

import cz.mendelu.pef.petstore.ui.screens.petDetail.WeightUnitsEnum
import org.junit.Test
import org.junit.Assert.*

class WeightUtilsUnitTests {

    @Test
    fun kgs_to_lbs_is_correct() {
        assertEquals(
            22.04,
            /*actual*/ WeightUnitsEnum.convertKgsToLbs(10.0),
            /*delta*/ 0.1
        )
    }

    @Test
    fun kgs_to_lbs_is_incorrect() {
        assertNotEquals(
            2255.0,
            /*actual*/ WeightUnitsEnum.convertKgsToLbs(10.0),
            /*delta*/ 0.1
        )
    }
}