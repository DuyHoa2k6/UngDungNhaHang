package View;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JTextField;

import Controller.SuKienDangKiTK;

import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JPasswordField;
import javax.swing.ImageIcon;

public class DangKiTaiKhoan extends JFrame{
	private JTextField id;
	private JTextField ten;
	private JTextField sodienthoai;
	private JTextField email;
	private JTextField diachi;
	public JButton nut;
	private JPasswordField matkhau;
	public JLabel mat;
	private JLabel quaylai;
	public DangKiTaiKhoan() {
		getContentPane().setBackground(new Color(192, 192, 192));
		setSize(450,680);
		getContentPane().setLayout(null);
		setLocationRelativeTo(null);
		
		JLabel lblNewLabel = new JLabel("Đăng kí tài khoản");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblNewLabel.setBounds(125, 40, 195, 45);
		getContentPane().add(lblNewLabel);
		
		id = new JTextField();
		id.setBounds(83, 126, 291, 36);
		getContentPane().add(id);
		id.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("IDNV:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1.setBounds(83, 103, 64, 13);
		getContentPane().add(lblNewLabel_1);
		
		ten = new JTextField();
		ten.setColumns(10);
		ten.setBounds(83, 206, 291, 36);
		getContentPane().add(ten);
		
		JLabel lblNewLabel_1_1 = new JLabel("Tên:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1_1.setBounds(83, 183, 64, 13);
		getContentPane().add(lblNewLabel_1_1);
		
		sodienthoai = new JTextField();
		sodienthoai.setColumns(10);
		sodienthoai.setBounds(83, 286, 291, 36);
		getContentPane().add(sodienthoai);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Số điện thoại:");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1_1_1.setBounds(83, 262, 106, 19);
		getContentPane().add(lblNewLabel_1_1_1);
		
		email = new JTextField();
		email.setColumns(10);
		email.setBounds(83, 368, 291, 36);
		getContentPane().add(email);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Email:");
		lblNewLabel_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1_1_2.setBounds(83, 342, 64, 13);
		getContentPane().add(lblNewLabel_1_1_2);
		
		diachi = new JTextField();
		diachi.setColumns(10);
		diachi.setBounds(83, 446, 291, 36);
		getContentPane().add(diachi);
		
		JLabel lblNewLabel_1_1_2_1 = new JLabel("Địa chỉ:");
		lblNewLabel_1_1_2_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1_1_2_1.setBounds(83, 424, 64, 13);
		getContentPane().add(lblNewLabel_1_1_2_1);
		
		JLabel lblNewLabel_1_1_2_1_1 = new JLabel("Mật khẩu:");
		lblNewLabel_1_1_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblNewLabel_1_1_2_1_1.setBounds(83, 492, 79, 24);
		getContentPane().add(lblNewLabel_1_1_2_1_1);
		
		nut = new JButton("Xác nhận\r\n");
		nut.setBackground(new Color(255, 255, 255));
		nut.setFont(new Font("Tahoma", Font.PLAIN, 15));
		nut.setBounds(164, 586, 114, 36);
		getContentPane().add(nut);
		
		matkhau = new JPasswordField();
		matkhau.setBounds(83, 526, 291, 36);
		getContentPane().add(matkhau);
		
		mat = new JLabel("");
		mat.setIcon(new ImageIcon("C:\\java\\hinhanh\\eyebrow.png"));
		mat.setBounds(384, 526, 42, 36);
		getContentPane().add(mat);
		
		quaylai = new JLabel("");
		ImageIcon icon = new ImageIcon("C:\\java\\hinhanh\\left-arrow.png");
		Image hinh = icon.getImage().getScaledInstance(30,30,Image.SCALE_SMOOTH);
		quaylai.setIcon(new ImageIcon(hinh));
		quaylai.setBounds(0, 0, 55, 36);
		getContentPane().add(quaylai);
	}
	public JTextField getId() {
		return id;
	}
	public JTextField getTen() {
		return ten;
	}
	public JTextField getSodienthoai() {
		return sodienthoai;
	}
	public JTextField getEmail() {
		return email;
	}
	public JTextField getDiachi() {
		return diachi;
	}
	public JPasswordField getMatkhau() {
		return matkhau;
	}
	
	public JLabel getQuaylai() {
		return quaylai;
	}
	public static void main(String[] args) {
		DangKiTaiKhoan dk = new DangKiTaiKhoan();
		new SuKienDangKiTK(dk);
		dk.setVisible(true);
	}
}
