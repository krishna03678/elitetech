import java.io.*;
import java.util.*;

public class FileUtility {
    public static void main(String[] args) {
        try {
            File file = new File("sample.txt");

            if (!file.exists()) {
                file.createNewFile();
                System.out.println("Created new file: " + file.getName());
            }

            FileWriter fw = new FileWriter(file);
            fw.write("Hello Java Intern\nWelcome to File Handling\n");
            fw.close();

            System.out.println("\n--- Initial File Content ---");
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) System.out.println(sc.nextLine());
            sc.close();

            FileWriter fw2 = new FileWriter(file, true);
            fw2.write("This line is appended at: " + new Date() + "\n");
            fw2.close();

            System.out.println("\n--- Updated File Content ---");
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
            br.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
