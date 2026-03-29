package View;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class GiaoDienQLMonAn extends JPanel{
	public JTable table;
	public JTextField timkiem;
	public JTextField khungid;
	public JTextField khungten;
	public JTextField khunghinhanh;
	public JTextField khunggiatien;
    public DefaultTableModel model;
    public JButton brow;
    public JLabel themma,xoama,capnhatma;
	public GiaoDienQLMonAn() {
		setLayout(null);
        setBackground(Color.decode("#d4a276"));
        setPreferredSize(new Dimension(1130, 700));
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 207, 596, 483);
        add(scrollPane);
        
        String[] tenCot = {"IDMA","Tên món ăn","Đơn giá","Link hình ảnh"};
        Object[][] data= {};
        model = new DefaultTableModel(data,tenCot);
        table = new JTable(model);
        table.getTableHeader().setBackground(Color.decode("#778da9"));
        table.setRowHeight(25);
        scrollPane.setViewportView(table);
        
        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1130, 72);
        panel.setBackground(Color.decode("#b08968"));
        add(panel);
        
        JLabel lblNewLabel = new JLabel("Quản lý món ăn");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
        panel.add(lblNewLabel);
        
        timkiem = new JTextField();
        timkiem.setBounds(686, 109, 250, 36);
        add(timkiem);
        timkiem.setColumns(10);
        
        JPanel panel_1 = new JPanel();
        panel_1.setBounds(936, 109, 49, 36);
        add(panel_1);
        panel_1.setLayout(null);
        
        JLabel lblNewLabel_1 = new JLabel("");
       
        lblNewLabel_1.setIcon(new ImageIcon("C:\\java\\hinhanh\\search.png"));
        lblNewLabel_1.setBounds(0, 0, 49, 36);
        panel_1.add(lblNewLabel_1);
        
        themma = new JLabel("Thêm món ăn");
        ImageIcon hinhanh1 =new ImageIcon("C:\\java\\hinhanh\\plus.png");
        Image nen1 = hinhanh1.getImage().getScaledInstance(40,40,Image.SCALE_SMOOTH);
        themma.setIcon(new ImageIcon(nen1));
        themma.setForeground(new Color(0, 0, 0));
        themma.setFont(new Font("Tahoma", Font.BOLD, 13));
        themma.setBounds(10, 75, 161, 50);
        add(themma);
        
        xoama = new JLabel("Xóa món ăn");
        ImageIcon hinhanh2 =new ImageIcon("C:\\java\\hinhanh\\bin.png");
        Image nen2 = hinhanh2.getImage().getScaledInstance(40,40,Image.SCALE_SMOOTH);
        xoama.setIcon(new ImageIcon(nen2));
        xoama.setForeground(Color.BLACK);
        xoama.setFont(new Font("Tahoma", Font.BOLD, 13));
        xoama.setBounds(185, 69, 139, 63);
        add(xoama);
        
        capnhatma = new JLabel("Cập nhật thông tin món ăn");
        ImageIcon hinhanh3 =new ImageIcon("C:\\java\\hinhanh\\update.png");
        Image nen3 = hinhanh3.getImage().getScaledInstance(40,40,Image.SCALE_SMOOTH);
        capnhatma.setIcon(new ImageIcon(nen3));
        capnhatma.setForeground(Color.BLACK);
        capnhatma.setFont(new Font("Tahoma", Font.BOLD, 13));
        capnhatma.setBounds(362, 76, 223, 49);
        add(capnhatma);
        
        JPanel panel_2 = new JPanel();
        Border bo = BorderFactory.createLineBorder(Color.BLACK,1);
        panel_2.setBorder(bo);
        panel_2.setBounds(616, 207, 504, 483);
        add(panel_2);
        panel_2.setLayout(null);
        
        JLabel hinhnen = new JLabel("");
        hinhnen.setBounds(0, 0, 504, 483);
        ImageIcon hinhanh =new ImageIcon("C:\\java\\hinhanh\\background.jpg");
        Image nen = hinhanh.getImage().getScaledInstance(504,483,Image.SCALE_SMOOTH);
        hinhnen.setIcon(new ImageIcon(nen));
        
        JLabel lblNewLabel_3 = new JLabel("New label");
        lblNewLabel_3.setBounds(616, 209, 504, 481);
        add(lblNewLabel_3);

        
        JLabel idma = new JLabel("Nhập IDMA:");
        idma.setBounds(55, 69, 110, 36);
        panel_2.add(idma);
        idma.setForeground(new Color(255, 255, 255));
        idma.setFont(new Font("Tahoma", Font.BOLD, 13));
        
        JLabel tenma = new JLabel("Tên món ăn:");
        tenma.setBounds(55, 171, 110, 36);
        panel_2.add(tenma);
        tenma.setForeground(new Color(255, 255, 255));
        tenma.setFont(new Font("Tahoma", Font.BOLD, 13));
        
        JLabel giatien = new JLabel("Giá tiền:");
        giatien.setBounds(55, 377, 110, 36);
        panel_2.add(giatien);
        giatien.setForeground(new Color(255, 255, 255));
        giatien.setFont(new Font("Tahoma", Font.BOLD, 13));
        
        
        JLabel linkhinhanh = new JLabel("Hình ảnh:");
        linkhinhanh.setBounds(55, 274, 110, 36);
        panel_2.add(linkhinhanh);
        linkhinhanh.setForeground(new Color(255, 255, 255));
        linkhinhanh.setFont(new Font("Tahoma", Font.BOLD, 13));
        
        khungid = new JTextField();
        khungid.setColumns(10);
        khungid.setBounds(211, 71, 183, 36);
        panel_2.add(khungid);
        
        khungten = new JTextField();
        khungten.setColumns(10);
        khungten.setBounds(211, 173, 183, 36);
        panel_2.add(khungten);
        
        khunghinhanh = new JTextField();
        khunghinhanh.setColumns(10);
        khunghinhanh.setBounds(211, 276, 183, 36);
        panel_2.add(khunghinhanh);
        
        khunggiatien = new JTextField();
        khunggiatien.setColumns(10);
        khunggiatien.setBounds(211, 379, 183, 36);
        panel_2.add(khunggiatien);
        
        brow = new JButton("Browse");
        brow.setFont(new Font("Tahoma", Font.BOLD, 13));
        brow.setBounds(409, 274, 85, 36);
        panel_2.add(brow);
        panel_2.add(hinhnen);
	}

}
