package ATM_Project;


import java.util.Scanner;

public class ATM {
    int PIN = 2345;
    float Balance;

    public void CheckPin(){
        System.out.println("Enter Your PIN Here:");
        Scanner sc = new Scanner(System.in);
        int EnterdPin = sc.nextInt();
        if(EnterdPin == PIN){
            Menu();
        }
        else{
            System.out.println("PIN is Incorrect");
        }

    }
    public void Menu(){
        System.out.println(" 1. A/C Deposit Money");
        System.out.println(" 2. Withdraw Money");
        System.out.println(" 3. Check A/c Balance");
        System.out.println(" 4. EXIT");

    }

    public void WithdrawlMoney(){
        System.out.println("Enter your Amount Here: ");
        Scanner sc = new Scanner(System.in);
        int Money = sc.nextInt();
        if( Balance > Money){
            System.out.println("Money WithDrawl Successfully");
        }else{
            System.out.println("Insufficient Balance");
        }
        Menu();
    }

    public void CheckBalance(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Check Your Balance");
        System.out.println("Your Balance is"+ Balance);
        Menu();
    }

    public void Moneydeposit(){
        System.out.println("Enter Your Money to Deposit: ");
        Scanner sc = new Scanner(System.in);
        float Money = sc.nextFloat();
        Balance = Balance + Money;
        System.out.println("Money Deposit SuccessFully");
        Menu();
    }

    public void Exit(){
        System.out.println("Thank you So Much for Coming");
    }


}
