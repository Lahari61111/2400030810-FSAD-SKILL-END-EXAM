package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    public String addHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            return "Hotel ID must not be null. Please enter hotel ID manually.";
        }

        hotelRepository.save(hotel);
        return "Hotel added successfully";
    }

    public String updateHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            return "Hotel ID must not be null for update";
        }

        if (hotelRepository.existsById(hotel.getHotelId())) {
            hotelRepository.save(hotel);
            return "Hotel updated successfully";
        } else {
            return "Hotel not found with ID: " + hotel.getHotelId();
        }
    }
}