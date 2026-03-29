package Controller;

import java.io.*;
import java.net.Socket;
import View.ChatGUI;

public class ClientNV implements Runnable {
    private Socket socket;
    private String tennv;
    private SeverChatRoom server;
    private PrintWriter out;
    private BufferedReader in;
    private ChatGUI gui;

    public ClientNV(Socket socket, SeverChatRoom server) {
        this.socket = socket;
        this.tennv ="Nguyễn Duy Hòa";
        this.server = server;
        try {
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } catch (IOException e) {
            System.err.println("Error initializing client streams: " + e.getMessage());
        }
    }

    public void setGUI(ChatGUI gui) {
        this.gui = gui;
    }

    public String getTenNV() {
        return tennv;
    }


    @Override
    public void run() {
        try {
            String tinNhan;
            while ((tinNhan = in.readLine()) != null) {
                if (gui != null) {
                    gui.hienThiTinNhan(tinNhan);
                }
            }
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        } finally {
            server.removeClient(this);
            try {
                socket.close();
            } catch (IOException e) {
                System.err.println("Error closing socket: " + e.getMessage());
            }
        }
    }

    public void guiTinNhan(String tinNhan) {
        if (!tinNhan.isEmpty()) {
            out.println(tinNhan); // Gửi trực tiếp đến server
            out.flush();
        }
    }
    
   
}