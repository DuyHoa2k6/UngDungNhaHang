package Controller;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import Model.Ban;
import Model.DatBan;
import View.ChuyenMonAn;
import View.GiaoDienDatBan;

public class SuKienDatBan {
private GiaoDienDatBan giaodien;
private Dao.KetNoiBan1 KetNoiBan = new Dao.KetNoiBan1();
private List<String> IDBAN = new ArrayList<String>();
private List<String> phangiao = new ArrayList<>();
private List<String> phanthua = new ArrayList<>();
private String IDBANCU;
private ChuyenMonAn chuyenmon;
String mauDuocChon = "#d6ccc2";
String mauBinhThuong = "#eae2b7";

	public SuKienDatBan(GiaoDienDatBan gd) {
		giaodien = gd;
		
		// Chuyển Tab qua lại giữa các khu
		SuKienChuyenKhu(giaodien.getKhuA(),"KHUA");
		SuKienChuyenKhu(giaodien.getKhuB(),"KHUB");
		SuKienChuyenKhu(giaodien.getKhuC(),"KHUC");
		
		// Gọi các bàn từ cơ sở dữ liệu
		KiemTraDsDatBan(KetNoiBan.Layidban(),KetNoiBan.Layiddatban());
		
		SuKienLayDsBan(giaodien.getkhuA(),KetNoiBan.LayDsBan("A"));
		SuKienLayDsBan(giaodien.getkhuB(),KetNoiBan.LayDsBan("B"));
		SuKienLayDsBan(giaodien.getkhuC(),KetNoiBan.LayDsBan("C"));
				
		SuKienDatBan();
		SuKienDatMonChoBanGop();
		SuKienChuyenBan();
		
		SuKienThongKe("A","Khu A");
		SuKienThongKe("B","Khu B");
		SuKienThongKe("C","Khu C");
	}
	
