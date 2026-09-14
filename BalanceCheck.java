import java.util.Scanner;

public class BalanceCheck {
    private static int accountBalance =1000;
    public static void main(String[] args) {
     System.out.print("Enter the amount to Withdraw");
     Scanner withdrawInput = new Scanner(System.in);
     int withdrawAmt = withdrawInput.nextInt();
     withdrawInput.close();
     if(withdrawAmt > accountBalance){
         throw new InsufficientBalanceException("Insufficient Balance");
     }
     else{
         System.out.println("Withdraw successful");
     }
    }
}
