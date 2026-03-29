package View;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Controller.SuKienCapNhatNV;
import Controller.SuKienDatBan.RoundedPanel;
import Controller.SuKienThemNV.BoGocTextField;

public class GiaoDienCapNhatNV extends JFrame{
	private  RoundedPanel hinhanh;
	private BoGocTextField id,email,diachi,ten,sdt,matkhau,link;
	private JButton xacnhan,browse;
	private JLabel showHinhAnh;
	public GiaoDienCapNhatNV() {

		setSize(711,600);
		setLocationRelativeTo(null);
		getContentPane().setLayout(null);
				
		hinhanh = new  RoundedPanel("#eae2b7");
		hinhanh.setBorderColor(Color.BLACK);
		hinhanh.setBorderThickness(3);
		hinhanh.setBounds(499, 99, 147, 166);
		getContentPane().add(hinhanh);
		hinhanh.setLayout(null);
		
	    showHinhAnh = new JLabel("");
		showHinhAnh.setBounds(10, 10, 127, 146);
		hinhanh.add(showHinhAnh);
		
		xacnhan = new JButton("Xác nhận ");
		xacnhan.setFont(new Font("Tahoma", Font.BOLD, 14));
		xacnhan.setBounds(515, 418, 111, 34);
		getContentPane().add(xacnhan);
		
		browse = new JButton("Browse");
		browse.setFont(new Font("Tahoma", Font.BOLD, 12));
		browse.setBounds(603, 280, 84, 23);
		getContentPane().add(browse);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(192, 192, 192));
		panel.setBounds(0, 0, 697, 66);
		getContentPane().add(panel);
		
		JLabel lblNewLabel = new JLabel("Cập nhật thông tin nhân viên");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel.add(lblNewLabel);
		
		id = new BoGocTextField(20);
		id.setBounds(180, 97, 208, 34);
		getContentPane().add(id);
		id.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("ID");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1.setIcon(new ImageIcon("C:\\java\\hinhanh\\student-id.png"));
		lblNewLabel_1.setBounds(10, 97, 84, 34);
		getContentPane().add(lblNewLabel_1);
		
		email = new BoGocTextField(20);
		email.setColumns(10);
		email.setBounds(180, 163, 208, 34);
		getContentPane().add(email);
		
		diachi = new BoGocTextField(20);
		diachi.setColumns(10);
		diachi.setBounds(180, 229, 208, 34);
		getContentPane().add(diachi);
		
		ten = new BoGocTextField(20);
		ten.setColumns(10);
		ten.setBounds(180, 298, 208, 34);
		getContentPane().add(ten);
		
		sdt = new BoGocTextField(20);
		sdt.setColumns(10);
		sdt.setBounds(180, 368, 208, 34);
		getContentPane().add(sdt);
		
		JLabel lblNewLabel_1_1 = new JLabel("Email");
		lblNewLabel_1_1.setIcon(new ImageIcon("C:\\java\\hinhanh\\email.png"));
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1_1.setBounds(10, 163, 84, 34);
		getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Địa chỉ");
		lblNewLabel_1_2.setIcon(new ImageIcon("C:\\java\\hinhanh\\map.png"));
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1_2.setBounds(10, 229, 84, 34);
		getContentPane().add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Tên ");
		lblNewLabel_1_3.setIcon(new ImageIcon("C:\\java\\hinhanh\\user.png"));
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1_3.setBounds(10, 298, 84, 34);
		getContentPane().add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Số điện thoại");
		lblNewLabel_1_4.setIcon(new ImageIcon("C:\\java\\hinhanh\\phone-call.png"));
		lblNewLabel_1_4.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1_4.setBounds(10, 368, 120, 34);
		getContentPane().add(lblNewLabel_1_4);
		
		matkhau = new BoGocTextField(20);
		matkhau.setColumns(10);
		matkhau.setBounds(180, 437, 208, 34);
		getContentPane().add(matkhau);
		
		JLabel lblNewLabel_1_4_1 = new JLabel("Mật khẩu");
		lblNewLabel_1_4_1.setIcon(new ImageIcon("C:\\java\\hinhanh\\padlock.png"));
		lblNewLabel_1_4_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
		lblNewLabel_1_4_1.setBounds(10, 435, 120, 34);
		getContentPane().add(lblNewLabel_1_4_1);
		
		link = new BoGocTextField(20);
		link.setBounds(438, 276, 155, 34);
		getContentPane().add(link);
		link.setColumns(10);

	}
	public RoundedPanel getHinhanh() {
		return hinhanh;
	}

	public BoGocTextField getId() {
		return id;
	}

	public BoGocTextField getEmail() {
		return email;
	}

	public BoGocTextField getDiachi() {
		return diachi;
	}

	public BoGocTextField getTen() {
		return ten;
	}

	public BoGocTextField getSdt() {
		return sdt;
	}

	public BoGocTextField getMatkhau() {
		return matkhau;
	}

	public BoGocTextField getLink() {
		return link;
	}

	public JButton getXacnhan() {
		return xacnhan;
	}

	public JButton getBrowse() {
		return browse;
	}

	public JLabel getShowHinhAnh() {
		return showHinhAnh;
	}

//	public static void main(String[] args) {
//        GiaoDienCapNhatNV capnhat = new GiaoDienCapNhatNV();
//		new SuKienCapNhatNV(capnhat);
//		capnhat.setVisible(true);
//	}
}
