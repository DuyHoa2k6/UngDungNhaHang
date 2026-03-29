package View;

import javax.swing.*;

import Controller.SuKienBep;
import Controller.SuKienChamCong;
import Controller.SuKienDatBan;
import Controller.SuKienDatBan.RoundedPanel;
import Controller.SuKienDatMon;
import java.awt.*;
import java.awt.event.MouseAdapter;

public class GiaoDienChinh extends JFrame {
private JPanel congcu;
private RoundedPanel goimon;
private RoundedPanel datban;
private RoundedPanel Bep;
private RoundedPanel PhanCong;
private RoundedPanel DangXuat;
private CardLayout car;
private JPanel carchinh;
private JLabel TenNV,tinnhan;
private Dao.KetNoiDangNhap ketnoidangnhap = new Dao.KetNoiDangNhap();
private String dangnhap;
private GiaoDienBep bep;
private GiaoDienDatMon datMon;
    public GiaoDienChinh(String Dangnhap) {
    	dangnhap = Dangnhap;
    	getContentPane().setLayout(null);
    	setSize(1329,774);
    	setLocationRelativeTo(null);
    	JPanel header = new JPanel();
    	header.setBackground(Color.decode("#806443"));
    	header.setBounds(0, 0, 1312, 44);
    	getContentPane().add(header);
    	header.setLayout(null);
    	TenNV = new JLabel("Tên nhân viên");
    	TenNV.setForeground(new Color(255, 255, 255));
    	TenNV.setText(ketnoidangnhap.TruyVanTenNV(dangnhap).getTENNV());
    	TenNV.setFont(new Font("Tahoma", Font.BOLD, 13));
    	TenNV.setIcon(new ImageIcon("C:\\java\\hinhanh\\nguoidung.png"));
    	TenNV.setBounds(1107, 0, 155, 44);
    	header.add(TenNV);
    	
    	congcu = new JPanel();
    	congcu.setBackground(Color.decode("#806443"));
    	congcu.setBounds(0, 43, 190, 700);
    	getContentPane().add(congcu);
    	congcu.setLayout(null);
    	
    	JLabel lblNewLabel = new JLabel("");
    	lblNewLabel.setIcon(new ImageIcon("C:\\java\\hinhanh\\master.png"));
    	lblNewLabel.setBounds(35, 0, 128, 151);
    	congcu.add(lblNewLabel);
       	
    	car = new CardLayout();
    	carchinh = new JPanel(car);
    	carchinh.setBounds(190, 43, 1122, 694);
    	getContentPane().add(carchinh);
    	
    	GiaoDienChamCongVaNhanNV chamcong = new GiaoDienChamCongVaNhanNV(ketnoidangnhap.TruyVanTenNV(dangnhap).getTENNV());
    	new SuKienChamCong(chamcong);
    	bep = new GiaoDienBep();
    	new SuKienBep(bep);
    	datMon = new GiaoDienDatMon();
    	new SuKienDatMon(datMon,ketnoidangnhap.TruyVanTenNV(dangnhap).getIDNV());
    	GiaoDienDatBan datBan = new GiaoDienDatBan();
    	new SuKienDatBan(datBan);
    	
    	carchinh.add(datMon,"DATMON");
    	carchinh.add(datBan,"DATBAN");
    	carchinh.add(bep,"BEP");
    	carchinh.add(chamcong,"CHAMCONG");
  
  
    	goimon =new RoundedPanel("#a68a64");
    	datban =new RoundedPanel("#a68a64");
    	Bep = new RoundedPanel("#a68a64");
    	PhanCong = new RoundedPanel("#a68a64");
    	DangXuat = new RoundedPanel("#a68a64");
    	
    	ThPCongcu("chamcong",204,"Phân Công",PhanCong);
    	
    	tinnhan = new JLabel("New label");
        ImageIcon hinh = new ImageIcon("C:\\java\\hinhanh\\comment.png");
        Image icon = hinh.getImage().getScaledInstance(50,50,Image.SCALE_SMOOTH);
        tinnhan.setIcon(new ImageIcon(icon));
    	tinnhan.setBounds(127, 152, 53, 42);
    	congcu.add(tinnhan);
    	ThPCongcu("ban",304,"Đặt Bàn",datban);
    	ThPCongcu("dia",404,"Gọi Món",goimon);
    	ThPCongcu("chef",504,"Bếp",Bep);
    	ThPCongcu("dangxuat",604,"Đăng Xuất",DangXuat);
    }
    
    public void ThPCongcu(String link,int trucY,String TenMon,RoundedPanel thanhcongcu) {
         JLabel goimon = new JLabel(TenMon);  
         goimon.setForeground(Color.WHITE);
         goimon.setFont(new Font("Times New Roman",Font.BOLD,20));
         ImageIcon icon = new ImageIcon("C:\\java\\hinhanh\\"+link+".png");
         Image scaledImage = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
         goimon.setIcon(new ImageIcon(scaledImage));
         goimon.setBounds(0, 0, 170, 64);
         
         thanhcongcu.setBounds(10, trucY, 170, 64);
         thanhcongcu.setBorderThickness(4);
         thanhcongcu.setBorderColor(Color.black);
         thanhcongcu.add(goimon);
         congcu.add(thanhcongcu);
    }
    
    public void SuKienDieuHuong(MouseAdapter listen, JPanel panel) {
    	panel.addMouseListener(listen);
    } 
    
    public RoundedPanel getGoimon() {
		return goimon;
	}

	public RoundedPanel getDatban() {
		return datban;
	}
    
	public RoundedPanel getBep() {
		return Bep;
	}

	public CardLayout getCar() {
		return car;
	}
    
	public JPanel getCarchinh() {
		return carchinh;
	}

	public RoundedPanel getPhanCong() {
		return PhanCong;
	}

	public String getDangnhap() {
		return dangnhap;
	}

	public RoundedPanel getDangXuat() {
		return DangXuat;
	}

	public JPanel getCongcu() {
		return congcu;
	}
	
	public JLabel getTinnhan() {
		return tinnhan;
	}

	public GiaoDienBep getGDBep() {
		return bep;
	}

	public void setDatMon(GiaoDienDatMon datMon) {
		this.datMon = datMon;
	}
}
