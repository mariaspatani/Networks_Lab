import java.io.*;
import java.net.*;
import java.util.*;
public class ShopSer{
  public static void main(String[] args)throws Exception{
    ServerSocket ss= new ServerSocket(5000);
    System.out.println("Server Started...");
    
    
      Socket s=ss.accept();
      System.out.println("Client Connected...");
      
      BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
      PrintWriter out=new PrintWriter(s.getOutputStream(),true);
      String[] name={"Laptop","Mouse","Keyboard"};
      int[] price={50000,500,1000};
      out.println("1 Laptop Rs 50000");
      out.println("2 Mouse Rs 500");
      out.println("3 Keyboard Rs 1000");
      out.println("4 0 to Finish");
      
      int total=0;
      String bill="";
      
      while(true){
        int id=Integer.parseInt(in.readLine());
        if(id==0)break;
        int qty=Integer.parseInt(in.readLine());
        if(id>=1 &&id<=3){
          double amount =price[id-1] * qty;
          total+=amount;
          bill+=name[id-1]+"x"+qty+" = Rs"+amount+"\n";
        }else{
          bill="\n Invalid Product ID";
        }     
      }
      double discount=(total>=5000)?total*0.10:0;
      
      out.println(bill);
        out.println("Total: " + total);
        out.println("Discount: " + discount);
        out.println("Final Bill: " + (total-discount));

        s.close();
        ss.close();
      }
  }
      
      
      
