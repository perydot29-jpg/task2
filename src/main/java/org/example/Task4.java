package org.example;

import java.io.*;
import java.net.*;

public class Task4 {
    public static void main(String[] args) throws IOException {
        String url = "https://httpbin.org/ip";

        URL obj = new URL(url);
        HttpURLConnection connection = (HttpURLConnection) obj.openConnection();

        connection.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        String inputLine;
        StringBuffer response = new StringBuffer();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        System.out.println(response.toString().replaceAll("[^\\d.]",""));

    }
}
