import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Accra - Madina"),
            new Taxi("GT-5678-24", 10.00, true),
            new IntercityBus("AS-9012-24", 50, 25.00, "Ghana Express"),
            new VipBus("BA-3456-24", 30, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.printf(Locale.US, "%s | Fare for 20 km: %.2f%n",
                    vehicle.getDetails(), vehicle.calculateFare(20));
        }
    }
}
