package View;

import java.awt.*;
import java.util.List;

import javax.swing.*;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;

import Controller.SuKienDatMon;
import Dao.KetNoiBan;
import Dao.KetNoiMonAn;
import Model.GoiMonAn;
import Model.MonAn;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GiaoDienDatMon extends JPanel {
    private Dao.KetNoiMonAn MonAn = new KetNoiMonAn();
    private Dao.KetNoiBan KNDATBAN=new KetNoiBan();
	private JTextField tk;
    private JScrollPane ThanhCuonTable;
    private JScrollPane ThanhCuon;
    public JPanel Pan;
    private JPanel bestseller;
    private JPanel douong;
    private JPanel doan;
    private JPanel trangmieng;
    private JComboBox<String> LuaChon;
    private JButton BestSeller;
    private JButton ThucUong;
    private JButton DoAn;
    private JButton TrangMieng,ThanhToan;
    public CardLayout car;
    public DefaultTableModel model;
    public  JTable table;
    public MonAn GanMon;
    private JTextField TongTien;
    private JTextField TienKhachTra;
    private JTextField TienThua;
    private GoiMonAn GoiMon=new GoiMonAn();
    private String luaChonMonAn;
    private int iddatban;
    private JLabel In;
    private JTextArea nhanthongtinbep;
    
    public GiaoDienDatMon() {
        setLayout(null);
        setBackground(Color.decode("#d4a276"));
        setPreferredSize(new Dimension(1130, 700));

        DoAn = new JButton("Đồ Ăn");
        DoAn.setForeground(Color.black);
        DoAn.setBackground(new Color(255, 255, 255));
        DoAn.setFont(new Font("Tahoma", Font.BOLD, 12));
        DoAn.setBounds(344, 65, 194, 34);
        add(DoAn);

        ThucUong = new JButton("Thức uống");
        ThucUong.setForeground(Color.black);
        ThucUong.setBackground(new Color(255, 255, 255));
        ThucUong.setFont(new Font("Tahoma", Font.BOLD, 12));
        ThucUong.setBounds(752, 65, 194, 34);
        add(ThucUong);

        BestSeller = new JButton("Best Seller");
        BestSeller.setForeground(Color.black);
        BestSeller.setBackground(new Color(255, 255, 255));
        BestSeller.setFont(new Font("Tahoma", Font.BOLD, 12));
        BestSeller.setBounds(151, 65, 183, 34);
        add(BestSeller);
        
        tk = new JTextField();
        tk.setBounds(339, 10, 371, 34);
        add(tk);
        tk.setColumns(10);
        
        JPanel panel_1 = new JPanel();
        panel_1.setBounds(709, 10, 60, 34);
        add(panel_1);
        panel_1.setLayout(null);
        
        JLabel lblNewLabel = new JLabel("");
        lblNewLabel.setIcon(new ImageIcon("C:\\java\\DACS1\\src\\hinhanh\\loupe.png"));
        lblNewLabel.setBounds(10, 0, 50, 34);
        panel_1.add(lblNewLabel);
        
        TrangMieng = new JButton("Tráng Miệng");
        TrangMieng.setForeground(Color.BLACK);
        TrangMieng.setFont(new Font("Tahoma", Font.BOLD, 12));
        TrangMieng.setBackground(Color.WHITE);
        TrangMieng.setBounds(548, 65, 194, 34);
        add(TrangMieng);
        
        String[] IDBAN= {};
        LuaChon = new JComboBox<>(IDBAN);
        LuaChon.setBackground(new Color(255, 255, 255));
        LuaChon.setBounds(151, 10, 109, 34);
        LuaChon.setFont(new Font("Times New Roman",Font.BOLD,15));
        add(LuaChon);
        
        for(String id : KNDATBAN.DsIDBAN()) {
        	LuaChon.addItem(id);
        }   
        car=new CardLayout();
        Pan=new JPanel(car);
        Pan.setPreferredSize(new Dimension(600, 700));
        
        bestseller=new JPanel();
        bestseller.setLayout(new GridLayout(3,3,25,25));
        bestseller.setBackground(Color.decode("#d6ccc2"));
        
        doan=new JPanel();
        doan.setLayout(new GridLayout(3,3,25,25));
        doan.setBackground(Color.decode("#d6ccc2"));
        
        trangmieng=new JPanel();
        trangmieng.setLayout(new GridLayout(3,3,25,25));
        trangmieng.setBackground(Color.decode("#d6ccc2"));
        
        douong=new JPanel();
        douong.setBackground(Color.decode("#d6ccc2"));
        douong.setLayout(new GridLayout(3,3,25,25));
        
        Pan.add(bestseller,"BSL");
        Pan.add(doan,"DA");
        Pan.add(trangmieng,"TM");
        Pan.add(douong,"TU");
        
        String[] TenCot= {"IDMA","Tên Món Ăn","Giá Tiền","Số Lượng","Ghi Chú","Tình Trạng"};
        Object[][] data={
        	
        };
        model=new DefaultTableModel(data,TenCot);
        table=new JTable(model);
        table.setRowHeight(40);
        table.setCursor(getCursor());
        table.setShowGrid(false);   
        
        ThanhCuon = new JScrollPane(Pan); 
        ThanhCuon.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        ThanhCuon.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        ThanhCuon.setBounds(10, 120, 597, 580);
        add(ThanhCuon);
        
        ThanhCuonTable = new JScrollPane(table);
        ThanhCuonTable.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        ThanhCuonTable.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        ThanhCuonTable.setBounds(617, 120, 503, 389);
        add(ThanhCuonTable);
        
        
        JPanel panel = new JPanel();
        panel.setBounds(617, 519, 503, 171);
        add(panel);
        panel.setLayout(null);
        
        TongTien = new JTextField();
        TongTien.setBounds(99, 29, 148, 25);
        panel.add(TongTien);
        TongTien.setColumns(10);
        
        TienKhachTra = new JTextField();
        TienKhachTra.setBounds(126, 75, 120, 25);
        panel.add(TienKhachTra);
        TienKhachTra.setColumns(10);
        
        TienThua = new JTextField();
        TienThua.setColumns(10);
        TienThua.setBounds(99, 120, 147, 25);
        panel.add(TienThua);
        
        JLabel lblNewLabel_1 = new JLabel("Tổng Tiền");
        lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNewLabel_1.setBounds(20, 28, 69, 25);
        panel.add(lblNewLabel_1);
        
        JLabel lblNewLabel_1_1 = new JLabel("Tiền Khách Trả");
        lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNewLabel_1_1.setBounds(20, 74, 106, 25);
        panel.add(lblNewLabel_1_1);
        
        JLabel lblNewLabel_1_2 = new JLabel("Tiền Thừa");
        lblNewLabel_1_2.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNewLabel_1_2.setBounds(20, 119, 69, 25);
        panel.add(lblNewLabel_1_2);
        
        ThanhToan = new JButton("Thanh Toán");
        ThanhToan.setBackground(new Color(222, 219, 148));
        ThanhToan.setFont(new Font("Tahoma", Font.BOLD, 12));
        ThanhToan.setBounds(287, 119, 106, 39);
        panel.add(ThanhToan);
        
        In = new JLabel("");
        In.setBounds(403, 120, 45, 38);
        panel.add(In);
        In.setIcon(new ImageIcon("C:\\java\\DACS1\\src\\hinhanh\\printer.png"));
        
        nhanthongtinbep = new JTextArea();
        nhanthongtinbep.setFont(new Font("MS Reference Sans Serif", Font.PLAIN, 15));
        nhanthongtinbep.setBounds(287, 29, 193, 83);
        nhanthongtinbep.setEditable(false); // nếu không muốn sửa
        nhanthongtinbep.setLineWrap(true); // tự động xuống dòng
        nhanthongtinbep.setWrapStyleWord(true);
        panel.add(nhanthongtinbep);
        
        JLabel lblNewLabel_1_3 = new JLabel("Thông tin bếp:");
        lblNewLabel_1_3.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNewLabel_1_3.setBounds(287, 0, 120, 25);
        panel.add(lblNewLabel_1_3);
        
        
    }


    public JTextArea getNhanthongtinbep() {
		return nhanthongtinbep;
	}


	public void setNhanthongtinbep(JTextArea nhanthongtinbep) {
		this.nhanthongtinbep = nhanthongtinbep;
	}


	public void XuatHoaDon(MouseAdapter mouse) {
    	In.addMouseListener(mouse);
    }
    
    public void SuKienThanhToan(ActionListener listen) {
    	ThanhToan.addActionListener(listen);
    }
    
    public void LayLuaChon(ActionListener listen) {
    	LuaChon.addActionListener(listen);
    }
    
    public void addActionListenerSearch(DocumentListener listen) {
        tk.getDocument().addDocumentListener(listen);
    }
    
    public void CapNhatGia(TableModelListener listen) {
	model.addTableModelListener(listen);
    }
    // Getter & Setter
    public JTextField getTimKiem() {
        return tk;
    }

	public JButton getBestSeller() {
		return BestSeller;
	}


	public JButton getThucUong() {
		return ThucUong;
	}


	public JButton getDoAn() {
		return DoAn;
	}


	public JButton getTrangMieng() {
		return TrangMieng;
	}
public JPanel getbestseller() {
		return bestseller;
	}

public JPanel getdoan() {
	return doan;
}

public JPanel getdouong() {
	return douong;
}

public JPanel gettrangmieng() {
	return trangmieng;
}

public void setLuaChonMonAn(String luaChonMonAn) {
	this.luaChonMonAn = luaChonMonAn;
}

public String getLuaChonMonAn() {
	return luaChonMonAn;
}

public JComboBox<String> getLuaChon() {
	return LuaChon;
}

public int getIdddatban() {
	return iddatban;
}

public void setIddatban(int idddatban) {
	this.iddatban = idddatban;
}

public JTextField getTongTien() {
	return TongTien;
}

public JTextField getTienKhachTra() {
	return TienKhachTra;
}

public JTextField getTienThua() {
	return TienThua;
}


public GoiMonAn getGoiMon() {
	return GoiMon;
}


public DefaultTableModel getModel() {
	return model;
}


public JTable getTable() {
	return table;
}


public static void main(String[] args) {
        JFrame frame = new JFrame("Đặt Món");
        GiaoDienDatMon datmon = new GiaoDienDatMon();
       new SuKienDatMon(datmon,"HOA001");
        frame.setContentPane(datmon);
        frame.setUndecorated(true);
        frame.setBounds(250, 50, 1130, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
