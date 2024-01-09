package cz.mendelu.pef.thoughtsreader.model

import java.io.Serializable

open class UIState<T, E>
    (
    var loading: Boolean = true,
    var data: T? = null,
    var errors: E? = null) : Serializable {
}