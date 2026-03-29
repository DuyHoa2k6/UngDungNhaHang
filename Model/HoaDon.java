package Model;

import java.sql.Timestamp;
public class HoaDon {
private int IDHD;
private int IDDATBAN;
private String NHANVIEN;
private double TONGTIEN;
private Timestamp NGAYLAP;
public int getIDHD() {
	return IDHD;
}
public void setIDHD(int iDHD) {
	IDHD = iDHD;
}
public int getIDDATBAN() {
	return IDDATBAN;
}
public void setIDDATBAN(int iDDATBAN) {
	IDDATBAN = iDDATBAN;
}
public String getNHANVIEN() {
	return NHANVIEN;
}
public void setNHANVIEN(String nHANVIEN) {
	NHANVIEN = nHANVIEN;
}
public double getTONGTIEN() {
	return TONGTIEN;
}
public void setTONGTIEN(double tONGTIEN) {
	TONGTIEN = tONGTIEN;
}
public Timestamp getNGAYLAP() {
	return NGAYLAP;
}
public void setNGAYLAP(Timestamp nGAYLAP) {
	NGAYLAP = nGAYLAP;
}
public HoaDon(int iDHD, int iDDATBAN, String nHANVIEN, double tONGTIEN, Timestamp nGAYLAP) {
	IDHD = iDHD;
	IDDATBAN = iDDATBAN;
	NHANVIEN = nHANVIEN;
	TONGTIEN = tONGTIEN;
	NGAYLAP = nGAYLAP;
}
public HoaDon() {
}


}
