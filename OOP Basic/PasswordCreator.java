import java.util.Scanner;
public class PasswordCreator{
    private String password = "";
    private String Att;
    Scanner input = new Scanner(System.in);
    public String setPassword(){
        System.out.print("Set password: ");
        password = input.nextLine();
        System.out.println("");
        return password;
    }
    public boolean checkPassword(){
        while(true){ 
            System.out.print("Enter password: ");
            Att = input.nextLine();
            System.out.println("");
            if (Att.equals(password)){
                System.out.println("Access GRANTED.");
                System.out.println("");
                return true;
            }else{
                System.out.println("Access DENIED.");
                System.out.println("");
            }
        }
        
    }
}