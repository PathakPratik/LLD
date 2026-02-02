package org.example.ParkingSlot;

import lombok.*;
import org.example.Vehicle.Vehicle;

@Getter
@Setter
@RequiredArgsConstructor
public class ParkingSlot {
    @NonNull  String name;
    @Builder.Default boolean isAvailable = Boolean.TRUE;
    Vehicle vehicle;
    @NonNull ParkingSlotType parkingSlotType;

    protected void addVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isAvailable = Boolean.FALSE;
    }

    protected void removeVehicle(Vehicle vehicle) {
        this.vehicle = null;
        this.isAvailable = Boolean.TRUE;
    }
}
