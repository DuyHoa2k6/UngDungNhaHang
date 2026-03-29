package View;

import javax.swing.*;
import javax.swing.border.Border;

import Controller.SuKienThemNV.BoGocTextField;
import Model.TinNhan;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class GiaoDienNhanTinNV extends JFrame {
    private BoGocTextField noidung;
    private JLabel xacnhan;
    private JTextArea areaHienThiTinNhan;

    private String tenNguoiGui;
    private String duongDanAnh;
    
    private static final String LICH_SU_FILE = "lichsunhantin.txt";

    public interface OnSendListener {
        void onSend(String noiDung);
    }

    private OnSendListener sendListener;

    public GiaoDienNhanTinNV(String tenNguoiGui, String duongDanAnh) {
        this.tenNguoiGui = tenNguoiGui;
        this.duongDanAnh = duongDanAnh;

        setTitle("Chat nội bộ nhân viên");
        setSize(429, 576);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        initUI();
        docLichSuTinNhan(); 
        addEvents();
        SuKienGuiTN();
    }

    private void initUI() {
        Border vien = BorderFactory.createLineBorder(Color.black, 1);

        JPanel panelTop = new JPanel(null);
        panelTop.setBorder(vien);
        panelTop.setBackground(Color.decode("#b08968"));
        panelTop.setBounds(0, 0, 415, 56);
        getContentPane().add(panelTop);

        JLabel hinhanh = new JLabel();
        ImageIcon icon = new ImageIcon("C:\\java\\hinhanh\\nhomnguoi.png");
        Image hinh = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        hinhanh.setIcon(new ImageIcon(hinh));
        hinhanh.setBounds(20, 0, 54, 56);
        panelTop.add(hinhanh);

        JLabel tieuDe = new JLabel("Nhóm nội bộ nhân viên");
        tieuDe.setForeground(Color.WHITE);
        tieuDe.setFont(new Font("Tahoma", Font.BOLD, 15));
        tieuDe.setBounds(84, 0, 250, 56);
        panelTop.add(tieuDe);

        areaHienThiTinNhan = new JTextArea();
        areaHienThiTinNhan.setEditable(false);
        areaHienThiTinNhan.setLineWrap(true);
        areaHienThiTinNhan.setWrapStyleWord(true);
        areaHienThiTinNhan.setFont(new Font("Arial", Font.PLAIN, 14));

        JScrollPane thanhCuon = new JScrollPane(areaHienThiTinNhan);
        thanhCuon.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        thanhCuon.setBounds(0, 55, 415, 419);
        getContentPane().add(thanhCuon);

        JPanel panelBottom = new JPanel(null);
        panelBottom.setBorder(vien);
        panelBottom.setBackground(Color.decode("#b08968"));
        panelBottom.setBounds(0, 473, 415, 56);
        getContentPane().add(panelBottom);

        noidung = new BoGocTextField(25);
        noidung.setBounds(36, 10, 320, 36);
        panelBottom.add(noidung);

        ImageIcon iconSend = new ImageIcon("C:\\java\\hinhanh\\arrow.png");
        Image scaledIcon = iconSend.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH);
        xacnhan = new JLabel(new ImageIcon(scaledIcon));
        xacnhan.setBounds(355, 0, 50, 56);
        panelBottom.add(xacnhan);
    }

    private void addEvents() {
        xacnhan.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (sendListener != null) {
                    String noiDung = noidung.getText().trim();
                    if (!noiDung.isEmpty()) {
                        sendListener.onSend(noiDung);
                        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss dd/MM/yyyy");
                	    String thoiGian = sdf.format(new Date());
                	    String dong = thoiGian+": " + tenNguoiGui + ": " + noiDung + "\n";
                	    ghiLichSuVaoFile(dong); 
                        clearNoiDung();
                    }
                }
            }
        });
    }

    public void SuKienGuiTN() {
        noidung.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				 if (sendListener != null) {
	                    String noiDung = noidung.getText().trim();
	                    if (!noiDung.isEmpty()) {
	                        sendListener.onSend(noiDung);
	                        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss dd/MM/yyyy");
	                	    String thoiGian = sdf.format(new Date());
	                	    String dong = thoiGian+": " + tenNguoiGui + ": " + noiDung + "\n";
	                	    ghiLichSuVaoFile(dong); 
	                        clearNoiDung();
	                    }
	                }
			}
		});	
    }
    
    public void setOnSendListener(OnSendListener listener) {
        this.sendListener = listener;
    }

    public void clearNoiDung() {
        noidung.setText("");
    }

    public void hienThiTinNhan(TinNhan tn) {
    	 SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss dd/MM/yyyy");
    	    String thoiGian = sdf.format(new Date());
    	    String dong = thoiGian+": " + tn.getTenNguoiGui() + ": " + tn.getNoiDung() + "\n";

    	    // Hiển thị và lưu lịch sử
    	    areaHienThiTinNhan.append(dong);
    	    areaHienThiTinNhan.setCaretPosition(areaHienThiTinNhan.getDocument().getLength());
    }

    private void ghiLichSuVaoFile(String dong) {
        try (FileWriter fw = new FileWriter(LICH_SU_FILE, true)) {
            fw.write(dong);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void docLichSuTinNhan() {
        File file = new File(LICH_SU_FILE);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String dong;
            while ((dong = br.readLine()) != null) {
                areaHienThiTinNhan.append(dong + "\n");
            }
            areaHienThiTinNhan.setCaretPosition(areaHienThiTinNhan.getDocument().getLength());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}   