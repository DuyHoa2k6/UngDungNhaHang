package Model;

public class Ban {
	
private String IDBAN;
private String TenBan;

public Ban(String iDBAN, String tenBan) {
	this.IDBAN = iDBAN;
	this.TenBan = tenBan;
}
public Ban() {
	
}
public String getIDBAN() {
	return IDBAN;
}
public void setIDBAN(String iDBAN) {
	IDBAN = iDBAN;
}
public String getTenBan() {
	return TenBan;
}
public void setTenBan(String tenBan) {
	TenBan = tenBan;
}
}
