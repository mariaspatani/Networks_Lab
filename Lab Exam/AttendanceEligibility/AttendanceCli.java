import java.util.*;
import java.net.*;
import java.net.*;
public class AttendanceCli{
	public static void main(String[] args)throws Exception{
		DatagramSocket ds= new DatagramSocket();
		System.out.println("Connected...");
		InetAddress ip = InetAddress.getByName("localhost");
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the reg number:");
		String reg=sc.nextLine();
		byte[] data=reg.getBytes();
		
		DatagramPacket dp=new DatagramPacket(data,data.length,ip,5000);
		ds.send(dp);
		
		data=new byte[1024];
		dp=new DatagramPacket(data,data.length);
		ds.receive(dp);
		
		String result = new String(dp.getData(), 0, dp.getLength());
		System.out.println("Server Response: " + result);

    ds.close();
    }
  }
