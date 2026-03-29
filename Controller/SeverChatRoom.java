package Controller;

import java.io.*;
import java.net.*;
import java.util.*;

public class SeverChatRoom {
    private static final int PORT = 27;
    private List<ClientNV> nhanvien = new ArrayList<>();

    public void startSever() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
           
            while (true) {
                Socket clientSocket = serverSocket.accept();
                
                ClientNV client = new ClientNV(clientSocket, this);
                new Thread(client).start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    

    public void removeClient(ClientNV client) {
        synchronized (nhanvien) {
            nhanvien.remove(client);
        }
    }

    public static void main(String[] args) {
        SeverChatRoom server = new SeverChatRoom();
        server.startSever();
    }
}