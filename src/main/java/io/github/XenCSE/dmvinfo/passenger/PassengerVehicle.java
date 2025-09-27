package io.github.XenCSE.dmvinfo.passenger;

import io.github.XenCSE.dmvinfo.Vehicle;
import io.github.XenCSE.dmvinfo.VehicleTypes;

public abstract class PassengerVehicle extends Vehicle {
    private final Makes make;

    public PassengerVehicle(
            String vin,
            int manufactureYear,
            Makes make
    ) {
        super(
                vin,
                manufactureYear,
                VehicleTypes.PASSENGER
        );
        this.make = make;
    }
}
