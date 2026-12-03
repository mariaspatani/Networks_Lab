import java.util.*;
import java.net.*;
import java.io.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
public class FileSer{
  public static void main(String[] args)throws Exception{
    DatagramSocket ds=new DatagramSocket(5000);
    System.out.println("Server Started...");
    
    while(true){
      byte[] buf=new byte[100];
      DatagramPacket dp=new DatagramPacket(buf,buf.length);
      ds.receive(dp);
      
      String name=new String(dp.getData(),0,dp.getLength());
      File f=new File(name);
      String result;
      
      if(f.exists() && f.isFile()){
        BufferedReader fr=new BufferedReader(new FileReader(f));
        String content="";
        String line;
        while((line=fr.readLine())!=null){
          content=content+line+"\n";
        }
        fr.close();
        
        BasicFileAttributes attr= Files.readAttributes(f.toPath(),BasicFileAttributes.class);
        long size = attr.size();
        result="File Found:\n"+"File Path: "+f.getAbsolutePath()+"\nCreation Time"+attr.creationTime()+"\nModified Time"+attr.lastModifiedTime()+ "\nFile Size: " + size + " bytes";
        }
        else{
          result="File not Found";
        }
        byte[] data=result.getBytes();
        DatagramPacket reply=new DatagramPacket(data,data.length,dp.getAddress(),dp.getPort());
        ds.send(reply);
        
        System.out.println(result);
      }
    }
  }
