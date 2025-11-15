package com.arquiem.cityparking.exceptions.handlers

data class ErrorResponse(
    val error: String,
    val status: Int
)