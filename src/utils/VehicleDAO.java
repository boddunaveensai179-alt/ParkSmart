package utils;

import java.sql.*;

public class VehicleDAO {

    // ADD VEHICLE

    public void addVehicle(
            String number,
            String owner,
            int slot,
            int time) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO vehicles VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, number);
            ps.setString(2, owner);
            ps.setInt(3, slot);
            ps.setInt(4, time);

            ps.executeUpdate();

            // UPDATE SLOT STATUS

            String updateSlot =
                    "UPDATE parking_slots " +
                    "SET status='OCCUPIED' " +
                    "WHERE slot_id=?";

            PreparedStatement ps2 =
                    con.prepareStatement(updateSlot);

            ps2.setInt(1, slot);

            ps2.executeUpdate();

            System.out.println(
                    "Vehicle Added Successfully");

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    // DISPLAY ALL VEHICLES

    public void displayVehicles() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM vehicles";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            System.out.println(
                    "\n===== VEHICLES =====");

            while(rs.next()) {

                System.out.println(
                        "Vehicle No : "
                        + rs.getString("vehicle_number")
                );

                System.out.println(
                        "Owner      : "
                        + rs.getString("owner_name")
                );

                System.out.println(
                        "Slot ID    : "
                        + rs.getInt("slot_id")
                );

                System.out.println(
                        "Time       : "
                        + rs.getInt("parking_time")
                );

                System.out.println(
                        "---------------------");
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    // SEARCH VEHICLE

    public void searchVehicle(
            String vehicleNo) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM vehicles " +
                    "WHERE vehicle_number=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, vehicleNo);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                System.out.println(
                        "Vehicle Found");

                System.out.println(
                        "Owner : "
                        + rs.getString("owner_name"));

                System.out.println(
                        "Slot  : "
                        + rs.getInt("slot_id"));

                System.out.println(
                        "Time  : "
                        + rs.getInt("parking_time"));

            } else {

                System.out.println(
                        "Vehicle Not Found");
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    // REMOVE VEHICLE

    public void removeVehicle(
            String vehicleNo) {

        try {

            Connection con =
                    DBConnection.getConnection();

            // GET SLOT FIRST

            String getSlot =
                    "SELECT slot_id " +
                    "FROM vehicles " +
                    "WHERE vehicle_number=?";

            PreparedStatement ps1 =
                    con.prepareStatement(getSlot);

            ps1.setString(1, vehicleNo);

            ResultSet rs =
                    ps1.executeQuery();

            int slot = -1;

            if(rs.next()) {

                slot =
                        rs.getInt("slot_id");
            }

            // DELETE VEHICLE

            String deleteSql =
                    "DELETE FROM vehicles " +
                    "WHERE vehicle_number=?";

            PreparedStatement ps2 =
                    con.prepareStatement(deleteSql);

            ps2.setString(1, vehicleNo);

            ps2.executeUpdate();

            // FREE SLOT

            if(slot != -1) {

                String freeSlot =
                        "UPDATE parking_slots " +
                        "SET status='AVAILABLE' " +
                        "WHERE slot_id=?";

                PreparedStatement ps3 =
                        con.prepareStatement(freeSlot);

                ps3.setInt(1, slot);

                ps3.executeUpdate();
            }

            System.out.println(
                    "Vehicle Removed Successfully");

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    // DISPLAY SLOTS

    public void displaySlots() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM parking_slots " +
                    "ORDER BY slot_id";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            System.out.println(
                    "\n===== PARKING SLOTS =====");

            while(rs.next()) {

                System.out.println(
                        "Slot : "
                        + rs.getInt("slot_id")
                        + " Status : "
                        + rs.getString("status"));
            }

            con.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
    // CALCULATE FEE AND SAVE TRANSACTION

public void calculateFee(String vehicleNo) {

    try {

        Connection con =
                DBConnection.getConnection();

        String sql =
                "SELECT parking_time " +
                "FROM vehicles " +
                "WHERE vehicle_number=?";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ps.setString(1, vehicleNo);

        ResultSet rs =
                ps.executeQuery();

        if(rs.next()) {

            int parkingTime =
                    rs.getInt("parking_time");

            int fee =
                    parkingTime * 20;

            System.out.println(
                    "Parking Fee = ₹" + fee
            );

            String insertTransaction =
                    "INSERT INTO transactions " +
                    "(vehicle_number,fee) " +
                    "VALUES(?,?)";

            PreparedStatement ps2 =
                    con.prepareStatement(
                            insertTransaction
                    );

            ps2.setString(
                    1,
                    vehicleNo
            );

            ps2.setInt(
                    2,
                    fee
            );

            ps2.executeUpdate();

            System.out.println(
                    "Transaction Saved Successfully"
            );

        } else {

            System.out.println(
                    "Vehicle Not Found"
            );
        }

        con.close();

    } catch(Exception e) {

        e.printStackTrace();
    }
}
}