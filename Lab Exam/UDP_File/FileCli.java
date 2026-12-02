import java.io.*;
import java.net.*;
import java.util.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
public class FileCli{
  public static void main(String[] args )throws Exception{
    DatagramSocket ds= new DatagramSocket();
    InetAddress ip=InetAddress.getByName("localhost");
    System.out.println("Client Connected...");
    
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the File Name: ");
    String name=sc.nextLine();
    byte[] data=name.getBytes();
    
    DatagramPacket dp=new DatagramPacket(data,data.length,ip,5000);
    ds.send(dp);
    
    data=new byte[1024];
    dp=new DatagramPacket(data,data.length);
    ds.receive(dp);
    
    String result = new String(dp.getData(), 0, dp.getLength());
    System.out.println("Server Response: \n");
    System.out.println(result);
    }
  }
