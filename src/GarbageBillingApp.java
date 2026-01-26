import java.util.Scanner;

public class GarbageBillingApp {
    public static void main(String[] args) {
        GarageServices garageServices = new GarageServices();
        Scanner sc = new Scanner(System.in);
        System.out.println("---------------------Singh Car Services Center---------------------");

        while (true){
            System.out.println("1.Add Customer");
            System.out.println("2.Display Services");
            System.out.println("3.Exit ");
            System.out.println("Enter Your Choice: ");
            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter Customer Name: ");
                    String name = sc.next();
                    System.out.println("Enter Phone Number: ");
                    String phone = sc.next();
                    System.out.println("Enter Car Number: ");
                    String carNum = sc.next();
                    System.out.println("Enter Car Model: ");
                    String model = sc.next();
                    garageServices.addCustomers(name,phone,carNum,model);
                    break;
                case 2:
                    System.out.println("Enter Car Number: ");
                    String carNo = sc.next();
                    garageServices.createInvoice(carNo);
                    break;
                case 3:
                    System.out.println("Exiting......Thank You!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice. Try Again..");
            }
        }
    }
}
//Read ME Text
//
//1) Go to Folder GarageBillingApp.
//2) Open Terminal in this folder.
//3) Run this cmd - java -jar jarfilename.jar