package org.example;

import lombok.AllArgsConstructor;
import org.example.ParkingSlot.ParkingSlot;
import org.example.ParkingSlot.ParkingSlotType;

import java.util.Map;

@AllArgsConstructor
public class ParkingFloor {
    String name;
    Map<ParkingSlotType, Map<String, ParkingSlot>> parkingSlots;

}
