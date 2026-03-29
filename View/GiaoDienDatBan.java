package View;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.JScrollPane;

import Controller.SuKienDatBan;
import Controller.SuKienDatBan.RoundedPanel;
import Model.DatBan;

import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JFrame;

import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class GiaoDienDatBan extends JPanel{
	private JScrollPane scrollPane;
	private JButton KhuA,KhuB,KhuC;
	public CardLayout cardLayout;
	private JPanel khuA,khuB,khuC; 
	private JPanel panel;
	private JTable table;
	private JLabel datban;
	private JLabel gopban;
	private JLabel chuyenban;
	private Dao.KetNoiBan1 Ketnoi = new Dao.KetNoiBan1();
	private DefaultTableModel model;
	private JLabel iconthongke;
	private JScrollPane thanhcuon;
	private JTable bang;
	private DefaultTableModel model1;
	public GiaoDienDatBan() {
        setLayout(null);
        setBackground(Color.decode("#d4a276"));
        setPreferredSize(new Dimension(1130, 700));
        
        cardLayout =new CardLayout();
        panel = new JPanel(cardLayout);
            
        khuA = new JPanel();
        khuB= new JPanel();
        khuC = new JPanel();
         
        khuA.setLayout(new GridLayout(4,3,20,20));
        khuB.setLayout(new GridLayout(4,3,20,20));
        khuC.setLayout(new GridLayout(4,3,20,20));
        
        khuA.setBackground(Color.decode("#b08968"));
        khuB.setBackground(Color.decode("#b08968"));
        khuC.setBackground(Color.decode("#b08968"));
        
        panel.add(khuA,"KHUA");
        panel.add(khuB,"KHUB");
        panel.add(khuC,"KHUC");
        
        scrollPane = new JScrollPane(panel);
        scrollPane.setBounds(10, 67, 759, 630);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane);
        
        KhuA = new JButton("Khu A");
        KhuA.setBackground(Color.decode("#e3d5ca"));
        KhuA.setIcon(new ImageIcon("C:\\java\\hinhanh\\sun.png"));
        KhuA.setFont(new Font("Tahoma", Font.BOLD, 14));
        KhuA.setBounds(23, 10, 119, 37);
        add(KhuA);
        
        KhuB = new JButton("Khu B");
        KhuB.setBackground(Color.decode("#e3d5ca"));
        KhuB.setIcon(new ImageIcon("C:\\java\\hinhanh\\snowflake.png"));
        KhuB.setFont(new Font("Tahoma", Font.BOLD, 14));
        KhuB.setBounds(152, 10, 119, 37);
        add(KhuB);
        
        KhuC = new JButton("Khu C");
        KhuC.setBackground(Color.decode("#e3d5ca"));
        KhuC.setIcon(new ImageIcon("C:\\java\\hinhanh\\star.png"));
        KhuC.setFont(new Font("Tahoma", Font.BOLD, 14));
        KhuC.setBounds(281, 10, 119, 37);
        add(KhuC);
        
        datban = new JLabel("Đặt bàn");
        datban.setFont(new Font("Tahoma", Font.PLAIN, 13));
        ImageIcon icondatban = new ImageIcon("C:\\java\\hinhanh\\notebook.png");
        Image hinhanhdb = icondatban.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        datban.setIcon(new ImageIcon(hinhanhdb));
        datban.setBounds(471, 10, 98, 47);
        add(datban);
        
        chuyenban = new JLabel("Chuyển bàn");
        chuyenban.setFont(new Font("Tahoma", Font.PLAIN, 13));
        ImageIcon iconchuyenban = new ImageIcon("C:\\java\\hinhanh\\exchange.png");
        Image hinhanhcb = iconchuyenban.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        chuyenban.setIcon(new ImageIcon(hinhanhcb));
        chuyenban.setBounds(603, 10, 119, 47);
        add(chuyenban);
        
        gopban = new JLabel("Gộp bàn");
        gopban.setFont(new Font("Tahoma", Font.PLAIN, 13));
        ImageIcon icon = new ImageIcon("C:\\java\\hinhanh\\workshop.png");
        Image hinhanh = icon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
        gopban.setIcon(new ImageIcon(hinhanh));
        gopban.setBounds(755, 6, 98, 46);
        add(gopban);
        
        JScrollPane chuaBang = new JScrollPane();
        chuaBang.setBounds(779, 67, 341, 308);
        chuaBang.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        chuaBang.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(chuaBang);
        
              
        String[] header = {"IDDATBAN","IDBAN","Thời gian đặt bàn"};
        Object[][] data={
        		
        };
        model =new DefaultTableModel(data,header);
        table = new JTable(model);
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(80);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        for(DatBan db : Ketnoi.LayDsBanDaDuocDat()) {
        	model.addRow(new Object[] {
        			db.getIDDATBAN(),
        			db.getIDBAN(),
        			db.getThoiGian()
        	});
        }   
        table.setRowHeight(30);
        chuaBang.setViewportView(table);
           
        RoundedPanel Thongke = new RoundedPanel("#343a40");
		Thongke.setBounds(779, 425, 341, 265);
		Thongke.setBorderColor(Color.BLACK);
		Thongke.setBorderThickness(3);
		Thongke.setLayout(null);
		add(Thongke);
		
		iconthongke = new JLabel("");
		ImageIcon icon2= new ImageIcon("C:\\java\\hinhanh\\thongke.jpg");
		Image hinh3 = icon2.getImage().getScaledInstance(321, 265, Image.SCALE_SMOOTH);
		iconthongke.setIcon(new ImageIcon(hinh3));
		iconthongke.setBounds(10, 0, 321, 265);
			
		thanhcuon = new JScrollPane();
		thanhcuon.setBounds(10, 84, 321, 82);
		Thongke.add(thanhcuon);
		
		String[] tencot = {"Tên khu","Bàn trống","Bàn đã đặt"};
		Object[][] dulieu = {};
		model1 = new DefaultTableModel(dulieu,tencot);
		bang = new JTable(model1);
		bang.setRowHeight(20);
		bang.getTableHeader().setForeground(Color.WHITE);
		bang.getTableHeader().setBackground(Color.decode("#495057"));
		thanhcuon.setViewportView(bang);
		Thongke.add(iconthongke);
	//	setComponentZOrder(iconthongke, getComponentCount()-1);
	}
	public JButton getKhuA() {
		return KhuA;
	}
	public JButton getKhuB() {
		return KhuB;
	}
	public JButton getKhuC() {
		return KhuC;
	}
	public JPanel getPanel() {
		return panel;
	}
	public JPanel getkhuA() {
		return khuA;
	}
	public JPanel getkhuB() {
		return khuB;
	}
	public JPanel getkhuC() {
		return khuC;
	}
	public JLabel getDatban() {
		return datban;
	}
	public JLabel getGopban() {
		return gopban;
	}
	public JLabel getChuyenban() {
		return chuyenban;
	}
	public DefaultTableModel getModel() {
		return model;
	}
	public JTable getTable() {
		return table;
	}
	public JTable getBang() {
		return bang;
	}
	public DefaultTableModel getModel1() {
		return model1;
	}
	public static void main(String[] args) {
		 JFrame frame = new JFrame("Giao Diện Đặt Bàn");
         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         GiaoDienDatBan giaodien = new GiaoDienDatBan();
         new SuKienDatBan(giaodien);     
         frame.setSize(1150, 750); // Hoặc frame.pack();
         frame.setLocationRelativeTo(null); // Canh giữa màn hình
         frame.setContentPane(giaodien);
         frame.setVisible(true);
	}
}
