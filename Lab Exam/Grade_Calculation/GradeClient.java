import java.io.*;
import java.net.*;
import java.util.*;
public class GradeClient{
	public static void main(String[] args)throws Exception{
	  Socket s= new Socket("localhost",5000);
	  BufferedReader in =new BufferedReader(new InputStreamReader(s.getInputStream()));
	  PrintWriter out =new PrintWriter(s.getOutputStream(),true);
	  Scanner sc =new Scanner(System.in);
	  System.out.println("Enter the student name : ");
	  String name=sc.nextLine();
	  System.out.println("Enter the mark: ");
	  int mark = sc.nextInt();
	  
	  out.println(name);
	  out.println(mark);
	  
	  String grade=in.readLine();
	  System.out.println("\nStudent Name: " + name);
    System.out.println("Mark: " + mark);
    System.out.println("Grade: " + grade);

    s.close();
}

}
	  
	  
	
