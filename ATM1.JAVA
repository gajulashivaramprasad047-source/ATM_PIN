
import java.util.*;
public class ATM1{
    public static void main(String[] args) {
         System.out.println("Hello Welcome To ATM");
         ATM atm=new ATM();
         atm.PIN=1234;
         atm.Balance=1000;
         atm.checkpin();
             }
}
class ATM{
    int PIN;
    float Balance;
    public void checkpin(){
        System.out.println("Enter your PIN:");
        Scanner sc=new Scanner(System.in);
        int enterpin=sc.nextInt();
        if(enterpin==PIN){
            menu();
            System.out.println("PIN is correct");
        }
        else{
            System.out.println("Enter a valid PIN");
            
        }
        }
        public void menu(){
            System.out.println("Enter oyur choice:");
            System.out.println("1. Check Balance");
            System.out.println("2.Withdraw Money");
            System.out.println("3.Deposit Money");
            System.out.println("4. Exit");

            Scanner sc=new Scanner(System.in);
            int choice=sc.nextInt();

            if(choice==1){
              checkBalance();  
            }
            else if(choice==2){
                withdrawMoney();
            }
            else if(choice==3){
                depositMoney();
            }
            else if(choice==4){
                return;
            }
            else{
                System.out.println("Enter a valid choice");
            }
        }
          
        public void checkBalance(){
            System.out.println("Your balance is:"+Balance);
            menu();
        }
         
        public void withdrawMoney(){
            System.out.println("Enter the amount to withdraw:");
            Scanner sc=new Scanner(System.in);
        float amount=sc.nextFloat();
            if(amount>Balance){
                System.out.println("Insufficient balance");
            }
            else{
                Balance = Balance - amount;
                System.out.println("Please collect your money");
                System.out.println("Money withdraw successful");
            }
            menu();
            } 
            
            
            public void depositMoney(){
                System.out.println("Enter the amount:");
                Scanner sc=new Scanner(System.in);
                float amount=sc.nextFloat();
                Balance=Balance+amount;
                System.out.println("Money deposit successsful");
                menu();
            }
             }


    
