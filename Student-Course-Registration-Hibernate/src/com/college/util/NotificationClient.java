package com.college.util;
import java.io.*;
import java.net.*;
public final class NotificationClient {
    private NotificationClient() {}
    public static void send(String message) throws IOException {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("localhost", 5000), 2000);
            socket.setSoTimeout(2000);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out.println(message);
            in.readLine();
        }
    }
}