//TCP
//Server
import java.io.*;
import java.net.*;

public class PrimeSer {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Started...");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        int num = Integer.parseInt(in.readLine());

        int count = 0;

        for(int i = 1; i <= num; i++) {
            if(num % i == 0) {
                count++;
            }
        }

        if(count == 2) {
            out.println("Prime Number");
        }
        else {
            out.println("Not a Prime Number");
        }

        s.close();
        ss.close();
    }
}

//Client
import java.io.*;
import java.net.*;
import java.util.*;

public class PrimeCli {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        out.println(num);

        String result = in.readLine();

        System.out.println(result);

        s.close();
    }
}

//UDP
//Server
import java.io.*;
import java.net.*;

public class PrimeSer {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(5000);
        System.out.println("Server Started...");

        byte[] receive = new byte[1024];

        DatagramPacket dp = new DatagramPacket(
            receive, receive.length);

        ds.receive(dp);

        int num = Integer.parseInt(
            new String(dp.getData(), 0, dp.getLength()));

        int count = 0;

        for(int i = 1; i <= num; i++) {
            if(num % i == 0) {
                count++;
            }
        }

        String result;

        if(count == 2) {
            result = "Prime Number";
        }
        else {
            result = "Not a Prime Number";
        }

        byte[] send = result.getBytes();

        DatagramPacket reply = new DatagramPacket(
            send, send.length,
            dp.getAddress(), dp.getPort());

        ds.send(reply);

        System.out.println(result);

        ds.close();
    }
}
//Client
import java.util.*;
import java.io.*;
import java.net.*;

public class PrimeCli {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number: ");
        int num = sc.nextInt();

        byte[] data = String.valueOf(num).getBytes();

        DatagramPacket dp = new DatagramPacket(
            data, data.length, ip, 5000);

        ds.send(dp);

        data = new byte[1024];

        dp = new DatagramPacket(data, data.length);

        ds.receive(dp);

        String result = new String(
            dp.getData(), 0, dp.getLength());

        System.out.println("Server Response: " + result);

        ds.close();
    }
}

