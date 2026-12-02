import java.io.*;
import java.net.*;
import java.util.*;
public class RailwaySer{
  public static void main(String[] args)throws Exception{
    ServerSocket ss= new ServerSocket(5000);
    System.out.println("Server Started...");
    
    String[][] trains={
      {"101","Kochi","Trivandrum","2026-12-05","10:00 AM"},
      {"102", "Kochi", "Calicut", "2026-12-05", "11:30 AM"},
      {"103", "Trivandrum", "Kochi", "2026-12-05", "02:00 PM"},
      {"104", "Kochi", "Trivandrum", "2026-12-06", "09:00 AM"},
      {"105", "Calicut", "Kochi", "2026-12-05", "04:00 PM"}
    };
    
    while(true){
      Socket s=ss.accept();
      System.out.println("Client Connected...");
      
      new Thread(()->{
        try{
          BufferedReader in =new BufferedReader(new InputStreamReader(s.getInputStream()));
          PrintWriter out=new PrintWriter(s.getOutputStream(),true);
          
          String source=in.readLine();
          String dest=in.readLine();
          String date=in.readLine();
          
          String result="";
          int count =0;
          for(int i=0;i<trains.length;i++){
            if (source.trim().equalsIgnoreCase(trains[i][1]) &&dest.trim().equalsIgnoreCase(trains[i][2]) && date.trim().equals(trains[i][3])){
              result =result + "Train Number: "+trains[i][0]+"\nSource: "+trains[i][1]+"\nDestination: "+trains[i][2]+"\nDate: "+trains[i][3]+"\nTime: "+trains[i][4]+"\n\n";
              count++;
            }
          }
          if(count==0){
            result="No Trains Available";
          }
          out.println(result);
          System.out.println("Source: " + source);
          System.out.println("Destination: " + dest);
          System.out.println("Date: " + date);
          System.out.println(result); 
          
          s.close();
          }catch(Exception e){}
          }).start();
          }
        }
      }
            
          
