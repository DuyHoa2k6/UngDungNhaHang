package View;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;

import javax.swing.JTextField;

import org.mindrot.jbcrypt.BCrypt;

import Controller.SuKienDangNhap;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Desktop.Action;

import javax.swing.JCheckBox;
import javax.swing.JPasswordField;
import java.awt.event.MouseEvent;

public class DangNhap extends JFrame {
	private JTextField email;
	private JPasswordField matkhau;
	private JButton xacnhan;
	private JLabel dongmat,quenmk;
	private JCheckBox Quanli;
	private JCheckBox Nhanvien;
	private Dao.KetNoiDangNhap ketnoidangnhap =new Dao.KetNoiDangNhap();
	public DangNhap() {
		getContentPane().setLayout(null);
		setSize(668,448);
		setLocationRelativeTo(null);
		JLabel lblNewLabel = new JLabel("Đăng Nhập");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(435, 32, 134, 35);
		getContentPane().add(lblNewLabel);
		
		email = new JTextField();
		email.setFont(new Font("Tahoma", Font.PLAIN, 13));
		email.setBounds(371, 106, 242, 35);
		getContentPane().add(email);
		email.setColumns(10);
		
		xacnhan = new JButton("Xác Nhận");
		xacnhan.setForeground(new Color(0, 0, 0));
		xacnhan.setFont(new Font("Tahoma", Font.BOLD, 15));
		xacnhan.setBounds(435, 343, 109, 35);
		getContentPane().add(xacnhan);
		
		JPanel panel = new JPanel();
		panel.setBounds(331, 106, 39, 35);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setBounds(0, 0, 39, 35);
		panel.add(lblNewLabel_1);
		lblNewLabel_1.setIcon(new ImageIcon("C:\\java\\hinhanh\\email.png"));
		
		JPanel panel_1 = new JPanel();
		panel_1.setBounds(331, 183, 39, 35);
		getContentPane().add(panel_1);
		panel_1.setLayout(null);
		
		JLabel lblNewLabel_1_1 = new JLabel("");
		lblNewLabel_1_1.setBounds(0, 0, 39, 35);
		panel_1.add(lblNewLabel_1_1);
		lblNewLabel_1_1.setIcon(new ImageIcon("C:\\java\\hinhanh\\padlock.png"));
		
		quenmk = new JLabel("Đăng kí");
		quenmk.setIcon(new ImageIcon("C:\\java\\hinhanh\\padlockpass1.png"));
		quenmk.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				
			}
		});
		quenmk.setForeground(Color.decode("#FFA68D"));
		quenmk.setFont(new Font("Tahoma", Font.PLAIN, 13));
		quenmk.setBounds(356, 297, 128, 28);
		getContentPane().add(quenmk);
		
	    Nhanvien = new JCheckBox("Nhân viên ");
		Nhanvien.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Nhanvien.setBounds(371, 254, 93, 21);
		getContentPane().add(Nhanvien);
		
	    Quanli = new JCheckBox("Quản lý");
		Quanli.setFont(new Font("Tahoma", Font.PLAIN, 13));
		Quanli.setBounds(544, 254, 69, 21);
		getContentPane().add(Quanli);
		
		matkhau = new JPasswordField();
		matkhau.setFont(new Font("Tahoma", Font.PLAIN, 12));
		matkhau.setBounds(371, 183, 242, 35);
		getContentPane().add(matkhau);
		
		dongmat = new JLabel("");
		dongmat.setIcon(new ImageIcon("C:\\java\\hinhanh\\eyebrow.png"));
		dongmat.setBounds(615, 183, 39, 35);
		getContentPane().add(dongmat);
		
		JLabel nenquan = new JLabel("");
		ImageIcon icon = new ImageIcon("C:\\java\\hinhanh\\background.jpg");
		Image hinh = icon.getImage().getScaledInstance(321, 411,Image.SCALE_SMOOTH);
		nenquan.setIcon(new ImageIcon(hinh));
		nenquan.setBounds(0, 0, 321, 411);
		getContentPane().add(nenquan);
	}
	
	public void SuKienXacNhan(ActionListener listen) {
		xacnhan.addActionListener(listen);
	}
	
	public void SuKienShowPass(MouseAdapter listen) {
		dongmat.addMouseListener(listen);
	}
	
	public void SukienktCheckbox(ActionListener listen,JCheckBox cb) {
		cb.addActionListener(listen);
	}
	
	public void SuKienQuenMatKhau(MouseAdapter listen) {
		quenmk.addMouseListener(listen);
	}
	
	public JTextField getEmail() {
		return email;
	}

	public JPasswordField getMatkhau() {
		return matkhau;
	}
	public JLabel getDongmat() {
		return dongmat;
	}
	public JCheckBox getQuanli() {
		return Quanli;
	}
	public JCheckBox getNhanvien() {
		return Nhanvien;
	}
	
	public JLabel getQuenmk() {
		return quenmk;
	}

	public boolean Kiemtradangnhapnv() {
		boolean kiemtra=false;
		char[] matkhau =getMatkhau().getPassword();
		String pass = new String(matkhau);		
		String email = getEmail().getText().trim();
		if (!(email.endsWith("@gmail.com") || email.endsWith("@vku.udn.vn"))) {
		    JOptionPane.showMessageDialog(null, "Kiểm tra lại Email!");    
		}else {
			
		kiemtra = ketnoidangnhap.KiemTraEmailVaMatKhau(email,pass,"nhanvien");
		}
		return kiemtra;
	}
	
	public boolean Kiemtradangnhapql() {
		boolean kiemtra=false;
		char[] matkhau =getMatkhau().getPassword();
		String pass = new String(matkhau);
		String email = getEmail().getText().trim();
		if (!(email.endsWith("@gmail.com") || email.endsWith("@vku.udn.vn"))) {
		    JOptionPane.showMessageDialog(null, "Kiểm tra lại Email!");    
		}else {
		kiemtra = ketnoidangnhap.KiemTraEmailVaMatKhau(email,pass,"quanli");
		}
		return kiemtra;
	}
}
