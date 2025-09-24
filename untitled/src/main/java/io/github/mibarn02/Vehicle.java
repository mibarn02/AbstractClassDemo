package io.github.mibarn02;

public abstract class Vehicle {
    private String vin;
    private int manufactureYear;
    private final VehicleTypes vehicleType;

    public Vehicle(String vin, int manufactureYear) {
        this.vin = vin;
        this.manufactureYear = manufactureYear;
        this.vehicleType = vehicleType;
    }


    public String getVin() {
        return vin;
    }

    public int getManufactureYear() {
        return manufactureYear;
    }

    public VehicleTypes getVehicleType() {
        return vehicleType;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
            sb.append("Vehicle Information\n");
            sb.append("\tVIN: ").append(vin).append("\n");
            sb.append("\tManufacture Year: ").append(manufactureYear).append("\n");



            return sb.toString();


    }
}
