package View;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import Controller.SuKienDatBan.RoundedPanel;
import Controller.SuKienThongKe;
import Model.LichSuMonAn;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JFrame;

public class GiaoDienThongKe extends JPanel{
	public JTable table;
	private Dao.KetNoiMonAn KetNoiMonAn = new Dao.KetNoiMonAn();
	public JComboBox<String> chonthang,nam;
	public DefaultTableModel model;
	public JLabel TongSo;
	public JPanel panel_3;
	public GiaoDienThongKe() {
		setLayout(null);
        setBackground(Color.decode("#d4a276"));
        setPreferredSize(new Dimension(1130, 700));
        
        JPanel panel = new JPanel();
        panel.setBackground(Color.decode("#b08968"));
        panel.setBounds(0, 0, 1130, 73);
        add(panel);
        
        JLabel lblNewLabel = new JLabel("Thống kê doanh thu ");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(lblNewLabel);
        
        JPanel panel_1 = new JPanel();
        Border vien2 = BorderFactory.createLineBorder(Color.BLACK,2);
        panel_1.setBorder(vien2);
        panel_1.setBackground(Color.decode("#b08968"));
        panel_1.setBounds(10, 88, 580, 602);
        add(panel_1);
        panel_1.setLayout(null);
        
        panel_3 = new JPanel();
        panel_3.setBackground(Color.decode("#b08968"));
        panel_3.setBounds(10, 47, 560, 500);
        panel_1.add(panel_3);
        
        JPanel panel_2 = new JPanel();
        panel_2.setBackground(Color.decode("#b08968"));
        Border border = BorderFactory.createLineBorder(Color.BLACK, 2);
        panel_2.setBorder(border);
        panel_2.setBounds(600, 88, 520, 602);
        add(panel_2);
        panel_2.setLayout(null);
        
        JScrollPane thanhcuon = new JScrollPane();
        thanhcuon.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        thanhcuon.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        thanhcuon.setBounds(10, 82, 500, 166);
        panel_2.add(thanhcuon);
        
        String[] tencot = {"IDMA","Tên món ăn","Số lượng"};
        Object[][] data ={
        	
        };
        model = new DefaultTableModel(data,tencot);
        table = new JTable(model);
        table.setShowGrid(false);
        for(LichSuMonAn lsma : KetNoiMonAn.LayMonAnBanChay()) {
        	String tenma = KetNoiMonAn.LayTenMA(lsma.getIDMA());
        	model.addRow(new Object[] {
        			lsma.getIDMA(),
        			tenma,
        			lsma.getSOLUONG(),
        	});
        }
       // Xóa khoảng cách giữa các ô
        table.setIntercellSpacing(new Dimension(0, 0));

       // (Tuỳ chọn) Xoá viền xung quanh JTable
        table.setBorder(null);
        table.getTableHeader().setForeground(Color.BLACK);
        table.getTableHeader().setFont(new Font("Tahoma",Font.BOLD,14));
        table.getTableHeader().setBackground(Color.decode("#778da9"));
        table.setRowHeight(25);
        thanhcuon.setViewportView(table);
        Border border1 = BorderFactory.createLineBorder(Color.BLACK, 1);
        
        JPanel panel_5 = new JPanel();
        panel_5.setBackground(Color.decode("#eae2b7"));
        Border vien = BorderFactory.createLineBorder(Color.BLACK, 1);
        panel_5.setBorder(vien);
        panel_5.setBounds(10, 10, 500, 62);
        panel_2.add(panel_5);
        
        JLabel lblNewLabel_5 = new JLabel("Danh sách món ăn bán chạy");
        lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel_5.add(lblNewLabel_5);
        
        chonthang = new JComboBox<>();
        for(int i=1;i<=12;i++) {
        	chonthang.addItem(String.valueOf(i));
        }
        chonthang.setBounds(264, 278, 87, 37);
        panel_2.add(chonthang);
        
        JLabel lblNewLabel_3 = new JLabel("Tháng:");
        lblNewLabel_3.setBounds(207, 276, 58, 37);
        panel_2.add(lblNewLabel_3);
        lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 14));
        
        JLabel lblNewLabel_3_1 = new JLabel("Năm:");
        lblNewLabel_3_1.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblNewLabel_3_1.setBounds(375, 278, 48, 37);
        panel_2.add(lblNewLabel_3_1);
        
        nam = new JComboBox<String>();
        nam.addItem("2022");    
        nam.addItem("2023");
        nam.addItem("2024");
        nam.addItem("2025");
        nam.addItem("2026");
        nam.setBounds(423, 278, 87, 37);
        panel_2.add(nam);
        
        RoundedPanel panel_4 = new RoundedPanel("#eae2b7");
        panel_4.setBounds(10, 350, 500, 242);
        panel_2.add(panel_4);
        panel_4.setBorderColor(Color.BLACK);
        panel_4.setBorderThickness(2);
        panel_4.setLayout(null);
        
        JLabel lblNewLabel_2 = new JLabel("Số lượng món ăn bán ra ");
        lblNewLabel_2.setBounds(134, 10, 243, 25);
        lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel_4.add(lblNewLabel_2);
        
        JLabel lblNewLabel_4 = new JLabel("Tổng số lượng món ăn bán ra:");
        lblNewLabel_4.setBounds(39, 65, 235, 28);
        panel_4.add(lblNewLabel_4);
        lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 15));
        
        TongSo = new JLabel("");
        TongSo.setFont(new Font("Tahoma", Font.PLAIN, 13));
        TongSo.setBounds(277, 65, 55, 28);
        panel_4.add(TongSo);
	}
	
	
public static void main(String[] args) {
	JFrame frame = new JFrame("Đặt Món");
    GiaoDienThongKe datmon = new GiaoDienThongKe();
    new SuKienThongKe(datmon);
    frame.setContentPane(datmon);
    frame.setUndecorated(true);
    frame.setBounds(250, 50, 1130, 700);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);
}
}
