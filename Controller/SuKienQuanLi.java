package Controller;


import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import Controller.SuKienDatBan.RoundedPanel;
import View.DangNhap;
import View.GiaoDienChinhQL;

public class SuKienQuanLi {
private GiaoDienChinhQL giaodien;

public SuKienQuanLi(GiaoDienChinhQL gd) {
	giaodien = gd;
	SuKienDangXuat();
	ChuyenTab(giaodien.getNhanvien(),"NHANVIEN");
	ChuyenTab(giaodien.getKhuyenmai(),"KHUYENMAI");
	ChuyenTab(giaodien.getThongke(),"THONGKE");
	ChuyenTab(giaodien.getMonan(),"MONAN");
}

public void ChuyenTab(RoundedPanel Giaodien,String ten) {
	Giaodien.addMouseListener(new MouseAdapter() {
		public void mouseClicked(MouseEvent e) {
			giaodien.getCar().show(giaodien.getCarchinh(), ten);
		}
	});
}

public void SuKienDangXuat() {
	giaodien.getDangXuat().addMouseListener(new MouseAdapter() {
		public void mouseClicked(MouseEvent e) {
			giaodien.setVisible(false);
			DangNhap dangnhap = new DangNhap();
			new SuKienDangNhap(dangnhap);
			dangnhap.setVisible(true);
		}
	});
}
}
