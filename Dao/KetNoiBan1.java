package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Model.Ban;
import Model.DatBan;

public class KetNoiBan1 {
	// Lấy danh sách bàn từ cơ sở dữ liệu 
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
	
	// Lắng nghe sự kiện đặt bàn và lưu vào cơ sở dữ liệu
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
	
	// Lấy danh sách bàn đã được nhân viên đặt
	public List<DatBan> LayDsBanDaDuocDat() {
		List<DatBan> db = new ArrayList<DatBan>();
		String query="SELECT * FROM datban";
		try {
			 Connection con = KetNoiDatabase.LayKetNoi();
		        PreparedStatement st = con.prepareStatement(query);
		        ResultSet rs= st.executeQuery();
		        while(rs.next()) {
		        	DatBan datban = new DatBan(rs.getInt("IDDATBAN"),rs.getString("IDBAN"),rs.getTimestamp("THOIGIAN"),rs.getString("MAU"),rs.getString("thongtin"));
		        	db.add(datban);
		        }
		} catch (Exception e) {
			e.printStackTrace();
		}
		return db;
	}
	
	// Lấy IDBAN từ danh sách bàn thuận tiện cho viện kiểm soát thông tin đặt bàn
	public List<String> Layidban(){
		List<String> dsIDBAN = new ArrayList<>();
		String query="SELECT IDBAN FROM ban";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        ResultSet rs= st.executeQuery();
	        while(rs.next()) {
	        	dsIDBAN.add(rs.getString("IDBAN"));
	        }
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dsIDBAN;
	}
	
	// Lấy IDDATBAN từ cơ sở dữ liệu 
	public List<String> Layiddatban(){
		List<String> dsIDBAN = new ArrayList<>();
		String query="SELECT IDBAN FROM datban";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        ResultSet rs= st.executeQuery();
	        while(rs.next()) {
	        	dsIDBAN.add(rs.getString("IDBAN"));
	        }
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dsIDBAN;
	}
	
	
	public int LayIDDATBAN(String IDBAN){
		int iddatban = 0;
		String query="SELECT IDDATBAN FROM datban WHERE IDBAN=?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, IDBAN);
	        ResultSet rs = st.executeQuery();
	        if(rs.next()) {
	        	iddatban = rs.getInt("IDDATBAN");
	        }
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return iddatban;
	}
	
	// Lưu vào bản gộp bàn 
	public void LuuVaoBanGop(int idgop, int iddatban) {
		String query="INSERT INTO gopban(IDNHOMGOP,IDDATBAN) VALUES(?,?)";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setInt(1, idgop);
	        st.setInt(2,iddatban);
	        st.executeUpdate();
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void XoaBanDat(int iddatban) {
	    String query = "DELETE FROM datban WHERE IDDATBAN = ?";
	    try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setInt(1, iddatban);       
	        st.executeUpdate();  
	        st.close();
	        KetNoiDatabase.NgatKetNoi(con);
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	public void XoaBanGop(int IDNHOMGOP) {
		String query="DELETE FROM gopban WHERE IDNHOMGOP=?";
		try {
	        Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setInt(1, IDNHOMGOP);
	        st.executeUpdate();  
	        st.close();
	        KetNoiDatabase.NgatKetNoi(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public List<Integer> LayIDDATBAN(int IDNHOMGOP) {
		List<Integer> iddatban = new ArrayList<>();
		String query="SELECT IDDATBAN FROM gopban WHERE IDNHOMGOP=?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setInt(1, IDNHOMGOP);
	        ResultSet rs = st.executeQuery();
	        while(rs.next()) {
	        	iddatban.add(rs.getInt("IDDATBAN"));
	        }
	        con.close();
	        } catch (Exception e) {
			e.printStackTrace();
		}
		return iddatban;
	}
	
	public void CapNhatThongTinBan(String IDBAN,String IDBANCu) {
		String query="UPDATE datban SET IDBAN=? WHERE IDBAN LIKE ?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, IDBAN);
	        st.setString(2,IDBANCu);
	        st.executeUpdate();
	        con.close();
	        } catch (Exception e) {
			e.printStackTrace();
		}
	}
	public int LaySoLuongBan(String id) {
		int dem=0;
		String query="SELECT COUNT(IDBAN) FROM ban WHERE IDBAN LIKE ?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, "%"+id+"%");
	        ResultSet rs=st.executeQuery();
	        while(rs.next()) {
	        	dem=rs.getInt(1); // Lay giá trị cột đầu tiên
	        }
	        KetNoiDatabase.NgatKetNoi(con);
	        con.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}
	
	public int LayDsBanDaDat(String id) {
		int dem=0;
		String query="SELECT COUNT(IDBAN) FROM datban WHERE IDBAN LIKE ?";
		try {
			Connection con = KetNoiDatabase.LayKetNoi();
	        PreparedStatement st = con.prepareStatement(query);
	        st.setString(1, "%"+id+"%");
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
}
