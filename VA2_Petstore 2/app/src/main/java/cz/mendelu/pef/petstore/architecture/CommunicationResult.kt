package cz.mendelu.pef.petstore.architecture

sealed class CommunicationResult<out T: Any> { // sablona, ktera muze prijmout jakakoli data, out -> aby bral s rezervou to pretypovavani, ignorace pretypovani
    // uspech
    class Success<T: Any>(val data: T?): CommunicationResult<T>()
    // chyba
    class Error(val error: cz.mendelu.pef.petstore.architecture.Error): CommunicationResult<Nothing>()
    class CommunicationError(): CommunicationResult<Nothing>()
    // chyba -- napr. zmena struktury jsonu z api
    class Exception(val exception: Throwable): CommunicationResult<Nothing>()
}