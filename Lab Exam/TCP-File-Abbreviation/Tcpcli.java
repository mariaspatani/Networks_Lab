import java.io.*;
import java.util.*;
import java.net.*;
public class TcpCli{
  public static void main(String[] args)throws Exception{
    Socket s =new Socket ("localhost",5000);
    System.out.println("Client Connected...");
    
    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out=new PrintWriter(s.getOutputStream(),true);
    Scanner sc =new Scanner(System.in);
    
    System.out.println("Enter the file name: ");
    String name=sc.nextLine();
    out.println(name);
    
    String line;
    while((line=in.readLine())!=null){
      System.out.println(line);
    }
    s.close();
  }
}
