package cz.mendelu.pef.thoughtsreader.architecture

import com.squareup.moshi.JsonDataException
import retrofit2.Response
import java.net.SocketTimeoutException
import java.net.UnknownHostException

interface IBaseRemoteRepository {

    // todo interceptor ze StackOverflow
    fun <T: Any> processResponse(call: Response<T>): CommunicationResult<T> {
        try {
            if (call.isSuccessful) {
                call.body()?.let {
                    return CommunicationResult.Success(it)
                } ?: kotlin.run {
                    return CommunicationResult.Error(
                        CommunicationError(
                            call.code(),
                            call.errorBody().toString()
                        )
                    )
                }
            } else if (call.code() == NO_INTERNET_CONNECTION_CODE) {
                return CommunicationResult.ConnectionError()

            } else {
                return CommunicationResult.Error(CommunicationError(call.code(), call.errorBody().toString()))
            }

        } catch (ex: UnknownHostException) {
            return CommunicationResult.Exception(ex)
        } catch (ex: JsonDataException) {
            // chybny format dat v jsonu
            return CommunicationResult.Exception(ex)
        } catch (socketException: SocketTimeoutException){
            return CommunicationResult.ConnectionError()
        } catch (ex: Exception) {
            return CommunicationResult.Exception(ex)
        }
    }
}