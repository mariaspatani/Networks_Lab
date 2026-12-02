import java.util.*;
import java.io.*;
import java.net.*;
public class RailwayCli{
  public static void main(String[] args)throws Exception{
    Socket s=new Socket("localhost",5000);
    System.out.println("Connected...");
    
    BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out=new PrintWriter(s.getOutputStream(),true);
    Scanner sc =new Scanner(System.in);
    
    System.out.println("Enter Source: ");
    String source=sc.nextLine();
    
    System.out.println("Enter Destination: ");
    String dest=sc.nextLine();
    
    System.out.println("Enter Date: (YYYY-MM-DD)");
    String date=sc.nextLine();
    
    out.println(source);
    out.println(dest);
    out.println(date);
    
    String result = "";
    String line;

    while ((line = in.readLine()) != null) {
    result = result + line + "\n";
   }

   System.out.println("\nAvailable Trains:");
   System.out.println(result);
    
}

}
