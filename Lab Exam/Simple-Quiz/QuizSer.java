import java.io.*;
import java.net.*;
import java.util.*;
public class QuizSer{
  public static void main(String[] args)throws Exception{
    ServerSocket ss= new ServerSocket(5000);
    System.out.println("Server Started...");
    
     String[] q = {
        "1. What is capital of India? A.India B.West Bengal",
        "2. 5*5? A.25 B.10",
        "3. 4*3? A.12 B.7"
    };
    String[] ans={"A", "A", "A"};
    
    while(true){
      Socket s=ss.accept();
      System.out.println("Client Connected...");
      
      new Thread(()->{
        int score=0;
      try{
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out=new PrintWriter(s.getOutputStream(),true);
        
        for(int i=0;i<q.length;i++){
          out.println(q[i]);
          
          String answer=in.readLine();
          if(answer.equalsIgnoreCase(ans[i])){
            score++;
            out.println("Correct");
          
          }else{
            out.println("wrong");
          }
        }
        out.println("Final Score: "+score);
        System.out.println("Final Score: " + score);
        s.close();
      }catch(Exception e){
      
      }
    
    }).start();
  }
}
}
