public class VehicleTest {
    public static void main(String[] args){
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GR-5678-24", 15, 3.00, "Madina-Circle"),
            new Taxi("GR-9012-24", 10.00, true),
            new IntercityBus("GR-3456-24", 45, 50.00, "STC"),
            new VipBus("GR-7890-24", 30, 50.00, "VIP", true)
        };

        for(Vehicle v : vehicles){
            System.out.println(v.getDetails());
            System.out.println("Fare for 20km: " + v.calculateFare(20));
            System.out.println();
        }
    }
    
}
