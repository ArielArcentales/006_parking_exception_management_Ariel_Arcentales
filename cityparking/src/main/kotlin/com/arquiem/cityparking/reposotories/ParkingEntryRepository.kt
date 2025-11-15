package com.arquiem.cityparking.reposotories

import com.arquiem.cityparking.models.ParkingEntry
import org.springframework.data.jpa.repository.JpaRepository

interface ParkingEntryRepository : JpaRepository<ParkingEntry, Long> {
    fun existsByPlate(plate: String): Boolean
    fun findByPlate(plate: String): ParkingEntry?
}
