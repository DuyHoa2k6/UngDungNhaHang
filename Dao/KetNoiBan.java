package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import Model.Ban;
import Model.DatBan;



public class KetNoiBan {

	
	// Nhập danh sách những chiếc bàn
	public List<Ban>NhapBan(String ID){
		List<Ban>ban=new ArrayList<>();
		String query="SELECT * FROM ban WHERE IDBAN LIKE?";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,"%"+ID+"%");
			ResultSet rs=st.executeQuery();
			while(rs.next()) {
				Ban tb=new Ban(rs.getString("IDBAN"),rs.getString("LOAIBAN"));
				ban.add(tb);
			}
			KetNoiDatabase.NgatKetNoi(con);
			 con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ban;
	}
	
	// Nhập dữ liệu vào bảng đặt bàn
	public void DatBan(DatBan datban) {
	    String query = "INSERT INTO datban(IDBAN, THOIGIAN,MAU,thongtin) VALUES (?, ? ,? ,?)";
	    try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, datban.getIDBAN());
	        st.setTimestamp(2, datban.getThoiGian()); 
	        st.setString(3,datban.getMau());
	        st.setString(4,datban.getThongTin());
	        st.executeUpdate();
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	// Lấy màu nền từ bảng đặt bàn
	public String LayMauNen(DatBan datban) {
        String mau = null;
        String query = "SELECT MAU FROM datban WHERE IDBAN=?";
        try {
            Connection con = KetNoiDatabase.LayKetNoi();
            PreparedStatement st = con.prepareStatement(query);
            st.setString(1, datban.getIDBAN());
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                mau = rs.getString("MAU");
            }
            KetNoiDatabase.NgatKetNoi(con);
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mau;
    }

	// Xóa Bàn Đã Đặt
	public void XoaBanDatTheoID(String IDBan) {
	    String query = "DELETE FROM datban WHERE IDBAN = ?";
	    try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, IDBan);
	        st.executeUpdate();
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	

	public int IDDATBAN(String IDBAN) {
	    int a = 0;
	    String query = "SELECT IDDATBAN FROM datban WHERE IDBAN=?";
	    try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, IDBAN);
	        ResultSet rs = st.executeQuery();
	        if (rs.next()) { 
	            a = rs.getInt("IDDATBAN");
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return a;
	}
	
	
	// Nhập những chiếc bàn gộp thành một ID duy nhất để dễ quản lý 
	
	public void NhapVaoGopBan(int IDGOPBAN,int IDDATBAN) {
		String query="INSERT INTO gopban(IDNHOMGOP,IDDATBAN) VALUES(?,?)";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setInt(1, IDGOPBAN);
	        st.setInt(2, IDDATBAN);
	        st.executeUpdate();
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	// Kiểm tra Bàn đã tông tại chưa trước khi đătj bàn
	public boolean KiemTraDsBan(List<String> IDBAN) {
		List<String> kq =new ArrayList<>();
		String query="SELECT IDBAN FROM datban";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        ResultSet rs=st.executeQuery();
	        while(rs.next()) {
	        	kq.add(rs.getString("IDBAN"));
	        	if(kq.equals(IDBAN)) {
	        		return true;
	        	}
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
    
	
	// truy vấn danh sách thông tin món ăn
	
	public String DsThongTinMonAn(DatBan db){
		String tt=null;
		String query="SELECT thongtin FROM datban WHERE IDBAN=?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1,db.getIDBAN());
	        ResultSet rs=st.executeQuery();
	        if(rs.next()) {
	        	tt=rs.getString("thongtin");
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tt;
	}
	
	// Lay ds Ban 
	public int LaySoLuongBan() {
		int dem=0;
		String query="SELECT COUNT(IDBAN) FROM ban";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        ResultSet rs=st.executeQuery();
	        while(rs.next()) {
	        	dem=rs.getInt(1); // Lay giá trị cột đầu tiên
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			
		}
		return dem;
	}
	
	public int LayDsBanDaDat() {
		int dem=0;
		String query="SELECT COUNT(IDDATBAN) FROM datban";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        ResultSet rs=st.executeQuery();
	        while(rs.next()) {
	        	dem=rs.getInt(1);
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}
	public int LayIDDatBan(String IDBAN) {
		String query="SELECT IDDATBAN FROM datban WHERE IDBAN=?";
		int iddatban=0;
		try {
			Connection con= KetNoiDatabase.LayKetNoi();
			PreparedStatement st= con.prepareStatement(query);
			st.setString(1, IDBAN);
			ResultSet rs=st.executeQuery();
			if(rs.next()) {
				iddatban = rs.getInt("IDDATBAN"); 
			}
			KetNoiDatabase.NgatKetNoi(con);
			 con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return iddatban;
	}
	
	public List<String> DsIDBAN(){
		List<String>IDBAN=new ArrayList<>();
		String query="SELECT IDBAN FROM datban";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        ResultSet rs=st.executeQuery();
	        while(rs.next()) {
	        	IDBAN.add(rs.getString("IDBAN"));
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return IDBAN;
	}
	
	public int TruyVanPhut(String IDBAN) {
		int tg = 0;
		String query="SELECT MINUTE(THOIGIAN) AS PHUT FROM datban WHERE IDBAN=? ORDER BY THOIGIAN DESC LIMIT 1";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, IDBAN);
	        ResultSet rs=st.executeQuery();
	        if(rs.next()) {
	        	tg = rs.getInt("PHUT");
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tg;
	}
	
	public int TruyVanGio(String IDBAN) {
		int tg = 0;
		String query="SELECT HOUR(THOIGIAN) AS GIAY FROM datban WHERE IDBAN=? ORDER BY THOIGIAN DESC LIMIT 1";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, IDBAN);
	        ResultSet rs=st.executeQuery();
	        if(rs.next()) {
	        	tg = rs.getInt("GIAY");
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return tg;
	}
	
	public void XoaBanDatTheoIDDATBAN(String IDBan, int iddatban) {
	    String query = "DELETE FROM datban WHERE IDDATBAN = ? AND IDBAN = ?";
	    try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setInt(1, iddatban); // đúng: IDDATBAN là tham số thứ 1
	        st.setString(2, IDBan); // đúng: IDBAN là tham số thứ 2
	        
	        int rowsAffected = st.executeUpdate(); // kiểm tra số dòng bị xóa
	        System.out.println("Số dòng đã xóa: " + rowsAffected);

	        st.close();
	        KetNoiDatabase.NgatKetNoi(con);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	public List<Ban>LayDsBan(String ID){
		List<Ban>ban=new ArrayList<>();
		String query="SELECT * FROM ban WHERE IDBAN LIKE?";
		try {
			Connection con=KetNoiDatabase.LayKetNoi();
			PreparedStatement st=con.prepareStatement(query);
			st.setString(1,ID+"%");
			ResultSet rs=st.executeQuery();
			while(rs.next()) {
				Ban tb=new Ban(rs.getString("IDBAN"),rs.getString("LOAIBAN"));
				ban.add(tb);
			}
			KetNoiDatabase.NgatKetNoi(con);
			 con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ban;
	}
}

