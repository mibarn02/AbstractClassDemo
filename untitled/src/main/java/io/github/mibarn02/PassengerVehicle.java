package io.github.mibarn02;




public class PassengerVehicle extends Vehicle{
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
