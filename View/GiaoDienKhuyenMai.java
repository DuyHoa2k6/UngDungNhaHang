package View;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import Controller.SuKienThemKhuyenMai;
import Controller.SuKienThemNV.BoGocTextField;
public class GiaoDienKhuyenMai extends JPanel{
	private JTable table;
	private BoGocTextField timkiem,tenkm,makm,phantram;
    private DefaultTableModel model;
    private JLabel themkm,xoakm,capnhatkm;
    private JDateChooser ngaybatdau,ngayketthuc;
    
	public GiaoDienKhuyenMai() {
		setLayout(null);
        setBackground(Color.decode("#d4a276"));
        setPreferredSize(new Dimension(1130, 700));
        
        JPanel panel = new JPanel();
        panel.setBackground(Color.decode("#b08968"));
        panel.setBounds(0, 0, 1130, 65);
        add(panel);
        
        JLabel lblNewLabel = new JLabel("Quản lý khuyến mãi");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(lblNewLabel);
        
        themkm = new JLabel("Tạo khuyến mãi");
        themkm.setFont(new Font("Tahoma", Font.PLAIN, 13));
        themkm.setIcon(new ImageIcon("C:\\java\\hinhanh\\plus.png"));
        themkm.setBounds(52, 71, 137, 36);
        add(themkm);
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 186, 678, 504);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane);
        
        String[] TenCot = {"Mã khuyến mãi","Tên khuyến mãi","% Giảm ","Ngày bắt đầu","Ngày kết thúc","Trạng thái"};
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
        table.getColumnModel().getColumn(0).setPreferredWidth(150);   // IDNV
        table.getColumnModel().getColumn(1).setPreferredWidth(200);  // TENNV
        table.getColumnModel().getColumn(2).setPreferredWidth(80);  // SDT
        table.getColumnModel().getColumn(3).setPreferredWidth(200);  // EMAIL
        table.getColumnModel().getColumn(4).setPreferredWidth(200);
        table.getColumnModel().getColumn(5).setPreferredWidth(200);// DIACHI
        scrollPane.setViewportView(table);
        scrollPane.setColumnHeaderView(table.getTableHeader());
        
        xoakm = new JLabel("Xóa khuyễn mãi");
        xoakm.setFont(new Font("Tahoma", Font.PLAIN, 13));
        xoakm.setIcon(new ImageIcon("C:\\java\\hinhanh\\bin.png"));
        xoakm.setBounds(200, 71, 137, 36);
        add(xoakm);
        
        capnhatkm = new JLabel("Cập nhât khuyễn mãi");
        capnhatkm.setFont(new Font("Tahoma", Font.PLAIN, 13));
        capnhatkm.setIcon(new ImageIcon("C:\\java\\hinhanh\\update.png"));
        capnhatkm.setBounds(354, 71, 168, 36);
        add(capnhatkm);
        
        timkiem = new BoGocTextField(20);
        timkiem.setFont(new Font("Tahoma", Font.BOLD, 13));
        timkiem.setBounds(671, 106, 271, 36);
        add(timkiem);
        timkiem.setColumns(10);
        
        JPanel panel_2 = new JPanel();
        panel_2.setBounds(939, 106, 45, 36);
        add(panel_2);
        panel_2.setLayout(null);
        
        JLabel lblNewLabel_2 = new JLabel("");
        lblNewLabel_2.setBounds(10, 0, 35, 36);
        panel_2.add(lblNewLabel_2);
        lblNewLabel_2.setIcon(new ImageIcon("C:\\java\\hinhanh\\search.png"));
        
        table.getTableHeader().setBackground(Color.decode("#adb5bd"));
        table.getTableHeader().setFont(new Font("Tahoma",Font.BOLD,15));
        table.setRowHeight(20);
        
        JPanel khungkm = new JPanel();
	    khungkm.setBounds(698, 186, 422, 504);
	    khungkm.setBorder(BorderFactory.createLineBorder(Color.BLACK));
	    khungkm.setLayout(null);
	    khungkm.setBackground(Color.decode("#adb5bd"));
	    add(khungkm);
	    revalidate();
	    repaint();

	    // Mã khuyến mãi
	    JLabel lblMaKM = new JLabel("Mã KM:");
	    ImageIcon icon1 = new ImageIcon("C:\\java\\hinhanh\\coupon.png");
	    Image hinh1 = icon1.getImage().getScaledInstance(30,30, Image.SCALE_SMOOTH);
	    //lblMaKM.setIcon(new ImageIcon(hinh1));
	    lblMaKM.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    lblMaKM.setBounds(10, 65, 100, 30);
	    khungkm.add(lblMaKM);

	    makm = new BoGocTextField(20);
	    makm.setBounds(165, 68, 220, 30);
	    khungkm.add(makm);
	    makm.setColumns(10);

	    // Tên khuyến mãi
	    JLabel lblTenKM = new JLabel("Tên KM:");
	    ImageIcon icon2 = new ImageIcon("C:\\java\\hinhanh\\student-id.png");
	    Image hinh2 = icon2.getImage().getScaledInstance(30,30, Image.SCALE_SMOOTH);
	    lblTenKM.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    //lblTenKM.setIcon(new ImageIcon(hinh2));
	    lblTenKM.setBounds(10, 152, 100, 30);
	    khungkm.add(lblTenKM);

	    tenkm = new BoGocTextField(20);
	    tenkm.setBounds(165, 155, 220, 30);
	    khungkm.add(tenkm);
	    tenkm.setColumns(10);

	    // Phần trăm giảm
	    JLabel lblPhanTram = new JLabel("Phần trăm:");
	    ImageIcon icon3 = new ImageIcon("C:\\java\\hinhanh\\tax.png");
	    Image hinh3 = icon3.getImage().getScaledInstance(30,30, Image.SCALE_SMOOTH);
	    lblPhanTram.setFont(new Font("Tahoma", Font.PLAIN, 14));
	   // lblPhanTram.setIcon(new ImageIcon(hinh3));
	    lblPhanTram.setBounds(10, 242, 134, 30);
	    khungkm.add(lblPhanTram);

	    phantram = new BoGocTextField(20);
	    phantram.setBounds(165, 245, 220, 30);
	    khungkm.add(phantram);
	    phantram.setColumns(10);

	    // Ngày bắt đầu
	    JLabel lblNgayBatDau = new JLabel("Ngày bắt đầu:");
	    ImageIcon icon4 = new ImageIcon("C:\\java\\hinhanh\\start.png");
	    Image hinh4 = icon4.getImage().getScaledInstance(30,30, Image.SCALE_SMOOTH);
	    lblNgayBatDau.setFont(new Font("Tahoma", Font.PLAIN, 14));
	   // lblNgayBatDau.setIcon(new ImageIcon(hinh4));
	    lblNgayBatDau.setBounds(10, 331, 150, 30);
	    khungkm.add(lblNgayBatDau);

	    // Ngày kết thúc
	    JLabel lblNgayKetThuc = new JLabel("Ngày kết thúc:");
	    ImageIcon icon5 = new ImageIcon("C:\\java\\hinhanh\\hourglass.png");
	    Image hinh5 = icon5.getImage().getScaledInstance(30,30, Image.SCALE_SMOOTH);
	  //  lblNgayKetThuc.setIcon(new ImageIcon(hinh5));
	    lblNgayKetThuc.setFont(new Font("Tahoma", Font.PLAIN, 14));
	    lblNgayKetThuc.setBounds(10, 411, 150, 30);
	    khungkm.add(lblNgayKetThuc);
	    
	    ngaybatdau = new JDateChooser();
	    ngaybatdau.setBounds(165, 331, 113, 30);
	    khungkm.add(ngaybatdau);
	    
	    ngayketthuc = new JDateChooser();
	    ngayketthuc.setBounds(165, 411, 113, 30);
	    khungkm.add(ngayketthuc);
	}
	public JTable getTable() {
		return table;
	}
	public BoGocTextField getTimkiem() {
		return timkiem;
	}
	public DefaultTableModel getModel() {
		return model;
	}
	public JLabel getThemkm() {
		return themkm;
	}
	public JLabel getXoakm() {
		return xoakm;
	}

	public JLabel getCapnhatkm() {
		return capnhatkm;
	}
	
	public BoGocTextField getTenkm() {
		return tenkm;
	}
	public BoGocTextField getMakm() {
		return makm;
	}
	public BoGocTextField getPhantram() {
		return phantram;
	}
	
	public JDateChooser getNgaybatdau() {
		return ngaybatdau;
	}
	public JDateChooser getNgayketthuc() {
		return ngayketthuc;
	}
	public static void main(String[] args) {
		JFrame frame = new JFrame();
        GiaoDienKhuyenMai qlnv = new GiaoDienKhuyenMai();
        new SuKienThemKhuyenMai(qlnv);
        frame.setContentPane(qlnv);
        frame.setUndecorated(true);
        frame.setBounds(250, 50, 1130, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
	}
}
