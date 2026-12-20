// Name: SARPONG DENTEH | Student ID: 22471728 | Question: 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 10.0, "Legon - Madina"),
            new Taxi("GT-5678-24", 12.0, true),
            new IntercityBus("GW-9012-24", 50, 20.0, "Intercity Express"),
            new VipBus("GV-3456-24", 30, 20.0, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf("%s | 20 km fare: GHS %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20.0));
        }
    }
}
