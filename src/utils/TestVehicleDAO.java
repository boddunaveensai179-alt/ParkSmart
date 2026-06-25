package utils;

public class TestVehicleDAO {

    public static void main(String[] args) {

        VehicleDAO dao = new VehicleDAO();

        dao.displaySlots();

        dao.displayVehicles();

        // dao.searchVehicle("TS1790");

        // dao.removeVehicle("TS1790");
    }
}