import java.io.*;
import java.util.*;
import java.net.*;
public class TcpSer{
  public static void main(String[] args)throws Exception{
    ServerSocket ss= new ServerSocket(5000);
    System.out.println("Server Connected...");
    
    while(true){
      Socket s=ss.accept();
      System.out.println("Client Connected...");
      
      new Thread(()->{
        try{
          BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
          PrintWriter out=new PrintWriter(s.getOutputStream(),true);
          String name=in.readLine();
          System.out.println("Requested File: "+name);
          File f =new File(name);
          
          if(f.exists()&&f.isFile()){
            out.println(name+ " File Found");
            BufferedReader fr=new BufferedReader(new FileReader(f));
            String line;
            out.println("Original File Content: ");
            while((line=fr.readLine())!=null){
              out.println(line);         
            }
            fr.close();
            fr=new BufferedReader(new FileReader(f));
            out.println("\nExpanded File Content: ");
            while((line=fr.readLine())!=null){
              line=line.replace("lol","laughing out loud").replace("btw","by the way").replace("atm","at the moment");
              out.println(line);         
            }
            fr.close(); 
          
          }else{
            out.println("File not Found");    
          }
          s.close();
        
        }catch(Exception e){}
      
      }).start();
    }
  }
}
