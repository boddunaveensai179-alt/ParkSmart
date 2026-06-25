package utils;

public class TestDelete {

    public static void main(String[] args) {

        VehicleDAO dao =
                new VehicleDAO();

        dao.removeVehicle(
                "TS1790"
        );
    }
}