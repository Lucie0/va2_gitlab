package cz.mendelu.pef.petstore.architecture

import com.squareup.moshi.JsonDataException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Response
import java.net.SocketTimeoutException
import java.net.UnknownHostException

// veskere repository budou dedit z tohoto -- stavy jsou ve vsech endpointech -- aby se nekopirovaly sem a tam
interface IBaseRemoteRepository {

    fun <T: Any> processResponse2(response: Response<T>) : CommunicationResult<T> {
        try {
            if (response.isSuccessful) {
                // dosla ze serveru 200, ale muze dojit prazdna odpoved
//                if (response.body() != null) {
                    // vse je ok
                    // muze byt prazdny seznam -- OSETRIT VE VM!!
                    return CommunicationResult.Success(response.body()!!)
//                } else {
                    // null body
                    //chyba -- chybi data v odpovedi
//                    return CommunicationResult.Error(
//                        Error(response.code(), response.errorBody().toString())
//                    )
//                }
            } else {
                // neuspesna odpoved
                return CommunicationResult.Error(
                    Error(response.code(), response.errorBody().toString()))
            }
        } catch (ex: UnknownHostException){
            // spatna adresa nebo chybi pripojeni k internetu
            return CommunicationResult.CommunicationError()
        } catch (ex: JsonDataException) {
            // chybny format dat v jsonu
            return CommunicationResult.Exception(ex)
        } catch (ex: SocketTimeoutException) {
            // server ma dlouho na odpoved
            return CommunicationResult.Exception(ex)
        } catch (ex: Exception) {
            return CommunicationResult.Exception(ex)
        }
    }
    fun <T: Any> processResponse(response: Response<T>) : CommunicationResult<T> {
        try {
            if (response.isSuccessful) {
                // dosla ze serveru 200, ale muze dojit prazdna odpoved
                if (response.body() != null) {
                    // vse je ok
                    // muze byt prazdny seznam -- OSETRIT VE VM!!
                    return CommunicationResult.Success(response.body()!!)
                } else {
                    // null body
                    //chyba -- chybi data v odpovedi
                    return CommunicationResult.Error(
                        Error(response.code(), response.errorBody().toString())
                    )
                }
            } else {
                // neuspesna odpoved
                return CommunicationResult.Error(
                    Error(response.code(), response.errorBody().toString()))
            }
        } catch (ex: UnknownHostException){
            // spatna adresa nebo chybi pripojeni k internetu
            return CommunicationResult.CommunicationError()
        } catch (ex: JsonDataException) {
            // chybny format dat v jsonu
            return CommunicationResult.Exception(ex)
        } catch (ex: SocketTimeoutException) {
            // server ma dlouho na odpoved
            return CommunicationResult.Exception(ex)
        } catch (ex: Exception) {
            return CommunicationResult.Exception(ex)
        }
    }
}