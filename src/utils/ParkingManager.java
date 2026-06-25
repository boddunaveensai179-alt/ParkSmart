package utils;

import java.util.ArrayList;
import models.Vehicle;

public class ParkingManager {

    ArrayList<Vehicle> vehicles =
            new ArrayList<>();

    VehicleDAO dao =
            new VehicleDAO();

    // =========================
    // LOAD DATA
    // =========================

    public void loadVehiclesFromFile() {

        System.out.println(
                "Loading Data From PostgreSQL..."
        );
    }

    // =========================
    // GET OCCUPIED SLOTS
    // =========================

    public ArrayList<Integer> getOccupiedSlots() {

        return new ArrayList<>();
    }

    // =========================
    // ADD VEHICLE
    // =========================

    public void addVehicle(
            String num,
            String owner,
            int slot,
            int time) {

        dao.addVehicle(
                num,
                owner,
                slot,
                time
        );
    }

    // =========================
    // REMOVE VEHICLE
    // =========================

    public void removeVehicle(
            String num) {

        dao.removeVehicle(num);
    }

    // =========================
    // DISPLAY VEHICLES
    // =========================

    public void displayVehicles() {

        dao.displayVehicles();
    }

    // =========================
    // GET SLOT NUMBER
    // =========================

    public int getVehicleSlot(
            String num) {

        System.out.println(
                "Vehicle Slot Lookup handled by Database"
        );

        return -1;
    }

    // =========================
    // CALCULATE FEE
    // =========================

   public void calculateFee(
        String num) {

    dao.calculateFee(num);
}
}