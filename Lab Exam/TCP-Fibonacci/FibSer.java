import java.io.*;
import java.util.*;
import java.net.*;
public class FibSer{
  public static void main(String[] args)throws Exception{
    ServerSocket ss=new ServerSocket(5000);
    System.out.println("Server Connected...");
    
    while(true){
      Socket s=ss.accept();
      System.out.println("Client Connected...");
      
      BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
      PrintWriter out =new PrintWriter(s.getOutputStream(),true);
      
      int n=Integer.parseInt(in.readLine());
      String result="";
      int a = 0, b = 1;
      
      for(int i=0;i<n;i++){
        result=result+a+" ";
        int c=a+b;
        a=b;b=c;            
      }
      System.out.println(result);
      out.println(result);
      s.close();
      
    
    }
  }
}
