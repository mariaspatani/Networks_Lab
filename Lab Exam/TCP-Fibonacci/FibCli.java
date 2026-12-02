import java.io.*;
import java.util.*;
import java.net.*;
public class FibCli{
  public static void main(String[] args)throws Exception{
    Socket s=new Socket("localhost",5000);
    System.out.println("client Connected...");
    
    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out =new PrintWriter(s.getOutputStream(),true);
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter the limit: ");
    int n=sc.nextInt();
    out.println(n);
    String result=in.readLine();
     System.out.println("Fibonacci Series: " + result);

      s.close();
    }
}
