package View;


import Controller.SuKienDangNhap;

public class Main {

	public static void main(String[] args) {
		DangNhap dn =new  DangNhap();
		new SuKienDangNhap(dn);
		dn.setVisible(true);
	}
}
