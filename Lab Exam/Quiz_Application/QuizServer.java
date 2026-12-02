import java.io.*;
import java.net.*;
import java.util.*;
public class QuizServer{
  static Vector<PrintWriter>v=new Vector<>();
  public static void main(String[] args)throws Exception{
    ServerSocket ss=new ServerSocket(5000);
    System.out.println("Server Started...");
    
    String[] q={
      "What is the Captital of India?",
      "5 * 5?",
      "Java is platform independent? (Yes/No)"
    };
    
    String[] ans={
      "Delhi","25","Yes" 
    };
    
    while(true){
      Socket s=ss.accept();
      System.out.println("Client Connected...");
      new Thread(()->{
        PrintWriter out=null;String name="";
        int score=0;
        
        try{
          BufferedReader in =new BufferedReader(new InputStreamReader(s.getInputStream()));
          out=new PrintWriter(s.getOutputStream(),true);
          name=in.readLine();v.add(out);
          System.out.println(name + "Joined the Chat");
          
          for (int i=0;i<q.length;i++){
            for(PrintWriter p:v)p.println("Questions"+(i+1)+":"+q[i]);/*out.println("Questions"+(i+1)+":"+q[i]);*/
            String answer=in.readLine();
            System.out.println(name + " answered: " + answer);
            if(answer.equalsIgnoreCase(ans[i])){
              score++;
              out.println("Correct");
            }else{
              out.println("Wrong");
            }
        
        }
        out.println("Your Final Score: "+score);
        System.out.println(name +":"+score);
      
      }catch(Exception e){
      }finally{
        if(out!=null)v.remove(out);
        try{
          s.close();
        }catch(Exception e){}
      }
    }).start();
    }
    }
    }
