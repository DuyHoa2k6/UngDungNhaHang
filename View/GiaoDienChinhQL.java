package View;

import javax.swing.*;

import Controller.SuKienDatBan.RoundedPanel;
import Controller.SuKienQLMonAn;
import Controller.SuKienQLNV;
import Controller.SuKienQuanLi;
import Controller.SuKienThemKhuyenMai;
import Controller.SuKienThongKe;

import java.awt.*;

public class GiaoDienChinhQL extends JFrame {
private JPanel congcu;
private RoundedPanel nhanvien,khuyenmai,thongke,monan;
private RoundedPanel DangXuat;
private CardLayout car;
private JPanel carchinh;
private JLabel TenQL;
private Dao.KetNoiDangNhap ketnoidangnhap = new Dao.KetNoiDangNhap();
private String dangnhap;
    public GiaoDienChinhQL(String Dangnhap) {
    	dangnhap = Dangnhap;
    	getContentPane().setLayout(null);
    	setSize(1329,774);
    	setLocationRelativeTo(null);
    	JPanel header = new JPanel();
    	header.setBackground(Color.decode("#806443"));
    	header.setBounds(0, 0, 1312, 44);
    	getContentPane().add(header);
    	header.setLayout(null);
    	TenQL = new JLabel("Tên nhân viên");
    	TenQL.setForeground(new Color(255, 255, 255));
    	TenQL.setText(ketnoidangnhap.TruyVanTenQL(dangnhap).getTENQL());
    	TenQL.setFont(new Font("Tahoma", Font.BOLD, 13));
    	TenQL.setIcon(new ImageIcon("C:\\java\\hinhanh\\nguoidung.png"));
    	TenQL.setBounds(1107, 0, 155, 44);
    	header.add(TenQL);
    	
    	congcu = new JPanel();
    	congcu.setBackground(Color.decode("#806443"));
    	congcu.setBounds(0, 43, 190, 700);
    	getContentPane().add(congcu);
    	congcu.setLayout(null);
    	
    	JLabel lblNewLabel = new JLabel("");
    	ImageIcon hinhanh = new ImageIcon("C:\\java\\hinhanh\\manager.png");
    	Image icon = hinhanh.getImage().getScaledInstance(128, 151,Image.SCALE_SMOOTH);
    	lblNewLabel.setIcon(new ImageIcon(icon));
    	lblNewLabel.setBounds(35, 0, 128, 151);
    	congcu.add(lblNewLabel);
    	
    	JLabel lblNewLabel_1 = new JLabel("Quản lý");
    	lblNewLabel_1.setForeground(new Color(255, 255, 255));
    	lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
    	lblNewLabel_1.setBounds(62, 152, 82, 28);
    	congcu.add(lblNewLabel_1);
       	
    	car = new CardLayout();
    	carchinh = new JPanel(car);
    	carchinh.setBounds(190, 43, 1122, 694);
    	getContentPane().add(carchinh);
    	   	
    	GiaoDienQLNV ql = new GiaoDienQLNV();
    	new SuKienQLNV(ql);
    	
    	GiaoDienKhuyenMai km = new GiaoDienKhuyenMai();
    	new SuKienThemKhuyenMai(km);
  
    	GiaoDienThongKe tk = new GiaoDienThongKe();
    	new SuKienThongKe(tk);
    	
    	GiaoDienQLMonAn ma = new GiaoDienQLMonAn();
    	new SuKienQLMonAn(ma);
    	
        carchinh.add(ql,"NHANVIEN");
        carchinh.add(km,"KHUYENMAI");
        carchinh.add(tk,"THONGKE");
        carchinh.add(ma,"MONAN");
        
    	nhanvien =new RoundedPanel("#a68a64");
    	khuyenmai =new RoundedPanel("#a68a64");
    	thongke = new RoundedPanel("#a68a64");
    	monan = new RoundedPanel("#a68a64");
    	DangXuat = new RoundedPanel("#a68a64");
    	
    	ThPCongcu("management",204,"Nhân viên",nhanvien);
    	ThPCongcu("promotion",304,"Khuyến mãi",khuyenmai);
    	ThPCongcu("analysis",404,"Thống kê",thongke);
    	ThPCongcu("dish",504,"Món ăn",monan);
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
	public RoundedPanel getNhanvien() {
		return nhanvien;
	}

	public RoundedPanel getKhuyenmai() {
		return khuyenmai;
	}

	public RoundedPanel getThongke() {
		return thongke;
	}

	public RoundedPanel getMonan() {
		return monan;
	}
	public CardLayout getCar() {
		return car;
	}

	public JPanel getCarchinh() {
		return carchinh;
	}

	public RoundedPanel getDangXuat() {
		return DangXuat;
	}

	public static void main(String[] args) {
		GiaoDienChinhQL ql = new GiaoDienChinhQL("Nguyễn Duy Hòa");
		new SuKienQuanLi(ql);
		ql.setVisible(true);
	}
}
