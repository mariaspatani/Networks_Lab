import java.util.*;
import java.io.*;
import java.net.*;
public class ParagraphCli{
  public static void main(String[] args)throws Exception{
    DatagramSocket ds=new DatagramSocket();
    InetAddress ip =InetAddress.getByName("localhost");
    System.out.println("Connected...");
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter the Paragraph: ");
    String para=sc.nextLine();
    
    
    byte[] data= para.getBytes();
    DatagramPacket dp= new DatagramPacket(data,data.length,ip,5000);
    ds.send(dp);
    
    data=new byte[1024];
    dp=new DatagramPacket(data,data.length);
    ds.receive(dp);
    
    String result=new String(dp.getData(),0,dp.getLength());
    System.out.println(result);

    ds.close();
}

}
