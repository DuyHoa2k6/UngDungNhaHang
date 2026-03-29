package View;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import Controller.SuKienDatMon;
import Controller.SuKienQLNV;
import Controller.SuKienThemNV.BoGocTextField;

import javax.swing.ImageIcon;

public class GiaoDienQLNV extends JPanel{
	private JTable table;
	private BoGocTextField timkiem;
    private DefaultTableModel model;
    private JLabel themnv,xoanv,phancong,capnhat;
    private JLabel chamcong;

	public GiaoDienQLNV() {
		 setLayout(null);
	        setBackground(Color.decode("#d4a276"));
	        setPreferredSize(new Dimension(1130, 700));
	        
	        JPanel panel = new JPanel();
	        panel.setBounds(0, 0, 1130, 61);
	        panel.setBackground(Color.decode("#b08968"));
	        add(panel);
	        
	        JLabel lblNewLabel = new JLabel("Quản Lí Nhân Viên");
	        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
	        panel.add(lblNewLabel);
	        
	        themnv = new JLabel("Thêm");
	        themnv.setFont(new Font("Tahoma", Font.PLAIN, 13));
	        themnv.setIcon(new ImageIcon("C:\\java\\hinhanh\\plus.png"));
	        themnv.setBounds(52, 71, 89, 36);
	        add(themnv);
	        
	        JScrollPane scrollPane = new JScrollPane();
	        scrollPane.setBounds(10, 182, 1110, 481);
	        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
	        add(scrollPane);
	        
	        String[] TenCot = {"IDNV","Tên nhân viên","Số điện thoại","EMAIL","Địa chỉ","Mật khẩu"};
	        Object[][] data = {
	        	
	        };
	        model = new DefaultTableModel(data,TenCot);       
	        table = new JTable(model);
	        table.setRowHeight(40);
	        table.setCursor(getCursor());
	        table.setShowGrid(false); 
	        // cho phep thay doi kich thước của bảng
	        table.getTableHeader().setResizingAllowed(true);
	        for (int i = 0; i < table.getColumnCount(); i++) {
	            table.getColumnModel().getColumn(i).setResizable(true);
	        }
	     // Tắt resize tự động và đảm bảo JTable to hơn scrollPane để cuộn xuất hiện
	        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

	        // Thiết lập chiều rộng cột thủ công
	        table.getColumnModel().getColumn(0).setPreferredWidth(80);   // IDNV
	        table.getColumnModel().getColumn(1).setPreferredWidth(200);  // TENNV
	        table.getColumnModel().getColumn(2).setPreferredWidth(170);  // SDT
	        table.getColumnModel().getColumn(3).setPreferredWidth(200);  // EMAIL
	        table.getColumnModel().getColumn(4).setPreferredWidth(250);
	        table.getColumnModel().getColumn(5).setPreferredWidth(250);// DIACHI
	        scrollPane.setViewportView(table);
	        scrollPane.setColumnHeaderView(table.getTableHeader());
	        
	        xoanv = new JLabel("Xóa");
	        xoanv.setFont(new Font("Tahoma", Font.PLAIN, 13));
	        xoanv.setIcon(new ImageIcon("C:\\java\\hinhanh\\bin.png"));
	        xoanv.setBounds(151, 71, 81, 36);
	        add(xoanv);
	        
	        capnhat = new JLabel("Cập nhât");
	        capnhat.setFont(new Font("Tahoma", Font.PLAIN, 13));
	        capnhat.setIcon(new ImageIcon("C:\\java\\hinhanh\\update.png"));
	        capnhat.setBounds(242, 70, 107, 36);
	        add(capnhat);
	        
	        phancong = new JLabel("Phân công");
	        phancong.setFont(new Font("Tahoma", Font.PLAIN, 13));
	        phancong.setIcon(new ImageIcon("C:\\java\\hinhanh\\qa.png"));
	        phancong.setBounds(359, 71, 107, 36);
	        add(phancong);
	        
	        timkiem = new BoGocTextField(20);
	        timkiem.setFont(new Font("Tahoma", Font.BOLD, 13));
	        timkiem.setBounds(676, 93, 271, 36);
	        add(timkiem);
	        timkiem.setColumns(10);
	        
	        JPanel panel_2 = new JPanel();
	        panel_2.setBounds(945, 93, 45, 36);
	        add(panel_2);
	        panel_2.setLayout(null);
	        
	        JLabel lblNewLabel_2 = new JLabel("");
	        lblNewLabel_2.setIcon(new ImageIcon("C:\\java\\hinhanh\\search.png"));
	        lblNewLabel_2.setBounds(10, 0, 35, 36);
	        panel_2.add(lblNewLabel_2);
	        
	        chamcong = new JLabel("Chấm công");
	        chamcong.setIcon(new ImageIcon("C:\\java\\hinhanh\\notepad.png"));
	        chamcong.setFont(new Font("Tahoma", Font.PLAIN, 13));
	        chamcong.setBounds(487, 71, 107, 36);
	        add(chamcong);
	        	        
	}

	public DefaultTableModel getModel() {
		return model;
	}

	public JTable getTable() {
		return table;
	}

	public JTextField getTimkiem() {
		return timkiem;
	}
	
	public JLabel getThemnv() {
		return themnv;
	}

	public JLabel getXoanv() {
		return xoanv;
	}

	public JLabel getPhancong() {
		return phancong;
	}

	public JLabel getCapnhat() {
		return capnhat;
	}
	public JLabel getChamcong() {
		return chamcong;
	}

	public static void main(String[] args) {
		JFrame frame = new JFrame();
        GiaoDienQLNV qlnv = new GiaoDienQLNV();
        new SuKienQLNV(qlnv);
        frame.setContentPane(qlnv);
        frame.setUndecorated(true);
        frame.setBounds(250, 50, 1130, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
	}
}
