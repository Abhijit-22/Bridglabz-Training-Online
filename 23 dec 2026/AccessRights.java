
import java.util.Scanner;

public class AccessRights {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        if (code < 0) {
            System.out.println("Invalid Permission Code");
            sc.close();
            return;
        }

        boolean view = (code & 1) != 0;

        boolean edit = (code & 2) != 0;

        boolean delete = (code & 4) != 0;

        System.out.println("\n----- ACCESS RIGHTS -----");

        System.out.println("View: " + (view ? "Yes" : "No"));

        System.out.println("Edit: " + (edit ? "Yes" : "No"));

        System.out.println("Delete: " + (delete ? "Yes" : "No"));

        sc.close();
    }
}
