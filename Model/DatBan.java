package Model;

import java.sql.Timestamp;

public class DatBan {
private int IDDATBAN;
private String IDBAN;
private Timestamp ThoiGian;
private String Mau;
private String ThongTin;
public DatBan(int iDDATBAN, String iDBAN,Timestamp thoigian,String mau,String Thongtin) {
	IDDATBAN = iDDATBAN;
	IDBAN = iDBAN;
	this.ThoiGian=thoigian;
	this.Mau=mau;
	this.ThongTin=Thongtin;
}

public DatBan() {
	
}

public int getIDDATBAN() {
	return IDDATBAN;
}

public void setIDDATBAN(int iDDATBAN) {
	IDDATBAN = iDDATBAN;
}

public String getIDBAN() {
	return IDBAN;
}

public void setIDBAN(String iDBAN) {
	IDBAN = iDBAN;
}

public Timestamp getThoiGian() {
	return ThoiGian;
}

public void setThoiGian(Timestamp thoiGian) {
	ThoiGian = thoiGian;
}

public String getMau() {
	return Mau;
}

public void setMau(String mau) {
	Mau = mau;
}

public String getThongTin() {
	return ThongTin;
}

public void setThongTin(String thongTin) {
	ThongTin = thongTin;
}


}
