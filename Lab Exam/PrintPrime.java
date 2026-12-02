//UDP
//Server

import java.io.*;
import java.net.*;

public class PrimeSer {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(5000);
        System.out.println("Server Started...");

        byte[] data = new byte[1024];

        DatagramPacket dp = new DatagramPacket(data, data.length);
        ds.receive(dp);

        int n = Integer.parseInt(
            new String(dp.getData(), 0, dp.getLength()));

        String result = "";

        for(int i = 2; i <= n; i++) {

            int count = 0;

            for(int j = 1; j <= i; j++) {
                if(i % j == 0) {
                    count++;
                }
            }

            if(count == 2) {
                result = result + i + " ";
            }
        }

        byte[] send = result.getBytes();

        DatagramPacket reply = new DatagramPacket(
            send, send.length,
            dp.getAddress(), dp.getPort());

        ds.send(reply);

        System.out.println("Prime Numbers: " + result);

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

        System.out.println("Enter the limit: ");
        int n = sc.nextInt();

        byte[] data = String.valueOf(n).getBytes();

        DatagramPacket dp = new DatagramPacket(
            data, data.length, ip, 5000);

        ds.send(dp);

        data = new byte[1024];

        dp = new DatagramPacket(data, data.length);
        ds.receive(dp);

        String result = new String(
            dp.getData(), 0, dp.getLength());

        System.out.println("Prime Numbers: " + result);

        ds.close();
    }
}

//TCP
//Server
import java.io.*;
import java.net.*;

public class PrimeSer {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Started...");

        Socket s = ss.accept();
        System.out.println("Client Connected...");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        int n = Integer.parseInt(in.readLine());

        String result = "";

        for(int i = 2; i <= n; i++) {

            int count = 0;

            for(int j = 1; j <= i; j++) {
                if(i % j == 0) {
                    count++;
                }
            }

            if(count == 2) {
                result = result + i + " ";
            }
        }

        out.println(result);

        System.out.println("Prime Numbers: " + result);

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
        System.out.println("Client Connected...");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the limit:");
        int n = sc.nextInt();

        out.println(n);

        String result = in.readLine();

        System.out.println("Prime Numbers: " + result);

        s.close();
    }
}

  
