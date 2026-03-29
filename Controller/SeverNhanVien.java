// SeverNhanVien.java
package Controller;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

import Model.TinNhan;

public class SeverNhanVien {
    private List<ClientHandler> clients = new CopyOnWriteArrayList<>();

    public void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(1234)) {
            System.out.println("Server chat đang chạy...");
            while (true) {
                Socket clientSocket = serverSocket.accept();
                ClientHandler handler = new ClientHandler(clientSocket, this);
                clients.add(handler);
                new Thread(handler).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void broadcast(TinNhan tn) {
        for (ClientHandler client : clients) {
            client.sendTinNhan(tn);
        }
    }

    public void removeClient(ClientHandler handler) {
        clients.remove(handler);
    }

    
    
    public static void main(String[] args) {
        new SeverNhanVien().startServer();
    }

    
    
    
    
    class ClientHandler implements Runnable {
        private Socket socket;
        private ObjectInputStream in;
        private ObjectOutputStream out;
        private SeverNhanVien server;

        public ClientHandler(Socket socket, SeverNhanVien server) {
            this.socket = socket;
            this.server = server;
            try {
                out = new ObjectOutputStream(socket.getOutputStream());
                in = new ObjectInputStream(socket.getInputStream());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public void sendTinNhan(TinNhan tn) {
            try {
                out.writeObject(tn);
                out.flush();
            } catch (IOException e) {
                e.printStackTrace();
                server.removeClient(this);
            }
        }

        public void run() {
            try {
                Object obj;
                while ((obj = in.readObject()) != null) {
                    if (obj instanceof TinNhan tn) {
                        server.broadcast(tn);
                    }
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Client ngắt kết nối.");
            } finally {
                server.removeClient(this);
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}    