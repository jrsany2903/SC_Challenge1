import java.net.*;
import java.util.Scanner;

import javax.net.ssl.HttpsURLConnection;

import java.io.*;

public class App {
    public static void main(String[] args) throws Exception {
        String c = getCookieFromFile();//this is for authentication, copy new cookie to cookie.txt
        //String nameq = "mv1g18";//"tsh2n14";// get his from input
        //System.out.println();
        Scanner userinput = new Scanner(System.in);
        System.out.print("\nInput Email ID >>>");
        String nameq = userinput.nextLine();

        String result = getName(nameq, c);

        if((result == "")){
            System.out.println("ID not found");
        }else{        
            System.out.println(result);
        }
    }

    private static String getName(String query, String cookie_s) throws IOException{
        String u = "https://secure.ecs.soton.ac.uk/people/?role=&group=&nameq="+ query + "&picsize=thumbnail&Submit=%C2%A0go%C2%A0";
        URL sotonpeople = new URL(u);
        HttpsURLConnection conn = (HttpsURLConnection) sotonpeople.openConnection();
        conn.setRequestMethod("GET");
        //System.out.println(c);
        conn.setRequestProperty("Cookie", cookie_s);//stale request? try new cookie issuance
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/140.0.0.0 Safari/537.36");

        BufferedReader response = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        String inputline;
        while ((inputline = response.readLine()) != null) {
            if(inputline.contains(query)){
                String[] f = inputline.split(">");
                for (int i = 0; i < f.length; i++){
                if(f[i].contains("</a")){
                    response.close();
                    return f[i].split("<")[0];
                }
            }
            }
        }
        response.close();
        return "";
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
