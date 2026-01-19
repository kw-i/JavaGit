import java.util.Scanner;
public class AdderTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Adder a = new Adder();

        System.out.print("Enter first number: ");   
        a.setNum1(input.nextInt());
        
        System.out.print("Enter second number: ");
        a.setNum2(input.nextInt());
        System.out.println("Sum = " + a.add());


        input.close();
    }
}
