import java.io.*;
import java.net.*;
import java.util.*;
public class BankCli{
  public static void main(String[] args)throws Exception{
   Socket s= new Socket("localhost",5000);
   System.out.println("Client Connected...");
   
   BufferedReader in =new BufferedReader(new InputStreamReader(s.getInputStream()));
   PrintWriter out=new PrintWriter(s.getOutputStream(),true);
   Scanner sc =new Scanner(System.in);
   
    while(true){
      System.out.println("Enter the Account Number: ");
      int accNo=sc.nextInt();
      out.println(accNo);
      
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");

        System.out.println("Enter Choice:");
        int choice = sc.nextInt();
        
        int amount=0;
        if(choice==2 ||choice==3){
          System.out.println("Enter amount: ");
          amount=sc.nextInt();
        }
      out.println(choice);
      out.println(amount);
      
      if(choice == 4) {
            break;
        }
         System.out.println(in.readLine());
    }
    s.close();
       
    }

    
}


   
