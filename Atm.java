import java.util.Scanner;
public class Atm {
    public static void main(String[] args){
        double balance = 5000;
        Scanner sc=new Scanner(System.in);
        System.out.println("------- ATM menu-------");
        System.out.println("1.balance");
        System.out.println("2.withdraw");
        System.out.println("3.deposit");
        System.out.println("4.Exit");
        System.out.print("enter choice: ");
        String choice=sc.nextLine();
        switch(choice){
            case "balance":
                System.out.println("balance amount: "+ balance);
                break;
            case "withdraw":
                System.out.print("enter amount: ");
                double amount=sc.nextDouble();
                if(amount >0 && amount<= balance){
                    System.out.println("amount withdraw successfully!");
                    balance=balance - amount;
                    System.out.println("balance: "+ balance);
                }
                else{
                    System.out.println("insufficient balance.");
                }
            break;
            case "deposit":
                System.out.print("enter the amount: ");
                double money=sc.nextDouble();
                if(money >0){
                System.out.println("amount deposited successfully!");
                balance =balance + money;
                System.out.println("balance: "+ balance);
                }
            break;
            case "Exit":
                System.out.println("thank you for using atm!");
                break;
            default:
                System.out.println("invalid information.");
        }   
        sc.close();

    }
    
}
