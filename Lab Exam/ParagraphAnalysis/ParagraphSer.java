import java.io.*;
import java.util.*;
import java.net.*;
public class ParagraphSer{
  public static void main(String[] args)throws Exception{
    DatagramSocket ds =new DatagramSocket(5000);
    System.out.println("Server Started...");
   while (true) { 
      byte[] buf=new byte[100];
      DatagramPacket dp=new DatagramPacket(buf,buf.length);
      ds.receive(dp);
      String para= new String(dp.getData(),0,dp.getLength());
      
      int words=para.trim().split("\\s+").length;
      int vowels=0;
      int character =0;
      int consonant=0;
      
      for (int i=0;i<para.length();i++){
        char ch=Character.toLowerCase(para.charAt(i));
        if(Character.isLetter(ch)){
          character++;
          
          if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
            vowels++;
          }else{
            consonant++;
          }
        }
      }
      String result="Words"+words +"\nCharacter Count"+character+"\nVowel Count"+vowels+"\nConsonant Count"+consonant;
      
      byte[] data=result.getBytes();
      DatagramPacket reply =new DatagramPacket(data,data.length,dp.getAddress(),dp.getPort());
      ds.send(reply);
      
      System.out.println("Paragraph Received");
        System.out.println(result);
    }
}

}
