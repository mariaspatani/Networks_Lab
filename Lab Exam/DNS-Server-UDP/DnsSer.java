import java.io.*;
import java.net.*;
import java.util.*;
public class DnsSer{
  public static void main(String[] args)throws Exception{
    DatagramSocket ds= new DatagramSocket(5000);
    System.out.println("Server Started...");
    
    String[] domain={"google.com","yahoo.com","github.com"};
    String[] ip={"142.250.183.14", "98.137.11.163", "205.251.242.103"};
    
    while(true){
      byte[] buf =new byte[100];
      DatagramPacket dp=new DatagramPacket(buf,buf.length);
      ds.receive(dp);
      
      String name=new String(dp.getData(),0,dp.getLength());
      String result="Domain Not Found";
      for(int i=0;i<domain.length;i++){
        if(name.trim().equalsIgnoreCase(domain[i])){
          result=ip[i];
          break;
        }
      }
    
      byte[] data=result.getBytes();
      DatagramPacket reply =new DatagramPacket(data,data.length,dp.getAddress(),dp.getPort());
      ds.send(reply);
      
      System.out.println(result);
      }
    }
  }
