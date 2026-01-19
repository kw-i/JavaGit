//NAME: LACSON, JOHN JEFFERSON E. COM251 1/12/2026
import java.util.Scanner;
public class PasswordCreatorTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PasswordCreator checker = new PasswordCreator();
        boolean continueLoop = true;
        checker.setPassword();
        while (continueLoop == true){
            System.out.println("STUDENT PROFILE CHECKER");
            System.out.println("");
            System.out.println("Logging in...");
            System.out.println("");
            if (checker.checkPassword() == true){
                while (true){
                    System.out.println("MENU");
                    System.out.println("1. DISPLAY PROFILE");
                    System.out.println("2. DISPLAY POEM");
                    System.out.println("3. CHANGE PASSWORD");
                    System.out.println("4. LOGOUT");
                    System.out.println("5. EXIT PROGRAM");
                    System.out.print("Select option(1-4): ");
                    int option = input.nextInt();
                    System.out.println("");
                    if (option == 1){
                        System.out.println("|        STUDENT PROFILE        |");
                        System.out.println("|                               |");
                        System.out.println("|Name: Lacson, John jefferson E.|");
                        System.out.println("|Course: BSCS.                  |");
                        System.out.println("|Birth date: Nov 7, 2006.       |");
                        System.out.println("|Scholarship: AMLIG.            |");
                        System.out.println("|MBTI: ENTJ                     |");
                        System.out.println("|ENNEAGRAM: 3w4                 |");
                        System.out.println("");
                    }
                    else if (option == 2){
                        System.out.println("The one pride refused");
                        System.out.println("");
                        System.out.println("She made my heart flutter,");
                        System.out.println("My chest burning with flames.");
                        System.out.println("I want to tell her,");
                        System.out.println("I want to end these games.");
                        System.out.println("");
                    }
                    else if (option == 3){
                        checker.setPassword();
                    }
                    else if (option == 4){
                        System.out.println("Logging out...");
                        System.out.println("");
                        break;
                    }
                    else if (option == 5){
                        System.out.print("Thank you for using the program! Exiting...");
                        continueLoop = false;
                        break;
                    }
                    else{
                        System.out.print("Please re-enter option.");
                        System.out.println("");
                    }
                }
            }
        }
    input.close();
    }
}
