import java.io.*;
import java.net.*;
import java.util.*;
public class EvenOddSer{
  public static void main(String[] args)throws Exception{
    ServerSocket ss= new ServerSocket(5000);
    System.out.println("Server Started...");
    
    Socket s=ss.accept();
    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out =new PrintWriter(s.getOutputStream(),true);
    
    int num=Integer.parseInt(in.readLine());
    
   
    if(num%2==0){
      out.println("Number is Even ");
    }
    else{
      out.println("Number is Odd ");
    }
    s.close();
    ss.close();
    }
  }
    
