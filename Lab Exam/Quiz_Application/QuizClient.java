import java.io.*;
import java.util.*;
import java.net.*;
import java.util.concurrent.*;

public class QuizClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        System.out.println("Connected...");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));

        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);

        BlockingQueue<String> v = new LinkedBlockingQueue<>();

        System.out.println("Enter the username...");
        String name = sc.nextLine();
        out.println(name);

        new Thread(() -> {
            String msg;
            try {
                while ((msg = in.readLine()) != null) {
                    v.put(msg);
                }
            } catch (Exception e) {
            }
        }).start();

        for (int i = 0; i < 3; i++) {
            System.out.println(v.take());

            System.out.print("Answer: ");
            out.println(sc.nextLine());

            System.out.println(v.take());
        }

        System.out.println(v.take());

        s.close();
    }
}
