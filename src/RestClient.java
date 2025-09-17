import java.io.*;
import java.net.*;
import java.util.Scanner;

public class RestClient {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter city name: ");
            String city = sc.nextLine();

            String urlStr = "https://wttr.in/" + URLEncoder.encode(city, "UTF-8") + "?format=%t+%C";

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String result = br.readLine();
            br.close();

            System.out.println("Weather in " + city + ": " + result);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
