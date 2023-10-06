package cz.mendelu.pef.petstore.model

import java.io.Serializable

open class UIState<T, E>
    (
    // nacitani obrazovky
    var loading: Boolean = true,
    //  nejaka data, neznameho typu
    var data: T? = null,
    // chyby -- formularove chyby, chyby nacteni
    var errors: E? = null) : Serializable {

}