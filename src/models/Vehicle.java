package models;

public class Vehicle {

    public String vehicleNumber;
    public String ownerName;
    public int slotId;
    public int parkingTime;

    public Vehicle(String vehicleNumber,
                   String ownerName,
                   int slotId,
                   int parkingTime) {

        this.vehicleNumber = vehicleNumber;
        this.ownerName = ownerName;
        this.slotId = slotId;
        this.parkingTime = parkingTime;
    }

    public void display() {

        System.out.println(
                vehicleNumber +
                " | " +
                ownerName +
                " | Slot: " +
                slotId +
                " | Time: " +
                parkingTime
        );
    }
}