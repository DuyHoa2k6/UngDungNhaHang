package Model;

import java.sql.Timestamp;

public class LichSuMonAn {
private int IDDATBAN;
private String IDMA;
private Timestamp NGAYLUULICHSU;
private double SOLUONG;

public LichSuMonAn(int iDDATBAN, String iDMA, Timestamp nGAYLUULICHSU, double sOLUONG) {
	IDDATBAN = iDDATBAN;
	IDMA = iDMA;
	NGAYLUULICHSU = nGAYLUULICHSU;
	SOLUONG = sOLUONG;
}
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
public Timestamp getNGAYLUULICHSU() {
	return NGAYLUULICHSU;
}
public void setNGAYLUULICHSU(Timestamp nGAYLUULICHSU) {
	NGAYLUULICHSU = nGAYLUULICHSU;
}

public double getSOLUONG() {
	return SOLUONG;
}
public void setSOLUONG(double sOLUONG) {
	SOLUONG = sOLUONG;
}
public LichSuMonAn() {
}
}
