package Model;

public class GoiMonAn {
private int IDDATBAN;
private String IDMA;
private int SoLuong;
private String GhiChu;
private String TenMonAn;
private double DonGia;
private double ThanhTien;
private String TinhTrang;
private String ThongTinBep;

public int getIDDATBAN() {
	return IDDATBAN;
}
public void setIDDATBAN(int iDDATBAN) {
	IDDATBAN = iDDATBAN;
}
public String getIDMA() {
	return IDMA;
}
public void setIDMA(String iDMA) {
	IDMA = iDMA;
}
public int getSoLuong() {
	return SoLuong;
}
public void setSoLuong(int soLuong) {
	SoLuong = soLuong;
}
public String getGhiChu() {
	return GhiChu;
}
public void setGhiChu(String ghiChu) {
	GhiChu = ghiChu;
}

public String getThongTinBep() {
	return ThongTinBep;
}
public void setThongTinBep(String thongTinBep) {
	ThongTinBep = thongTinBep;
}
public String getTenMonAn() {
	return TenMonAn;
}
public void setTenMonAn(String tenMonAn) {
	TenMonAn = tenMonAn;
}
public double getDonGia() {
	return DonGia;
}
public void setDonGia(double donGia) {
	DonGia = donGia;
}

public double getThanhTien() {
	return ThanhTien;
}
public void setThanhTien(double thanhTien) {
	ThanhTien = thanhTien;
}

public String getTinhTrang() {
	return TinhTrang;
}
public void setTinhTrang(String tinhTrang) {
	TinhTrang = tinhTrang;
}
public GoiMonAn(int iDDATBAN, String iDMA, int soLuong,String ghichu,double Thanhtien) {
	IDDATBAN = iDDATBAN;
	IDMA = iDMA;
	SoLuong = soLuong;
	GhiChu=ghichu;
	ThanhTien=Thanhtien;
}
public GoiMonAn() {
	
}
public GoiMonAn(int iDDATBAN, String iDMA, int soLuong, String ghiChu,double Thanhtien, String tenMonAn, double donGia,String tinhtrang,String thongtinbep) {
	IDDATBAN = iDDATBAN;
	IDMA = iDMA;
	SoLuong = soLuong;
	GhiChu = ghiChu;
	ThanhTien=Thanhtien;
	TenMonAn = tenMonAn;
	DonGia = donGia;
	TinhTrang = tinhtrang;
	ThongTinBep = thongtinbep;
}

}
