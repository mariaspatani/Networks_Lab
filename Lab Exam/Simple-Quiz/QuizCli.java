import java.util.*;
import java.io.*;
import java.net.*;
public class QuizCli{
  public static void main(String[] args)throws Exception{
    Socket s=new Socket("localhost",5000);
    
     BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
      PrintWriter out=new PrintWriter(s.getOutputStream(),true);
      Scanner sc =new Scanner(System.in);
      
      for(int i=0;i<3;i++){
        System.out.println(in.readLine());
        
        System.out.println("Enter Answer: ");
        out.println(sc.nextLine());
        
        System.out.println(in.readLine());
      
      }
      System.out.println(in.readLine());
      }
   }
