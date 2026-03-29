package Model;

import java.sql.Date;

public class PhanCong {
private String IDNV;
private String NGAYLAM;
private String KHULAMVIEC;
private String CALAMVIEC;
public String getIDNV() {
	return IDNV;
}
public void setIDNV(String iDNV) {
	IDNV = iDNV;
}
public String getNGAYLAM() {
	return NGAYLAM;
}
public void setNGAYLAM(String nGAYLAM) {
	NGAYLAM = nGAYLAM;
}
public String getKHULAMVIEC() {
	return KHULAMVIEC;
}
public void setKHULAMVIEC(String kHULAMVIEC) {
	KHULAMVIEC = kHULAMVIEC;
}
public String getCALAMVIEC() {
	return CALAMVIEC;
}
public void setCALAMVIEC(String cALAMVIEC) {
	CALAMVIEC = cALAMVIEC;
}
public PhanCong(String iDNV, String nGAYLAM, String kHULAMVIEC, String cALAMVIEC) {
	IDNV = iDNV;
	NGAYLAM = nGAYLAM;
	KHULAMVIEC = kHULAMVIEC;
	CALAMVIEC = cALAMVIEC;
}
public PhanCong() {

}
}
