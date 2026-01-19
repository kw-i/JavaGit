public class DeliveryService {
    private String packageType;
    private String serviceType;
    private double packageWeight;
    private double packageCharge = 0.0;

    public DeliveryService(String t,String d,double p){
        packageType = t;
        serviceType = d;
        packageWeight = p;
    }
    public void DoDeliveryService(){
        if (packageType.equals("letter")){
            if (packageWeight > 0 && packageWeight < 9){
                if (serviceType.equals("Next Day Priority")){
                    packageCharge += 12.00;
                }
                else if (serviceType.equals("Next Day Standard")){
                    packageCharge += 10.50;
                }
            }
        }
        else if (packageType.equals("box")){
            if (packageWeight >= 1){
                if (serviceType.equals("Next Day Priority")){
                    packageCharge += 15.75;
                    if (packageWeight > 1){
                        packageCharge += (1.25*(packageWeight-1.00));
                    }
                }
                else if (serviceType.equals("Next Day Standard")){
                    packageCharge += 13.75;
                    if (packageWeight > 1){
                        packageCharge += (1.00*(packageWeight-1.00));
                    }
                }
                else if (serviceType.equals("2-Day")){
                    packageCharge += 7.00;
                    if (packageWeight > 1){
                        packageCharge += (0.50*(packageWeight-1.00));
                    }
                }
            }
        }
        if (packageCharge != 0.0){
            System.out.println("");
            System.out.println("Selected package type: " + packageType);
            System.out.println("Selected service type: " + serviceType);
            System.out.println("package weight: " + packageWeight);
            System.out.println("package charge: " + packageCharge);
        }else{
            System.out.println("Invalid input(s), please enter again.");
        }
    }
}
