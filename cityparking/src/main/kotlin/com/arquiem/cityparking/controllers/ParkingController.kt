package com.arquiem.cityparking.controllers

import com.arquiem.cityparking.models.ParkingEntry
import com.arquiem.cityparking.service.ParkingService
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/parking/entries")
class ParkingController(
    private val service: ParkingService
) {

    @PostMapping
    fun registerEntry(@RequestBody entry: ParkingEntry): ParkingEntry {
        return service.registerEntry(entry)
    }

    @GetMapping("/{plate}")
    fun findByPlate(@PathVariable plate: String): ParkingEntry {
        return service.findByPlate(plate)
    }

    @DeleteMapping("/{plate}")
    fun removeByPlate(@PathVariable plate: String) {
        service.removeByPlate(plate)
    }
}
