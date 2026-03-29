package View;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;

import Controller.SuKienTinhLuong;

import java.awt.Label;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.ImageIcon;

public class GiaoDienQLTinhLuong extends JFrame{
public JTable bang1,bang2;
public DefaultTableModel model,model1;
public JComboBox<String> comboBox;
public JLabel tongtienluong;
	public GiaoDienQLTinhLuong() {
		setSize(822,600);
		setLocationRelativeTo(null);
		getContentPane().setLayout(null);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.decode("#778da9"));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.decode("#b08968"));
		panel.setBounds(0, 0, 808, 71);
		getContentPane().add(panel);
		
		JLabel lblNewLabel = new JLabel("Quản lý tính lương cho nhân viên");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel.add(lblNewLabel);
		
		JPanel khung1 = new JPanel();
		khung1.setBackground(Color.decode("#b08968"));
		Border bo = BorderFactory.createLineBorder(Color.BLACK,1);
		khung1.setBorder(bo);
		khung1.setBounds(10, 81, 406, 472);
		getContentPane().add(khung1);
		khung1.setLayout(null);
		
		JScrollPane thanhcuon = new JScrollPane();
		thanhcuon.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		thanhcuon.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		thanhcuon.setBounds(10, 10, 386, 257);
		khung1.add(thanhcuon);
		
		String[] tencot = {"IDNV","Ngày vào ca","Ngày kết thúc ca","Số giờ làm"};
		Object[][] data = {};
		model = new DefaultTableModel(data,tencot);
		bang1 = new JTable(model);
		bang1.setBorder(null);
		bang1.setIntercellSpacing(new Dimension(0, 0));
		bang1.setRowHeight(20);
		bang1.getTableHeader().setFont(new Font("Tahamo",Font.BOLD,13));
		bang1.getTableHeader().setBackground(Color.decode("#778da9"));
		thanhcuon.setViewportView(bang1);
	    bang1.getColumnModel().getColumn(0).setPreferredWidth(80);
		bang1.getColumnModel().getColumn(1).setPreferredWidth(150);
		bang1.getColumnModel().getColumn(2).setPreferredWidth(150);
		bang1.getColumnModel().getColumn(3).setPreferredWidth(50);
		
		JScrollPane thanhcuontinhtongluong = new JScrollPane();
		thanhcuontinhtongluong.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		thanhcuontinhtongluong.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		thanhcuontinhtongluong.setBounds(10, 277, 386, 185);
		khung1.add(thanhcuontinhtongluong);
		String[] tenCottinhtien = {"IDNV","Tên nhân viên","Tổng số giờ làm","Tiền lương"};
		Object[][] data1 = {};
		model1 = new DefaultTableModel(data1,tenCottinhtien);
		bang2 = new JTable(model1);
		bang2.setBorder(null);
		bang2.setRowHeight(20);
		bang2.getTableHeader().setFont(new Font("Tahamo",Font.BOLD,13));
		bang2.getTableHeader().setBackground(Color.decode("#778da9"));
		bang2.getColumnModel().getColumn(0).setPreferredWidth(80);
		bang2.getColumnModel().getColumn(1).setPreferredWidth(150);
		bang2.getColumnModel().getColumn(2).setPreferredWidth(100);
		bang2.getColumnModel().getColumn(3).setPreferredWidth(80);
		thanhcuontinhtongluong.setViewportView(bang2);
		
		JPanel khung2 = new JPanel();
		khung2.setBackground(Color.decode("#b08968"));
		khung2.setBorder(bo);
		khung2.setBounds(426, 81, 372, 472);
		getContentPane().add(khung2);
		khung2.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Tổng tiền lương:");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(32, 357, 133, 30);
		khung2.add(lblNewLabel_1);
		
		tongtienluong = new JLabel("0");
		tongtienluong.setForeground(new Color(255, 255, 255));
		tongtienluong.setFont(new Font("Tahoma", Font.BOLD, 15));
		tongtienluong.setBounds(163, 357, 149, 30);
		khung2.add(tongtienluong);
		
		comboBox = new JComboBox<String>();
		for(int i=1;i<=12;i++) {
			comboBox.addItem(String.valueOf(i));
		}
		comboBox.setBounds(283, 288, 79, 35);
		khung2.add(comboBox);
		
		JLabel lblNewLabel_2_1 = new JLabel("Tháng:");
		lblNewLabel_2_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_2_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_2_1.setBounds(225, 288, 64, 30);
		khung2.add(lblNewLabel_2_1);
		
		JLabel lblNewLabel_2_2 = new JLabel("Nhà hàng OngHoa");
		lblNewLabel_2_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2_2.setIcon(new ImageIcon("C:\\java\\hinhanh\\master.png"));
		lblNewLabel_2_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_2_2.setBounds(51, 10, 311, 259);
		khung2.add(lblNewLabel_2_2);
		
	}
	
	public static void main(String[] args) {
		GiaoDienQLTinhLuong tinhluong = new GiaoDienQLTinhLuong();
		new SuKienTinhLuong(tinhluong);
		tinhluong.setVisible(true);
	}
}

