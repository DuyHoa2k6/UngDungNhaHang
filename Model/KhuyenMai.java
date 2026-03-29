package Model;

import java.sql.Date;

public class KhuyenMai {
private String IDKM;
private String TENKM;
private double PHANTRAM;
private Date NGAYBATDAU;
private Date NGAYKETTHUC;
private String TRANGTHAI;
public String getIDKM() {
	return IDKM;
}
public void setIDKM(String iDKM) {
	IDKM = iDKM;
}

public String getTENKM() {
	return TENKM;
}
public void setTENKM(String tENKM) {
	TENKM = tENKM;
}
public double getPHANTRAM() {
	return PHANTRAM;
}
public String getTRANGTHAI() {
	return TRANGTHAI;
}
public void setTRANGTHAI(String tRANGTHAI) {
	TRANGTHAI = tRANGTHAI;
}
public void setPHANTRAM(double pHANTRAM) {
	PHANTRAM = pHANTRAM;
}
public Date getNGAYBATDAU() {
	return NGAYBATDAU;
}
public void setNGAYBATDAU(Date nGAYBATDAU) {
	NGAYBATDAU = nGAYBATDAU;
}
public Date getNGAYKETTHUC() {
	return NGAYKETTHUC;
}
public void setNGAYKETTHUC(Date nGAYKETTHUC) {
	NGAYKETTHUC = nGAYKETTHUC;
}

public KhuyenMai(String iDKM, String tENKM, double pHANTRAM, Date nGAYBATDAU, Date nGAYKETTHUC, String tRANGTHAI) {
	IDKM = iDKM;
	TENKM = tENKM;
	PHANTRAM = pHANTRAM;
	NGAYBATDAU = nGAYBATDAU;
	NGAYKETTHUC = nGAYKETTHUC;
	TRANGTHAI = tRANGTHAI;
}
public KhuyenMai() {
	
}

}
