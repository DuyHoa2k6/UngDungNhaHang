package View;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import Controller.SuKienPhanCong;
import Controller.SuKienDatBan.RoundedPanel;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;

public class GiaoDienPhanCong extends JFrame{
	private JTable table;
	private  RoundedPanel hinhanh;
    private DefaultTableModel model;
    private JButton phancong;
    private JComboBox<String> khu,calam;
    private String idnv;
    private JLabel ngaylam;
	public GiaoDienPhanCong(String Ten,String ID,String link) {
		idnv = ID;
		setSize(711,600);
		getContentPane().setLayout(null);
		setLocationRelativeTo(null);
		JPanel panel = new JPanel();
		panel.setBackground(new Color(192, 192, 192));
		panel.setBounds(0, 0, 697, 71);
		getContentPane().add(panel);
		
		JLabel lblNewLabel = new JLabel("Phân công làm việc ");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
		panel.add(lblNewLabel);
		
		JLabel lb = new JLabel("Tên nhân viên:");
		lb.setFont(new Font("Tahoma", Font.BOLD, 14));
		lb.setBounds(23, 126, 118, 22);
		getContentPane().add(lb);
		
		JLabel tennv = new JLabel(Ten);
		tennv.setFont(new Font("Tahoma", Font.BOLD, 14));
		tennv.setBounds(146, 126, 176, 22);
		getContentPane().add(tennv);
		
		JLabel lblIdNhnVin = new JLabel("ID nhân viên:");
		lblIdNhnVin.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblIdNhnVin.setBounds(23, 179, 118, 22);
		getContentPane().add(lblIdNhnVin);
		
		JLabel tennv_1 = new JLabel(ID);
		tennv_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		tennv_1.setBounds(146, 179, 118, 22);
		getContentPane().add(tennv_1);
		
		hinhanh = new  RoundedPanel("#eae2b7");
		hinhanh.setBorderColor(Color.BLACK);
		hinhanh.setBorderThickness(3);
		hinhanh.setBounds(482, 84, 162, 168);
		getContentPane().add(hinhanh);
		hinhanh.setLayout(null);
		
		JLabel linkhinh = new JLabel("");
		linkhinh.setIcon(new ImageIcon(link));
		linkhinh.setBounds(10, 10, 142, 148);
		hinhanh.add(linkhinh);
		
		JLabel ngaylv = new JLabel("Ngày làm việc:");
		ngaylv.setFont(new Font("Tahoma", Font.BOLD, 14));
		ngaylv.setBounds(23, 228, 118, 22);
		getContentPane().add(ngaylv);
		
		JLabel khulv = new JLabel("Khu làm việc:");
		khulv.setFont(new Font("Tahoma", Font.BOLD, 14));
		khulv.setBounds(23, 270, 118, 22);
		getContentPane().add(khulv);
		
		JLabel calv = new JLabel("Ca làm việc:");
		calv.setFont(new Font("Tahoma", Font.BOLD, 14));
		calv.setBounds(23, 311, 118, 22);
		getContentPane().add(calv);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 365, 697, 188);
		getContentPane().add(scrollPane);
		
		Object[][] data= {};
		String [] tencot = {"IDNV","Ngày làm việc","Ca làm việc","Khu làm việc"};
		model = new DefaultTableModel(data,tencot);
		table = new JTable(model);
		table.getTableHeader().setFont(new Font("Times New Roman",Font.BOLD,15));
		table.getTableHeader().setBackground(new Color(192, 192, 192));
		scrollPane.setViewportView(table);
		
		phancong =new JButton("Phân công");
		phancong.setFont(new Font("Tahoma", Font.BOLD, 13));
		phancong.setBounds(516, 292, 110, 25);
		getContentPane().add(phancong);
		
		Date homnay = new Date(); // Ngày hiện tại
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy"); // Định dạng ngày
		String ngay = sdf.format(homnay);

		ngaylam = new JLabel(ngay);
		ngaylam.setFont(new Font("Tahoma", Font.BOLD, 14));
		ngaylam.setBounds(146, 230, 118, 22);
		getContentPane().add(ngaylam);
		
		khu = new JComboBox<>();
		String[] thanhphan = {"Khu A","Khu B","Khu C"};
		for(String tp : thanhphan) {
			khu.addItem(tp);
		}
		khu.setBounds(146, 263, 78, 31);
		getContentPane().add(khu);
		
		calam = new JComboBox<>();
		String[] lamviec = {"Sáng","Trưa","Tối"};
		for(String lv : lamviec) {
			calam.addItem(lv);
		}
		calam.setBounds(146, 302, 78, 31);
		getContentPane().add(calam);
				
	}

	public JTable getTable() {
		return table;
	}

	public RoundedPanel getHinhanh() {
		return hinhanh;
	}
	
	public DefaultTableModel getModel() {
		return model;
	}

	public JButton getPhancong() {
		return phancong;
	}

	public JComboBox<String> getKhu() {
		return khu;
	}

	public JComboBox<String> getCalam() {
		return calam;
	}

	public String getIdnv() {
		return idnv;
	}

	public JLabel getNgaylam() {
		return ngaylam;
	}

//	public static void main(String[] args) {
//		GiaoDienPhanCong pc = new GiaoDienPhanCong("Nguyễn Duy Hòa","HOA001","C:\\java\\hinhanh\\master.png");
//		new SuKienPhanCong(pc);
//		pc.setVisible(true);
//	}
}
