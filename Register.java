import java.util.*;

public class Register {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("College Event Registration");
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Event: ");
        String event = sc.nextLine();

        if(name.isEmpty() || event.isEmpty())
            System.out.println("❌ Registration Failed");
        else
            System.out.println("🎉 Registration Successful");
    }
}
