import java.io.*;
import java.net.*;
import java.util.*;
public class EvenOddCli{
  public static void main(String[] args)throws Exception{
    Socket s =new Socket("localhost",5000);
    System.out.println("Client Connected...");
    
    BufferedReader in =new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out=new PrintWriter(s.getOutputStream(),true);
    Scanner sc =new Scanner(System.in);
    
    System.out.println("Enter the Number: ");
    int num=sc.nextInt();
    out.println(num);
    
        String result = in.readLine();
        System.out.println(result);

        s.close();
    }
  }
