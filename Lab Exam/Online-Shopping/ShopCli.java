import java.util.*;
import java.io.*;
import java.net.*;
public class ShopCli{
  public static void main(String[] args)throws Exception{
    Socket s= new Socket("localhost",5000);
    System.out.println("Client Connected...");
    
    BufferedReader in =new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out= new PrintWriter(s.getOutputStream(),true);
    Scanner sc=new Scanner(System.in);
    
    for(int i=0;i<4;i++)
      System.out.println(in.readLine());
    while(true){
        System.out.println("Enter Product ID:(0 to finish)");
        int id=sc.nextInt();
        out.println(id);
        
        if(id==0)break;
        System.out.println("Enter Quantity: ");
        int qty=sc.nextInt();
        out.println(qty);
        }
        String line;
        while((line=in.readLine())!=null){
          System.out.println(line);
        }
      s.close();
    
  }
}
      
