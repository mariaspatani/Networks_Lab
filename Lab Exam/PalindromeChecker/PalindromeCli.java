import java.util.*;
import java.io.*;
import java.net.*;
public class PalindromeCli{
  public static void main(String[] args)throws Exception{
    DatagramSocket ds =new DatagramSocket();
    InetAddress ip = InetAddress.getByName("localhost");
    Scanner sc =new Scanner(System.in);
    System.out.println("Enter the String: ");
    String str=sc.nextLine();
    byte[] data=str.getBytes();
    
    DatagramPacket dp =new DatagramPacket(data,data.length,ip,5000);
    ds.send(dp);
    
    data=new byte[1024];
    dp=new DatagramPacket(data,data.length);
    ds.receive(dp);
    
    String result = new String(dp.getData(), 0, dp.getLength());

    System.out.println("Server Response: " + result);

    ds.close();
}

}
    
    
    
    
