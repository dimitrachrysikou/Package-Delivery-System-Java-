import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);

        ArrayList<Package> pack = new ArrayList<>();
        int choice;

        do {
            System.out.println("Menu:");
            System.out.println("1. Simple package");
            System.out.println("2. Insured package");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = keyboard.nextInt();
            keyboard.nextLine();

            
            if(choice == 1){
                System.out.print("Dwse to ID: ");
                String id = keyboard.nextLine();
                


                boolean exists = false;
                for (Package x : pack) {
                    if (x.getId().equals(id)) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println("Yparxei hdh paketo me auto to id");
                    break;
                }


                else{
                    System.out.print("Dwse to baros: ");
                    double weight = keyboard.nextDouble();
                    keyboard.nextLine();

                    Package simplePackage = new Package(id, weight);
                    pack.add(simplePackage);
                    System.out.println("ID:" + id + " Weight:" + weight + " Poso:" + simplePackage.computeCost() );
                }   
            }
            else if(choice == 2){
                System.out.print("Dwse to ID: ");
                String id = keyboard.nextLine();


                boolean exists = false;
                for (Package x : pack) {
                    if (x.getId().equals(id)) {
                        exists = true;
                        break;
                    }
                }
                if (exists) {
                    System.out.println("Error: A package with this ID already exists.");
                    break;
                }



                System.out.print("Dwse to baros: ");
                double weight = keyboard.nextDouble();
                keyboard.nextLine();

                Package insuredPackage = new InsuredPackage(id, weight);
                pack.add(insuredPackage);
                System.out.println("ID:" + id + " Weight:" + weight + " Poso:" + insuredPackage.computeCost());
            }
            else if(choice == 3){
                double totalCost = 0;
                System.out.println("Ola ta paketa:");

                for (Package x : pack) {
                    System.out.println(x);
                    totalCost = totalCost + x.computeCost();
                }
                System.out.printf("To synoliko poso einai",totalCost);

            }
            else{
                System.out.println("Lathos epilogh, epeleje jana");
            } 
            
        }while (choice !=3);
    }

}
