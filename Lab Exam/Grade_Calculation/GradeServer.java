//TCP
import java.util.*;
import java.net.*;
import java.io.*;
public class GradeServer{
  public static void main(String[] args)throws Exception{
    ServerSocket ss= new ServerSocket(5000);
    System.out.println("Server Started...");
    Socket s =ss.accept();
    System.out.println("Client Connected...");
    
    BufferedReader in =new BufferedReader(new InputStreamReader(s.getInputStream()));
    PrintWriter out =new PrintWriter(s.getOutputStream(),true);
    
    String name=in.readLine();
    int mark=Integer.parseInt(in.readLine());
    String grade;
    if (mark >= 90)
        grade = "A+";
    else if (mark >= 80)
        grade = "A";
    else if (mark >= 70)
        grade = "B";
    else if (mark >= 60)
        grade = "C";
    else if (mark >= 50)
        grade = "D";
    else
        grade = "Failed";
      
    out.println(grade);
    System.out.println("Student Name: " + name);
    System.out.println("Mark: " + mark);
    System.out.println("Grade: " + grade);

    s.close();
    ss.close();
}

}
    
