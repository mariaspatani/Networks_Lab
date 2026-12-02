//Server
import java.io.*;
import java.net.*;

public class GradeServer {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server Started...");

        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        for (int i = 1; i <= 3; i++) {
            String name = in.readLine();
            int mark = Integer.parseInt(in.readLine());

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

            out.println(name + " - " + grade);

            System.out.println(name + " - " + grade);
        }

        s.close();
        ss.close();
    }
}

//Client

import java.io.*;
import java.net.*;
import java.util.*;

public class GradeClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        Scanner sc = new Scanner(System.in);

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        for (int i = 1; i <= 3; i++) {
            System.out.println("Enter Student Name:");
            String name = sc.nextLine();

            System.out.println("Enter Mark:");
            int mark = sc.nextInt();
            sc.nextLine();

            out.println(name);
            out.println(mark);

            String result = in.readLine();
            System.out.println("Result: " + result);
        }

        s.close();
    }
}
