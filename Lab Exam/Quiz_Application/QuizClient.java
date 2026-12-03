import java.io.*;
import java.net.*;
import java.util.*;

public class Client {

    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.println("Client Connected...");

        System.out.println("Enter the Name:");
        String name = sc.nextLine();

        out.println(name);

        System.out.println(in.readLine());

        for(int i = 0; i < 3; i++) {

            System.out.println(in.readLine());

            System.out.println("Answer:");
            String answer = sc.nextLine();

            out.println(answer);

            System.out.println(in.readLine());
        }

        System.out.println(in.readLine());

        s.close();
    }
}
