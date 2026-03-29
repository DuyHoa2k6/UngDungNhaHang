package View;

import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import Controller.SuKienBep;
import Model.GoiMonAn;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JButton;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTextArea;

public class GiaoDienBep extends JPanel{
	private JTable table;
	private DefaultTableModel dfTable;
	private JButton xoamon;
	private JComboBox<String> Tinhtrangmon;
	private JComboBox<String> dsidban;
	private JTextArea ghichu;
    private JButton xacnhan;
    
	private Dao.KetNoiBan KNBAN= new Dao.KetNoiBan();
public GiaoDienBep() { 
	setLayout(null);
    setBackground(Color.decode("#d4a276"));
    setPreferredSize(new Dimension(1130, 700));

    String[] TenCot= {"IDMA","Tên Món Ăn","Giá Tiền","Số Lượng","Ghi Chú","Tình Trạng"};
    Object[][] data={
    	
    };
    dfTable=new DefaultTableModel(data,TenCot);
    table=new JTable(dfTable);
    table.setRowHeight(40);
    table.setCursor(getCursor());
    table.setShowGrid(false);  
    table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));
    table.getTableHeader().setForeground(Color.WHITE);
    table.getTableHeader().setPreferredSize(new Dimension(0, 30));
    table.getTableHeader().setBackground(Color.decode("#9c6644"));
    table.setBackground(Color.decode("#ddb892"));
    JScrollPane scrollPane = new JScrollPane(table);
    scrollPane.setBackground(Color.decode("#ddb892"));
    scrollPane.setBounds(34, 10, 1066, 497);
    add(scrollPane);
    
    JPanel panel = new JPanel();
    panel.setBackground(Color.decode("#b08968"));
    panel.setBounds(34, 512, 1066, 178);
    add(panel);
    panel.setLayout(null);
    
    JLabel lblNewLabel = new JLabel("Ghi Chú: ");
    lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
    lblNewLabel.setBounds(518, 10, 75, 28);
    panel.add(lblNewLabel);
    
    Tinhtrangmon = new JComboBox<>();
    Tinhtrangmon.setFont(new Font("Tahoma", Font.BOLD, 13));
    String[] dulieutinhtrang = {"Chưa xác nhận", "Đã xác nhận"};
    for(String tt : dulieutinhtrang) {
        Tinhtrangmon.addItem(tt);
    }
    Tinhtrangmon.setBounds(168, 10, 131, 30);
    panel.add(Tinhtrangmon);

    
    JLabel lblTnhTrngMn = new JLabel("Tình Trạng Món: ");
    lblTnhTrngMn.setFont(new Font("Tahoma", Font.BOLD, 15));
    lblTnhTrngMn.setBounds(33, 10, 131, 28);
    panel.add(lblTnhTrngMn);
    
    xoamon = new JButton("Xóa Món");
    xoamon.setForeground(new Color(0, 0, 0));
    xoamon.setBackground(Color.decode("#eddea4"));
    xoamon.setFont(new Font("Tahoma", Font.BOLD, 13));
    xoamon.setBounds(924, 118, 98, 37);
    panel.add(xoamon);
    
    dsidban = new JComboBox<String>();
    for(String id : KNBAN.DsIDBAN()) {
    	dsidban.addItem(id);
    }   
    dsidban.setFont(new Font("Tahoma", Font.BOLD, 13));
    dsidban.setBounds(387, 10, 98, 30);
    panel.add(dsidban);
    
    JLabel lblIdban = new JLabel("IDBAN:");
    lblIdban.setFont(new Font("Tahoma", Font.BOLD, 15));
    lblIdban.setBounds(320, 10, 57, 28);
    panel.add(lblIdban);
    
    ghichu = new JTextArea();
    ghichu.setFont(new Font("Monospaced", Font.BOLD, 15));
    ghichu.setBounds(587, 40, 278, 115);
    panel.add(ghichu);
    
    xacnhan = new JButton("Xác Nhận");
    xacnhan.setForeground(Color.BLACK);
    xacnhan.setFont(new Font("Tahoma", Font.BOLD, 13));
    xacnhan.setBackground(new Color(237, 222, 164));
    xacnhan.setBounds(924, 60, 98, 37);
    panel.add(xacnhan);
    
}


public void showMonTheoIDBan(List<GoiMonAn> MonAn) {
	for(GoiMonAn goimon : MonAn) {
		dfTable.addRow(new Object[] {
				goimon.getIDMA(),
				goimon.getTenMonAn(),
				goimon.getThanhTien(),
				goimon.getSoLuong(),
				goimon.getGhiChu(),
				goimon.getTinhTrang()
		});
	}
}

public JComboBox<String> getDsidban() {
	return dsidban;
}

public JTable getTable() {
	return table;
}

public DefaultTableModel getDfTable() {
	return dfTable;
}

public JComboBox<String> getTinhtrangmon() {
	return Tinhtrangmon;
}

public JButton getXoamon() {
	return xoamon;
}

public JTextArea getGhichu() {
	return ghichu;
}
public JButton getXacnhan() {
	return xacnhan;
}

public static void main(String[] args) {
        // Tạo frame
        JFrame frame = new JFrame("Giao Diện Bếp");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        GiaoDienBep giaoDienBep = new GiaoDienBep();
        new SuKienBep(giaoDienBep);
        frame.setContentPane(giaoDienBep);
        frame.pack(); // Tự động set kích thước theo preferredSize
        frame.setLocationRelativeTo(null); // Canh giữa màn hình
        frame.setVisible(true);

}
}
