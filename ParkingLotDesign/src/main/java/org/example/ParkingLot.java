package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ParkingLot {
    private String name;
    private Address address;
    private List<ParkingFloor> parkingFloors;
    private HashMap<String, Ticket> tickets;
    private static ParkingLot parkingLot = null;

    public static ParkingLot getInstance(String name, Address address, List<ParkingFloor> parkingFloors, HashMap<String, Ticket> tickets){
        if (parkingLot == null){
            parkingLot = new ParkingLot(name, address, parkingFloors, tickets);
        }
        return parkingLot;
    }
}
