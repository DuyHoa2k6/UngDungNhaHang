package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;

import View.DangNhap;
import View.GiaoDienChinh;
import View.GiaoDienDatMon;

public class SuKienChuyenTab {
private GiaoDienChinh GDChinh;
private DangNhap dangnhap = new DangNhap();
private Dao.KetNoiDangNhap ketnoidangnhap = new Dao.KetNoiDangNhap();
public SuKienChuyenTab(GiaoDienChinh giaodien) {
	GDChinh = giaodien;
	chuyenTab(GDChinh.getGoimon(),"DATMON");
	chuyenTab(GDChinh.getDatban(),"DATBAN");
	chuyenTab(GDChinh.getBep(),"BEP");
	chuyenTab(GDChinh.getPhanCong(),"CHAMCONG");
	GDChinh.getDangXuat().addMouseListener(new MouseAdapter() {
		public void mouseClicked(MouseEvent e) {
			GDChinh.setVisible(false);
			DangNhap dang = new DangNhap();
			dang.setVisible(true);
			new SuKienDangNhap(dang);
		}
	});
	SuKienNhanNut();
	SuKienNhanTin();
}

public void chuyenTab(JPanel pan,String Ten) {
	GDChinh.SuKienDieuHuong(new MouseAdapter() {
		public void mouseClicked (MouseEvent e) {
			GDChinh.getCar().show(GDChinh.getCarchinh(),Ten);
		}
	}, pan);
}

public void SuKienNhanNut() {
	GDChinh.getGDBep().getXacnhan().addActionListener(new ActionListener() {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			GiaoDienDatMon datmon = new GiaoDienDatMon();
			GDChinh.setDatMon(datmon);
			new SuKienChuyenTab(GDChinh);
		}
	});
}

public void SuKienNhanTin() {
	GDChinh.getTinnhan().addMouseListener(new MouseAdapter() {
		public void mouseClicked(MouseEvent e) {
			new ClientNhanVien(ketnoidangnhap.TruyVanTenNV(GDChinh.getDangnhap()).getTENNV(),"C:\\\\java\\\\hinhanh\\\\man.png");
			new SeverNhanVien().startServer();
		}
	});
}
}
