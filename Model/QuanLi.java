package Model;

public class QuanLi {
	private String IDQL;
	private String TENQL;
	private String SDT;
	private String EMAIL;
	private String MATKHAU;
	public String getIDQL() {
		return IDQL;
	}
	public void setIDQL(String iDQL) {
		IDQL = iDQL;
	}
	public String getTENQL() {
		return TENQL;
	}
	public void setTENQL(String tENQL) {
		TENQL = tENQL;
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
	public String getMATKHAU() {
		return MATKHAU;
	}
	public void setMATKHAU(String mATKHAU) {
		MATKHAU = mATKHAU;
	}
	public QuanLi(String iDQL, String tENQL, String sDT, String eMAIL, String mATKHAU) {
		IDQL = iDQL;
		TENQL = tENQL;
		SDT = sDT;
		EMAIL = eMAIL;
		MATKHAU = mATKHAU;
	}
	public QuanLi() {
	}
}
