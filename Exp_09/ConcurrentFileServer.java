import java.io.*;
import java.util.*;
import java.net.*;
public class Server{
  public static void main(String[] args )throws Exception{
    ServerSocket ss= new ServerSocket(5000);
    long pid=ProcessHandle.current().pid();
    
    System.out.println("Server Started..."+pid);
    while (true){
      Socket s=ss.accept();
      System.out.println("Client PID "+s.getInetAddress());
      System.out.println("Client Port "+s.getPort());
      
      new Thread(()->{
        try{
          BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
          PrintWriter out =new PrintWriter(s.getOutputStream(),true);
          String name=in.readLine();System.out.println(name);
          System.out.println("Requested File "+ name);
          
          File f = new File(name);
        
          if (f.exists() && f.isFile()){
            out.println("File found");
            BufferedReader fr=new BufferedReader(new FileReader(f));
            String line;
            while((line=fr.readLine())!=null &&!line.equals("EOF")){
              System.out.println(line); 
              out.println(line);
                     
            }
            fr.close();
          }else{
            out.println("File not found ");      
          }
          out.println("EOF");
          s.close();
        }catch(Exception e){
          System.out.println(e.getMessage());
        }
      }).start();
    }
  }
}
