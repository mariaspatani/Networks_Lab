import java.io.*;
import java.net.*;
import java.util.*;
public class ArithCli{
  public static void main(String[] args)throws Exception{
    Socket s= new Socket("localhost",5000);
    System.out.println("Client Connected...");
    
    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out=new PrintWriter(s.getOutputStream(),true);
    
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the first number: ");
    int a=sc.nextInt();
    
    System.out.println("Enter the second number: ");
    int b=sc.nextInt();
    
    System.out.println("Select the Operation: (+,-,*,/)");
    String op=sc.next();
    
    out.println(a);
    out.println(b);
    out.println(op);
    
    String result = in.readLine();
    System.out.println("Result: "+result);
    s.close();
    sc.close();
    }
  }
