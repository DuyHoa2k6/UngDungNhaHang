package View;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import Controller.SuKienChamCong;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import Controller.SuKienDatBan.RoundedPanel;

public class GiaoDienChamCongVaNhanNV extends JPanel{
private String TenNV;
private JTable table;
private DefaultTableModel model;
private JButton chamcongvao,chamcongra;
private JLabel gio,ngay;
	public GiaoDienChamCongVaNhanNV(String tennv) {
		TenNV = tennv;
		setLayout(null);
        setBackground(Color.decode("#d4a276"));
        setPreferredSize(new Dimension(1130, 700));
        
        ImageIcon icon = new ImageIcon("C:\\java\\hinhanh\\background.jpg");
        Image hinh = icon.getImage().getScaledInstance(1130, 700, Image.SCALE_SMOOTH);
        JLabel background = new JLabel();
        background.setBounds(0, 0, 1130, 700); 
        background.setIcon(new ImageIcon(hinh));
        add(background);

        JPanel panel = new JPanel();
        panel.setBackground(Color.decode("#d9dcd6"));
        panel.setBounds(10, 68, 584, 49);
        add(panel);
        
        JLabel lblNewLabel = new JLabel("Bảng phân công ca làm ");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(lblNewLabel);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.setBounds(10, 112, 584, 524);
        add(scrollPane);
        
        String[] data = {"IDNV","Ngày làm việc","Ca làm","Khu làm việc"};
        Object[][] tendl = {};
        model = new DefaultTableModel(tendl,data);
        table = new JTable(model);
        table.getTableHeader().setFont(new Font("Tahoma",Font.BOLD,15));
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(80);
        table.setRowHeight(20);
        scrollPane.setViewportView(table);
        
        RoundedPanel khungcc = new RoundedPanel("#d9dcd6");
        khungcc.setBorderColor(Color.BLACK);
        khungcc.setBorderThickness(2);
        khungcc.setBounds(619, 142, 488, 430);
        add(khungcc);
        khungcc.setLayout(null);
        
        chamcongvao = new JButton("Chấm công vào");
        chamcongvao.setFont(new Font("Tahoma", Font.BOLD, 14));
        chamcongvao.setBounds(46, 304, 153, 33);
        khungcc.add(chamcongvao);
        
        chamcongra =new JButton("Chấm công ra");

        chamcongra.setFont(new Font("Tahoma", Font.BOLD, 14));
        chamcongra.setBounds(287, 304, 153, 33);
        khungcc.add(chamcongra);
        
        JLabel nguoidung = new JLabel("Tên nhân viên:");
        ImageIcon icon1 = new ImageIcon("C:\\java\\hinhanh\\nguoidung.png");
        Image hinh1 = icon1.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
        nguoidung.setIcon(new ImageIcon(hinh1));
        nguoidung.setFont(new Font("Tahoma", Font.BOLD, 14));
        nguoidung.setBounds(46, 100, 145, 39);
        khungcc.add(nguoidung);
        
        JLabel clock = new JLabel("Thời gian hiện tại:");
        clock.setIcon(new ImageIcon("C:\\java\\hinhanh\\clock.png"));
        clock.setFont(new Font("Tahoma", Font.BOLD, 14));
        clock.setBounds(38, 199, 171, 33);
        khungcc.add(clock);
        
        JLabel ten = new JLabel(TenNV);
        ten.setFont(new Font("Tahoma", Font.BOLD, 14));
        ten.setBounds(239, 107, 145, 25);
        khungcc.add(ten);
        
        gio = new JLabel();
        gio.setFont(new Font("Tahoma", Font.BOLD, 14));
        gio.setBounds(239, 203, 117, 25);
        khungcc.add(gio);
        
        ngay = new JLabel();
        ngay.setFont(new Font("Tahoma", Font.BOLD, 14));
        ngay.setBounds(366, 203, 112, 25);
        khungcc.add(ngay);
        setComponentZOrder(background, getComponentCount() - 1);// Đẩy background xuống dưới cùng
	}
	public JTable getTable() {
		return table;
	}
	public DefaultTableModel getModel() {
		return model;
	}
	public JButton getChamcongvao() {
		return chamcongvao;
	}
	public JButton getChamcongra() {
		return chamcongra;
	}
	public String getTenNV() {
		return TenNV;
	}
	public JLabel getGio() {
		return gio;
	}
	public JLabel getNgay() {
		return ngay;
	}
	
	public static void main(String[] args) {
		JFrame frame = new JFrame("Đặt Món");
		GiaoDienChamCongVaNhanNV datmon = new GiaoDienChamCongVaNhanNV("Nguyễn Duy Hòa");
        new SuKienChamCong(datmon);
        frame.setContentPane(datmon);
        frame.setUndecorated(true);
        frame.setBounds(250, 50, 1130, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
	}
}
