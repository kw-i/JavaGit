// Lacson, John jefferson E.
// Boko, Kent cesar E.
// COM251
// 1/15/2026
public class DeliveryServiceTester {
    public static void main(String[] args) {
        DeliveryService D1 = new DeliveryService("letter","Next Day Priority",7.00);
        D1.DoDeliveryService();
        DeliveryService D2 = new DeliveryService("letter","Next Day Standard",5.00);
        D2.DoDeliveryService();
        DeliveryService D3 = new DeliveryService("box","Next Day Priority",1.00);
        D3.DoDeliveryService();
        DeliveryService D4 = new DeliveryService("box","Next Day Standard",1.00);
        D4.DoDeliveryService();
        DeliveryService D5 = new DeliveryService("box","2-Day",1.00);
        D5.DoDeliveryService();
        DeliveryService D6 = new DeliveryService("box","Next Day Priority",5.00);
        D6.DoDeliveryService();
        DeliveryService D7 = new DeliveryService("box","Next Day Standard",5.00);
        D7.DoDeliveryService();
        DeliveryService D8 = new DeliveryService("box","2-Day",5.00);
        D8.DoDeliveryService();
        // Package types: "letter", "box"
        // Service types: "Next Day Priority", "Next Day Standard", "2-Day"(Only for package type: Box)
    }
}