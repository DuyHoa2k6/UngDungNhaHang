package Model;

import java.sql.Timestamp;

public class ChamCongNV {
private int IDCC;
private String IDNV;
private Timestamp TGVAO;
private Timestamp TGRA;
private int SOGIO;

public int getSOGIO() {
	return SOGIO;
}
public void setSOGIO(int sOGIO) {
	SOGIO = sOGIO;
}
public int getIDCC() {
	return IDCC;
}
public void setIDCC(int iDCC) {
	IDCC = iDCC;
}
public String getIDNV() {
	return IDNV;
}
public void setIDNV(String iDNV) {
	IDNV = iDNV;
}
public Timestamp getTGVAO() {
	return TGVAO;
}
public void setTGVAO(Timestamp tGVAO) {
	TGVAO = tGVAO;
}
public Timestamp getTGRA() {
	return TGRA;
}
public void setTGRA(Timestamp tGRA) {
	TGRA = tGRA;
}
public ChamCongNV(int iDCC, String iDNV, Timestamp tGVAO, Timestamp tGRA, int sOGIO) {
	IDCC = iDCC;
	IDNV = iDNV;
	TGVAO = tGVAO;
	TGRA = tGRA;
	SOGIO = sOGIO;
}

}