	// Sự kiện chuyển Tab khu bàn
	public void SuKienChuyenKhu(JButton Khu,String TenKhu) {
		Khu.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				giaodien.cardLayout.show(giaodien.getPanel(), TenKhu);
			}
		});
	}
	

	
	public void SuKienDatBan() {
		giaodien.getDatban().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if(IDBAN.size()>1) {
					JOptionPane.showMessageDialog(null,"Bạn muốn gộp bàn không?");
					return;
				}else if(IDBAN.size()==0){
					JOptionPane.showMessageDialog(null,"Yêu cầu chọn bàn để đặt!");
					return;
				}else {
			        DatBan db = new DatBan();
			        db.setThoiGian(new Timestamp(System.currentTimeMillis()));		        
			        db.setMau("#00b4d8");
			        db.setThongTin("C:\\java\\DACS1\\src\\hinhanh\\banbth.png");
			        db.setIDBAN(IDBAN.getFirst());
			        KetNoiBan.DatBan(db); 
			        JOptionPane.showMessageDialog(null,"Đặt bàn thành công!");
				}
				IDBAN.clear();
			    giaodien.getModel().setRowCount(0);
			    giaodien.getModel1().setRowCount(0);
			    SuKienThongKe("A","Khu A");
				SuKienThongKe("B","Khu B");
				SuKienThongKe("C","Khu C");
				HamShowDatBanLenBang();	
			}
		});
	}
	
	public void SuKienDatMonChoBanGop() {
		giaodien.getGopban().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if(IDBAN.size()<=1) {
					JOptionPane.showMessageDialog(null,"Chọn nhiều bàn hơn để gộp!");
					return;
				}else if(IDBAN.size()>1) {
					List<Integer> DsBanDat = new ArrayList<>();
					for(int i=0;i<IDBAN.size();i++) {
						  DatBan db = new DatBan();
					        db.setThoiGian(new Timestamp(System.currentTimeMillis()));		        
					        db.setMau("#00b4d8");
					        db.setThongTin("C:\\java\\DACS1\\src\\hinhanh\\table.png");
					        db.setIDBAN(IDBAN.get(i));
					        KetNoiBan.DatBan(db); 
					        DsBanDat.add(KetNoiBan.LayIDDATBAN(IDBAN.get(i)));
					}
					int IDNHOMGOP = DsBanDat.get(0);
					for(int gopban : DsBanDat) {
						KetNoiBan.LuuVaoBanGop(IDNHOMGOP, gopban);
					}
					JOptionPane.showMessageDialog(null,"Gộp bàn thành công!");
					IDBAN.clear();
					DsBanDat.clear();
					giaodien.getModel().setRowCount(0);
					giaodien.getModel1().setRowCount(0);
				    SuKienThongKe("A","Khu A");
					SuKienThongKe("B","Khu B");
					SuKienThongKe("C","Khu C");
					HamShowDatBanLenBang();
				}
				}
		});
	}
	
	public void SuKienChuyenBan() {
		giaodien.getChuyenban().addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				chuyenmon = new ChuyenMonAn(IDBANCU,SuKienDatBan.this);
				new SuKienChuyenBan(chuyenmon,giaodien,SuKienDatBan.this);
				KiemTraDsDatBan(KetNoiBan.Layidban(),KetNoiBan.Layiddatban());
				chuyenmon.setVisible(true);
			}
		});
	}
	
	
	public void KiemTraDsDatBan(List<String> dsban, List<String> dsdatban) {
	    List<String> giao = new ArrayList<>(dsban);
	    giao.retainAll(dsdatban);
	    
	    // Sử dụng HashSet để loại bỏ trùng lặp
	    phangiao.clear();
	    phanthua.clear();
	    phangiao.addAll(new HashSet<>(giao)); // Chỉ giữ các giá trị duy nhất
	    
	    for (String datban : dsban) {
	        if (phangiao.contains(datban)) {
	        } else {
	            phanthua.add(datban);
	        }
	    }
	}

	
	public void SuKienLayDsBan(JPanel panelKhu, List<Ban> dsBan) {
	    panelKhu.removeAll();

	    for (Ban ban : dsBan) {
	        String idBan = ban.getIDBAN();
	        RoundedPanel oBan = null;
            
	        // Nếu là bàn đã đặt
	        if (phangiao.contains(idBan)) {
	        	oBan = taoPanelBan(idBan, "C:\\java\\DACS1\\src\\hinhanh\\table.png", "#d6ccc2");
	        	oBan.setEnabled(true);
	        	  oBan.addMouseListener(new MouseAdapter() {
	        	        public void mouseClicked(MouseEvent e) {
	        	            IDBANCU = idBan;	        	
	        	        }
	        	    });
	        }

	        // Nếu là bàn chưa đặt (và chưa được gán oBan)
	        if (phanthua.contains(idBan)) {
	            String mau = IDBAN.contains(idBan) ? mauDuocChon : mauBinhThuong;
	            RoundedPanel oBanMoi = taoPanelBan(idBan, "C:\\java\\DACS1\\src\\hinhanh\\table.png", mau);
	      
	            oBanMoi.addMouseListener(new MouseAdapter() {
	                public void mouseClicked(MouseEvent e) {
	                	 
	                    if (IDBAN.contains(idBan)) {
	                        IDBAN.remove(idBan);
	                        oBanMoi.setCurrentColor(Color.decode(mauBinhThuong));
	                    } else {
	                        IDBAN.add(idBan);
	                        oBanMoi.setCurrentColor(Color.decode(mauDuocChon));
	                    }
	                    oBanMoi.repaint();
	                }
	            });

	            oBan = oBanMoi; // Ưu tiên bàn chưa đặt nếu có cả hai
	        }

	        if (oBan != null) {
	            panelKhu.add(oBan);
	        }
	    }

	    panelKhu.revalidate();
	    panelKhu.repaint();
	}


	 public static class RoundedPanel extends JPanel {
	        private Color currentColor;
	        private Color borderColor; 
	        private int borderThickness;
	        private String idBan;
	        public RoundedPanel(String hexColor) {
	            this.currentColor = Color.decode(hexColor);
	            setOpaque(false);
	        }

	        public void setCurrentColor(Color newColor) {
	            this.currentColor = newColor;
	            this.revalidate(); 
	            this.repaint();
	        }
	        public void setBorderColor(Color color) {
	            this.borderColor = color;
	            repaint();
	        }

	        public void setBorderThickness(int thickness) {
	            this.borderThickness = thickness;
	            repaint();
	        }
	        public void setIdBan(String idBan) {
	            this.idBan = idBan;
	        }
	        public String getIdBan() {
	            return idBan;
	        }

	        @Override
	        protected void paintComponent(Graphics g) {
	            Graphics2D g2d = (Graphics2D) g.create();
	            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	            g2d.setColor(currentColor);
	            g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
	            g2d.setColor(borderColor);
	            g2d.setStroke(new java.awt.BasicStroke(borderThickness));
	            g2d.drawRoundRect(borderThickness / 2, borderThickness / 2, 
	            		getWidth() - borderThickness, getHeight() - borderThickness, 
	                              30, 30);
	            g2d.dispose();
	            super.paintComponent(g);
	        }
	    }
	 
	 
	 public RoundedPanel taoPanelBan (String idBan, String hinhAnhPath, String mauNen) {
		    RoundedPanel KhuDeBan = new RoundedPanel(mauNen);
		    KhuDeBan.setBorderColor(Color.BLACK);
		    KhuDeBan.setBorderThickness(3);
		    KhuDeBan.setLayout(new BorderLayout());
		    KhuDeBan.setIdBan(idBan);

		    JLabel HinhAnh = new JLabel(new ImageIcon(hinhAnhPath));
		    HinhAnh.setHorizontalAlignment(SwingConstants.CENTER);

		    JLabel IDBan = new JLabel(idBan);
		    IDBan.setFont(new Font("Times New Roman", Font.BOLD, 18));
		    IDBan.setHorizontalAlignment(SwingConstants.CENTER);

		    KhuDeBan.add(HinhAnh, BorderLayout.CENTER);
		    KhuDeBan.add(IDBan, BorderLayout.SOUTH);

		    return KhuDeBan;
		}
	 
    public void SuKienThongKe(String id,String khu) {
    	int bantrong = KetNoiBan.LaySoLuongBan(id) - KetNoiBan.LayDsBanDaDat(id);
    	giaodien.getModel1().addRow(new Object[] {
    			khu,
    			bantrong,
    			KetNoiBan.LayDsBanDaDat(id)
    	});
    }

	 public void HamShowDatBanLenBang() {
	        for(DatBan db : KetNoiBan.LayDsBanDaDuocDat()) {
	        	giaodien.getModel().addRow(new Object[] {
	        			db.getIDDATBAN(),
	        			db.getIDBAN(),
	        			db.getThoiGian()
	        	});
	        }  	        
	 }

	public List<String> getPhangiao() {
		return phangiao;
	}

	public List<String> getPhanthua() {
		return phanthua;
	}	 
	 
}
