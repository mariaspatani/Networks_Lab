import java.util.*;
import java.io.*;
import java.net.*;
public class AttendanceSer{
	public static void main(String[] args)throws Exception{
		DatagramSocket ds=new DatagramSocket(5000);
		System.out.println("Server Started...");
		
		String[][] students={
		        {"101", "85"},
        	    {"102", "70"},
        	    {"103", "90"},
        	    {"104", "75"},
            {"105", "60"}
		};
		while(true){
			byte[] buf=new byte[100];
			DatagramPacket dp=new DatagramPacket(buf,buf.length);
			ds.receive(dp);
			
			String reg= new String(dp.getData(),0,dp.getLength());
			
			String result="Invalid reg number";
			for(int i=0;i<students.length;i++){
			  if(reg.equals(students[i][0])){
			    int attendance=Integer.parseInt(students[i][1]);
			    if (attendance>=75){
			      result = "Eligible";
			    }else{
			    result = "Not Eligible";
			    }
			    break;
		
		   }
		}
		byte[] data=result.getBytes();
		DatagramPacket reply= new DatagramPacket(data,data.length,dp.getAddress(),dp.getPort());
		ds.send(reply);
		System.out.println(reg + ": " + result);
		}
	}
}
