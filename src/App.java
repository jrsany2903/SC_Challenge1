import java.net.*;

import javax.net.ssl.HttpsURLConnection;

import java.io.*;

public class App {
    public static void main(String[] args) throws Exception {
        String c = getCookieFromFile();//this is for authentication, copy new cookie to cookie.txt
        String nameq = "tsh2n14";
        String u = "https://secure.ecs.soton.ac.uk/people/?role=&group=&nameq="+ nameq + "&picsize=thumbnail&Submit=%C2%A0go%C2%A0";
        URL sotonpeople = new URL(u);
        HttpsURLConnection conn = (HttpsURLConnection) sotonpeople.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Cookie", c);
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0.0.0 Safari/537.36");

        BufferedReader response = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputline;
        while ((inputline = response.readLine()) != null) {
            System.out.println(inputline);
        }
        response.close();
    }

    private static String getCookieFromFile() throws IOException{
        BufferedReader readcookie = new BufferedReader(new FileReader("src/cookie.txt"));
        StringBuilder sb = new StringBuilder();
        String line;
        while((line = readcookie.readLine()) != null){
            sb.append(line.trim());
        }
        readcookie.close();
        return sb.toString();
    }
}
