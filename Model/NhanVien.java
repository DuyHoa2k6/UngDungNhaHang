package Model;

public class NhanVien {
private String IDNV;
private String TENNV;
private String SDT;
private String EMAIL;
private String DIACHI;
private String HINHANH;
private String MATKHAU;
public String getIDNV() {
	return IDNV;
}
public void setIDNV(String iDNV) {
	IDNV = iDNV;
}
public String getTENNV() {
	return TENNV;
}
public void setTENNV(String tENNV) {
	TENNV = tENNV;
}
public String getSDT() {
	return SDT;
}
public void setSDT(String sDT) {
	SDT = sDT;
}
public String getEMAIL() {
	return EMAIL;
}
public void setEMAIL(String eMAIL) {
	EMAIL = eMAIL;
}
public String getDIACHI() {
	return DIACHI;
}
public void setDIACHI(String dIACHI) {
	DIACHI = dIACHI;
}
public String getHINHANH() {
	return HINHANH;
}
public void setHINHANH(String hINHANH) {
	HINHANH = hINHANH;
}
public String getMATKHAU() {
	return MATKHAU;
}
public void setMATKHAU(String mATKHAU) {
	MATKHAU = mATKHAU;
}
public NhanVien(String iDNV, String tENNV, String sDT, String eMAIL, String dIACHI, String hINHANH, String mATKHAU) {
	IDNV = iDNV;
	TENNV = tENNV;
	SDT = sDT;
	EMAIL = eMAIL;
	DIACHI = dIACHI;
	HINHANH = hINHANH;
	MATKHAU = mATKHAU;
}
public NhanVien() {

}
public NhanVien(String iDNV, String tENNV, String sDT, String eMAIL, String dIACHI, String mATKHAU) {
	IDNV = iDNV;
	TENNV = tENNV;
	SDT = sDT;
	EMAIL = eMAIL;
	DIACHI = dIACHI;
	MATKHAU = mATKHAU;
}
}
