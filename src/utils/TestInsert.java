package utils;

public class TestInsert {

    public static void main(String[] args) {

        VehicleDAO dao =
                new VehicleDAO();

        dao.addVehicle(
                "TS1790",
                "Naveen",
                101,
                9
        );
    }
}