
package Controller;

import java.io.*;
import java.net.*;
import javax.swing.*;

import Model.TinNhan;
import View.GiaoDienNhanTinNV;

public class ClientNhanVien {
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private String tenNguoiDung;
    private String duongDanHinhAnh;
    private GiaoDienNhanTinNV giaoDien;

    public ClientNhanVien(String tenNguoiDung, String duongDanHinhAnh) {
        this.tenNguoiDung = tenNguoiDung;
        this.duongDanHinhAnh = duongDanHinhAnh;

        try {
            socket = new Socket("localhost", 1234);
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());

            
            giaoDien = new GiaoDienNhanTinNV(tenNguoiDung, duongDanHinhAnh);
            giaoDien.setVisible(true);
            
            new Thread(() -> {
                try {
                    Object obj;
                    while ((obj = in.readObject()) != null) {
                        if (obj instanceof TinNhan tn) {
                            giaoDien.hienThiTinNhan(tn);
                        }
                    }
                } catch (IOException | ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }).start();
            

            // Gửi tin nhắn
            giaoDien.setOnSendListener(noiDung -> {
                if (!noiDung.trim().isEmpty()) {
                    TinNhan tn = new TinNhan(tenNguoiDung, noiDung, duongDanHinhAnh);
                    try {
                        out.writeObject(tn);
                        out.flush();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                   
                }
            });

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Không kết nối được đến server!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
	