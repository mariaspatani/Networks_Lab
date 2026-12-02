import java.util.*;
import java.io.*;
import java.net.*;
public class PalindromeSer{
  public static void main(String[] args)throws Exception{
    DatagramSocket ds =new DatagramSocket(5000);
    System.out.println("Server Started...");
    
    while(true){
      byte[] buf=new byte[1024];
      DatagramPacket dp=new DatagramPacket(buf,buf.length);
      ds.receive(dp);
      
      String str=new String(dp.getData(),0,dp.getLength());
      str=str.toUpperCase();
      
      String clean=str.replaceAll("[^A-Z0-9]","");
      String rev="";
      for(int i=clean.length()-1;i>=0;i--){
        rev=rev+clean.charAt(i);
      }
      String result;
      if(clean.equals(rev)){
        result="Palindrome";
      }else{
        result="Not Palindrome";
      }
      
      byte[] data=result.getBytes();
      DatagramPacket reply=new DatagramPacket(data,data.length,dp.getAddress(),dp.getPort());
      ds.send(reply);
      
        System.out.println("Original Sentence: " + str);
        System.out.println("Cleaned Sentence: " + clean);
        System.out.println("Reversed Sentence: " + rev);
        System.out.println("Result: " + result);
    }
 }

}
