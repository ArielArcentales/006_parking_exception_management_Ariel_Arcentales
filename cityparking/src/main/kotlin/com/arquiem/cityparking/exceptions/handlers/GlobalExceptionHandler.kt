package com.arquiem.cityparking.exceptions.handlers

import com.arquiem.cityparking.exceptions.BlacklistedPlateException
import com.arquiem.cityparking.exceptions.CarAlreadyParkedException
import com.arquiem.cityparking.exceptions.CarNotFoundException
import com.arquiem.cityparking.exceptions.InvalidPlateFormatException
import com.arquiem.cityparking.exceptions.ParkingFullException
import com.arquiem.cityparking.exceptions.ParkingTimeExceededException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(ParkingFullException::class)
    fun handleFull(ex: ParkingFullException): ResponseEntity<ErrorResponse> =
        ResponseEntity(ErrorResponse(ex.message ?: "Parqueadero lleno", 400), HttpStatus.BAD_REQUEST)

    @ExceptionHandler(CarAlreadyParkedException::class)
    fun handleAlreadyParked(ex: CarAlreadyParkedException): ResponseEntity<ErrorResponse> =
        ResponseEntity(ErrorResponse(ex.message ?: "Auto ya registrado", 400), HttpStatus.BAD_REQUEST)

    @ExceptionHandler(InvalidPlateFormatException::class)
    fun handleInvalidPlate(ex: InvalidPlateFormatException): ResponseEntity<ErrorResponse> =
        ResponseEntity(ErrorResponse(ex.message ?: "Formato de placa inválido", 400), HttpStatus.BAD_REQUEST)

    @ExceptionHandler(BlacklistedPlateException::class)
    fun handleBlacklisted(ex: BlacklistedPlateException): ResponseEntity<ErrorResponse> =
        ResponseEntity(ErrorResponse(ex.message ?: "Placa en lista negra", 403), HttpStatus.FORBIDDEN)

    @ExceptionHandler(CarNotFoundException::class)
    fun handleNotFound(ex: CarNotFoundException): ResponseEntity<ErrorResponse> =
        ResponseEntity(ErrorResponse(ex.message ?: "Auto no encontrado", 404), HttpStatus.NOT_FOUND)

    @ExceptionHandler(ParkingTimeExceededException::class)
    fun handleTimeExceeded(ex: ParkingTimeExceededException): ResponseEntity<ErrorResponse> =
        ResponseEntity(ErrorResponse(ex.message ?: "Tiempo de parqueo excedido", 400), HttpStatus.BAD_REQUEST)
}
