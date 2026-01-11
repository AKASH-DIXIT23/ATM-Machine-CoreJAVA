package ATM_Project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ATM ATM = new ATM();
        ATM.CheckPin();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Choice");
        int choice = sc.nextInt();

        switch(choice){
            case 1 : ATM.Moneydeposit();
            break;
            case 2 : ATM.WithdrawlMoney();
            break;
            case 3 : ATM.CheckBalance();
            break;
            case 4 : ATM.Exit();
            break;
            default:
                System.out.println("Enter Valid choice");
        }

    }
}
