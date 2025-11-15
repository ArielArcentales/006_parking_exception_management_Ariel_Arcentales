package com.arquiem.cityparking.service

import com.arquiem.cityparking.exceptions.BlacklistedPlateException
import com.arquiem.cityparking.exceptions.CarAlreadyParkedException
import com.arquiem.cityparking.exceptions.CarNotFoundException
import com.arquiem.cityparking.exceptions.InvalidPlateFormatException
import com.arquiem.cityparking.exceptions.ParkingFullException
import com.arquiem.cityparking.exceptions.ParkingTimeExceededException
import com.arquiem.cityparking.models.ParkingEntry
import com.arquiem.cityparking.reposotories.ParkingEntryRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime
import java.time.Duration

@Service
class ParkingService(
    private val repository: ParkingEntryRepository
) {
    private val blacklist = listOf("AAA-0001", "BBB-0002")
    private val plateRegex = Regex("^[A-Z]{3}-\\d{4}$")
    private val maxCapacity = 20
    private val maxHours = 8L

    fun registerEntry(entry: ParkingEntry): ParkingEntry {
        if (!plateRegex.matches(entry.plate)) {
            throw InvalidPlateFormatException("La placa '${entry.plate}' no cumple con el formato AAA-1234")
        }

        if (blacklist.contains(entry.plate)) {
            throw BlacklistedPlateException("La placa '${entry.plate}' está en la lista negra")
        }

        if (repository.count() >= maxCapacity) {
            throw ParkingFullException("El parqueadero está lleno. Capacidad máxima: $maxCapacity vehículos")
        }

        if (repository.existsByPlate(entry.plate)) {
            throw CarAlreadyParkedException("El auto con placa '${entry.plate}' ya está registrado")
        }

        return repository.save(entry)
    }

    fun findByPlate(plate: String): ParkingEntry {
        return repository.findByPlate(plate)
            ?: throw CarNotFoundException("No se encontró un auto con la placa '$plate'")
    }

    fun removeByPlate(plate: String) {
        val entry = repository.findByPlate(plate)
            ?: throw CarNotFoundException("No se encontró un auto con la placa '$plate'")

        val duration = Duration.between(entry.entryTime, LocalDateTime.now())
        if (duration.toHours() > maxHours) {
            throw ParkingTimeExceededException("El auto con placa '$plate' ha excedido el tiempo máximo de $maxHours horas")
        }

        repository.delete(entry)
    }
}
