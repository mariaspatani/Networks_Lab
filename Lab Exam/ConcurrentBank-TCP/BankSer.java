import java.io.*;
import java.net.*;
import java.util.*;

public class BankSer {

    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Started...");

        int[][] accounts = {
            {101, 10000},
            {102, 15000},
            {103, 20000}
        };

        while(true) {

            Socket s = ss.accept();
            System.out.println("Client Connected...");

            new Thread(() -> {

                try {

                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));

                    PrintWriter out = new PrintWriter(
                        s.getOutputStream(), true);

                    while(true) {

                        int accNo = Integer.parseInt(in.readLine());
                        int choice = Integer.parseInt(in.readLine());
                        int amount = Integer.parseInt(in.readLine());

                        if(choice == 4) {
                            break;
                        }

                        int i;

                        for(i = 0; i < accounts.length; i++) {

                            if(accounts[i][0] == accNo) {

                                if(choice == 1) {
                                    out.println("Balance Amount: " + accounts[i][1]);
                                }

                                else if(choice == 2) {
                                    accounts[i][1] = accounts[i][1] + amount;

                                    out.println("Updated (Deposit) Balance: " + accounts[i][1]);
                                }

                                else if(choice == 3) {

                                    if(amount <= accounts[i][1]) {
                                        accounts[i][1] = accounts[i][1] - amount;

                                        out.println("Updated (Withdraw) Balance: " + accounts[i][1]);
                                    }
                                    else {
                                        out.println("Insufficient Balance");
                                    }
                                }

                                else {
                                    out.println("Invalid Choice");
                                }

                                break;//if close cheyunnathinu munb
                            }//ith if nte
                        }//ith for nte

                        if(i == accounts.length) {
                            out.println("Invalid Account");
                        }
                    }//inner while nte

                    s.close();

                }
                catch(Exception e) {
                    System.out.println(e);
                }

            }).start();
        }
    }
}
