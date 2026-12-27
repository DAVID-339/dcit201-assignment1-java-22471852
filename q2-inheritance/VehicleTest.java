/*
 * Name: David Addo
 * Student ID: 22471852
 * Question: 2 - Inheritance
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina to Legon"),
            new Taxi("GR-5678-24", 35.00, true),
            new IntercityBus("AS-1234-24", 50, 80.00, "STC"),
            new VipBus("GT-9876-24", 40, 120.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
            System.out.println();
        }
    }
}