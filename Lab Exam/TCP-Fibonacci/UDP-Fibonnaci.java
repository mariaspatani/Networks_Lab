//Server

import java.io.*;
import java.net.*;

public class FibSer {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket(5000);
        System.out.println("Server Started...");

        byte[] receive = new byte[1024];
        byte[] send;

        DatagramPacket dp = new DatagramPacket(receive, receive.length);
        ds.receive(dp);

        int n = Integer.parseInt(
            new String(dp.getData(), 0, dp.getLength()));

        int a = 0, b = 1;
        String result = "";

        for(int i = 0; i < n; i++) {
            result = result + a + " ";

            int c = a + b;
            a = b;
            b = c;
        }

        send = result.getBytes();

        DatagramPacket reply = new DatagramPacket(
            send, send.length,
            dp.getAddress(), dp.getPort());

        ds.send(reply);

        System.out.println(result);

        ds.close();
    }
}
//Client

import java.io.*;
import java.net.*;
import java.util.*;

public class FibCli {
    public static void main(String[] args) throws Exception {

        DatagramSocket ds = new DatagramSocket();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the limit:");
        int n = sc.nextInt();

        byte[] send = String.valueOf(n).getBytes();

        InetAddress ip = InetAddress.getByName("localhost");

        DatagramPacket dp = new DatagramPacket(
            send, send.length, ip, 5000);

        ds.send(dp);

        byte[] receive = new byte[1024];

        DatagramPacket reply = new DatagramPacket(
            receive, receive.length);

        ds.receive(reply);

        String result = new String(
            reply.getData(), 0, reply.getLength());

        System.out.println("Fibonacci Series: " + result);

        ds.close();
    }
}
