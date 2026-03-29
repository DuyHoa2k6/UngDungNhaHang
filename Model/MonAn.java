package Model;

public class MonAn {
private String IDMA;
private String TenMonAn;
private double DonGia;
private String HinhAnh;

public String getIDMA() {
	return IDMA;
}
public void setIDMA(String iDMA) {
	IDMA = iDMA;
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
public String getHinhAnh() {
	return HinhAnh;
}
public void setHinhAnh(String hinhAnh) {
	HinhAnh = hinhAnh;
}


public MonAn(String iDMA, String tenMonAn, double donGia, String hinhAnh) {
	IDMA = iDMA;
	TenMonAn = tenMonAn;
	DonGia = donGia;
	HinhAnh = hinhAnh;

}
public MonAn() {
	
}

}
