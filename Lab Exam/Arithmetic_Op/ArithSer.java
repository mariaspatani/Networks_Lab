import java.io.*;
import java.net.*;
import java.util.*;
public class ArithSer{
  public static void main(String[] args)throws Exception{
    ServerSocket ss =new ServerSocket(5000);
    System.out.println("Server Started");
  
    Socket s =ss.accept();
    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out= new PrintWriter(s.getOutputStream(),true);
    int a =Integer.parseInt(in.readLine());
    int b =Integer.parseInt(in.readLine());
    char op=in.readLine().charAt(0);
    
    int result=0;
    switch(op){
      case '+':
        result=a+b;
        break;
      case '-':
        result=a-b;
        break;
      case '*':
        result=a*b;
        break;
      case '/':
        result=a/b;
        break;
      default:
        out.println("Invalid Operation");
        s.close();
        ss.close();
        return;
      }
      out.println(result);
    System.out.println("First Number: " + a);
    System.out.println("Second Number: " + b);
    System.out.println("Operator: " + op);
    System.out.println("Result: " + result);

    s.close();
    ss.close();
}

}
        
    
    
