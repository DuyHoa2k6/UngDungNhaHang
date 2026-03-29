package Controller;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractCellEditor;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellEditor;

import Dao.KetNoiMonAn;
import Model.GoiMonAn;
import Model.HoaDon;
import Model.LichSuMonAn;
import Model.MonAn;
import View.GiaoDienBep;
import View.GiaoDienDatMon;
import View.XuatHoaDonPDF;

public class SuKienDatMon {
private Dao.KetNoiMonAn DatMonAn=new KetNoiMonAn();
private Dao.KetNoiBan KetNoiBan = new Dao.KetNoiBan();
private Dao.KetNoiBan1 KetNoiBan1 = new Dao.KetNoiBan1();
private Dao.KetNoiHoaDon HoaDon = new Dao.KetNoiHoaDon();

private GiaoDienDatMon viewDatMon;
private String LayID;
private JPanel Mon;
private int LayIDDATBAN;
private String LayIDBAN;
private GoiMonAn GoiMon=new GoiMonAn();
private String TenNV;
private HoaDon hoadon;

public SuKienDatMon(GiaoDienDatMon view,String tenNV) {
	this.viewDatMon=view;
    this.TenNV = tenNV;
	  
	// su kien tim kiem 
	viewDatMon.addActionListenerSearch(new DocumentListener() {
		
		@Override
		public void removeUpdate(DocumentEvent e) {
			// TODO Auto-generated method stub
			TimKiemKetQuaMonAn(Mon,LayID);
		
			}
		
		@Override
		public void insertUpdate(DocumentEvent e) {
			// TODO Auto-generated method stub
			TimKiemKetQuaMonAn(Mon,LayID);

		}
		
		@Override
		public void changedUpdate(DocumentEvent e) {
			// TODO Auto-generated method stub
			TimKiemKetQuaMonAn(Mon,LayID);
		}
	});	

	
	khoiTaoDanhMucMon("AB", viewDatMon.getdoan(), viewDatMon.getDoAn(), "DA");
	khoiTaoDanhMucMon("AC", viewDatMon.getbestseller(), viewDatMon.getBestSeller(), "BSL");
	khoiTaoDanhMucMon("AD", viewDatMon.gettrangmieng(), viewDatMon.getTrangMieng(), "TM");
	khoiTaoDanhMucMon("AE", viewDatMon.getdouong(), viewDatMon.getThucUong(), "TU");
	SuKienLayThongTinCuaBep();
    viewDatMon.LayLuaChon(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// Lấy IDBan từ JComboBox
				viewDatMon.setLuaChonMonAn((String) viewDatMon.getLuaChon().getSelectedItem());	
				// Lấy IDBan từ đó truy vấn ra IDDATBAN
				viewDatMon.setIddatban(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()));
				// Lấy IDDATBan để tìm ra món ăn mà bàn đó đặt 
				LayIDDATBAN = DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem());
				LayIDBAN = (String) viewDatMon.getLuaChon().getSelectedItem();
				// show dữ liệu món ăn của bàn đó 
				String TongTien = String.valueOf(DatMonAn.TongTien(LayIDDATBAN));
				ShowDataTable(DatMonAn.LayDSMonAnDaGoi(viewDatMon.getIdddatban()),TongTien);
				
				viewDatMon.getTienKhachTra().setText("");
				viewDatMon.getTienThua().setText("");
				
				resetTrangThaiNutDatMon();
				
			}
		});
    
    viewDatMon.SuKienThanhToan(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {

            // ✅ Kiểm tra các món ăn đã được xác nhận hết chưa
            JTable table = viewDatMon.table;
            int rowCount = table.getRowCount();
            boolean chuaXacNhan = false;

            for (int i = 0; i < rowCount; i++) {
                String trangThai = table.getValueAt(i, 5).toString(); 
                if (!trangThai.equalsIgnoreCase("Đã xác nhận")) {
                    chuaXacNhan = true;
                    break;
                }
            }

            if (chuaXacNhan) {
                JOptionPane.showMessageDialog(null, "Không thể thanh toán! Một số món chưa được xác nhận (chưa nấu xong).");
                return;
            }

            // ✅ Nếu tất cả món đã xác nhận, tiếp tục xử lý thanh toán
            String Tien = String.valueOf(DatMonAn.TongTien(LayIDDATBAN));
            viewDatMon.getTongTien().setText(Tien);
            LuuVaoHoaDon(LayIDDATBAN, TenNV, DatMonAn.TongTien(LayIDDATBAN));

            try {
                double tienKhachTra = Double.parseDouble(viewDatMon.getTienKhachTra().getText());
                double tongTien = DatMonAn.TongTien(LayIDDATBAN);
                double tienThua = tienKhachTra - tongTien;

                if (tienThua < 0) {
                    JOptionPane.showMessageDialog(null, "Yêu cầu khách trả đủ tiền!");
                } else {
                    viewDatMon.getTienThua().setText(String.valueOf(tienThua));
                    JOptionPane.showMessageDialog(null, "Thanh Toán Thành Công");
                    
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Vui lòng nhập số tiền khách trả hợp lệ!");
            }
        
        }
    });

    
    viewDatMon.model.addTableModelListener(new TableModelListener() {
        @Override
        public void tableChanged(TableModelEvent e) {
            int row = e.getFirstRow();
            int column = e.getColumn();

            if (column == 3) { // Cột số lượng
                try {
                    int soLuong = Integer.parseInt(viewDatMon.model.getValueAt(row, column).toString());
                    String idma = viewDatMon.model.getValueAt(row, 0).toString(); // Mã món ăn ở cột 0
                    MonAn mon = DatMonAn.LayThongTinMonAn(idma);
                    double giaGoc = mon.getDonGia();
                    double thanhTien = giaGoc * soLuong;
                    viewDatMon.model.setValueAt(thanhTien, row, 2); // Cột 2 là thành tiền
                    DatMonAn.CapNhatTienVaSoLuong(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()), idma,thanhTien,soLuong);
                    DatMonAn.CapNhatLichSu(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()), idma, soLuong);              
                    double tongtien = 0;
                    for (int row1 = 0; row1 < viewDatMon.model.getRowCount(); row1++) {
                        Object obj = viewDatMon.model.getValueAt(row1, 2);
                        if (obj != null) {
                            String str = obj.toString().trim();
                            if (!str.isEmpty()) {                          
                                   tongtien += Double.parseDouble(str);
                                   
                            }
                        }
                    }

                    String tt = String.valueOf(tongtien);
                    viewDatMon.getTongTien().setText(tt);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
    });

    viewDatMon.XuatHoaDon(new MouseAdapter() {
    	public void mouseClicked (MouseEvent e) {   		
    		new XuatHoaDonPDF(viewDatMon,hoadon);
    		 XoaMonAnVaBanAn(LayIDDATBAN);
    		 // Reset lại danh sách bàn
            viewDatMon.getLuaChon().removeAllItems();
            for (String id : KetNoiBan.DsIDBAN()) {
                viewDatMon.getLuaChon().addItem(id);
            }
    	}
	});
    
   
    
    viewDatMon.table.getColumnModel().getColumn(3).setCellEditor(new SpinnerEditor());
}


	private void khoiTaoDanhMucMon(String idLoaiMon, JPanel panelHienThi, JButton nutChon, String cardName) {
	    List<MonAn> danhSachMon = DatMonAn.layDsMonAn(idLoaiMon);
	    HienThiMon(danhSachMon, panelHienThi);
	    panelHienThi.repaint();
	    panelHienThi.revalidate();

	    nutChon.addActionListener(e -> {
	        viewDatMon.car.show(viewDatMon.Pan, cardName);
	        LayID = idLoaiMon;
	        Mon = panelHienThi;
	    });
	}
	  public void DatMon(String hinhanh,String TenMon,RoudedPanel pan,MonAn mon) {
		     ImageIcon icon1 = new ImageIcon(hinhanh);
		     Image hinh = icon1.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
	    	 JLabel monan = new JLabel(new ImageIcon(hinh));  	 
	         monan.setAlignmentX(Component.CENTER_ALIGNMENT);        
	         JButton ma=new JButton("Đặt Món");
	         ma.setFont(new Font("Times New Roman",Font.BOLD,15));
	         ma.setBackground(Color.decode("#f0ead2"));
			 ma.setAlignmentX(Component.CENTER_ALIGNMENT);
			 ma.setActionCommand("Đặt Món");  
			 MonAn Mon = DatMonAn.LayThongTinMonAn(mon.getIDMA());
			 
					ma.addActionListener(e->{				
					switch(ma.getActionCommand()) {
					case "Đặt Món" :
						    ma.setText("Hủy Món");
		                    ma.setActionCommand("Hủy Món");           
		                    ma.setBackground(Color.decode("#ffba08"));
		                    viewDatMon.table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
		                    	 public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
		                    	            boolean hasFocus, int row, int column) {
		                    	        JLabel label = new JLabel();
		                                
		                    	        if (value instanceof ImageIcon) {
		                    	            label.setIcon((ImageIcon) value);
		                    	            
		                    	        }
		                    	        label.setHorizontalAlignment(JLabel.CENTER);               	        
		                    	        return label;
		                    	    }
		                    });
		                    boolean daTonTai = false;
		                    for (int i = 0; i < viewDatMon.model.getRowCount(); i++) {
		                        String id = viewDatMon.model.getValueAt(i, 0).toString();
		                        if (id.equals(mon.getIDMA())) {
		                            daTonTai = true;
		                            break;
		                        }
		                    }
		                    // Nguyên nhân mà điều kiện này không hoạt động được
		                    ImageIcon icon= new ImageIcon("C:\\java\\DACS1\\src\\hinhanh\\ghichu.png");
		                     if(!daTonTai) {
		                        viewDatMon.model.addRow(new Object[]{
		                            mon.getIDMA(),
		                            mon.getTenMonAn(),
		                            mon.getDonGia(),
		                            1,
		                            icon,
		                            "Chưa xác nhận"
		                            });}
		                       GoiMonChoBanGop(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()));
		                       tinhtongtien();
		                       
		                       LichSuMonAn lsma = new LichSuMonAn();
		                       lsma.setIDDATBAN(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()));
		                       lsma.setIDMA(mon.getIDMA());
		                       Timestamp ngaygio = new Timestamp(System.currentTimeMillis());
		                       lsma.setNGAYLUULICHSU(ngaygio); 
		                       double soluong = DatMonAn.LaySoluong(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()),mon.getIDMA());
		                       lsma.setSOLUONG(soluong);
		                       DatMonAn.LuuLichSuMonAn(lsma);  
		                       
		                       //LuuVaoHoaDon(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()));
		                    break;
					case "Hủy Món":
						 ma.setText("Đặt Món");
						 ma.setBackground(Color.decode("#f0ead2"));
						 ma.setActionCommand("Đặt Món");
						 
						 for (int i = 0; i < viewDatMon.model.getRowCount(); i++) {
				                String id = viewDatMon.model.getValueAt(i, 0).toString();
				                if (id.equals(Mon.getIDMA())) {
				                	DatMonAn.XoaMonTheoID(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()), id);
				                   viewDatMon.model.removeRow(i);
				                   break;
				                }
						 }
						 tinhtongtien();
						 DatMonAn.XoaBangLsMonAn(DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem()));
						break;
					}
				});
			
					JLabel Gia = new JLabel(TenMon);
		            Gia.setFont(new Font("Times New Roman", Font.BOLD, 20));
		            Gia.setAlignmentX(Component.CENTER_ALIGNMENT);
		            Gia.setForeground(Color.BLACK);
		            
		            pan.add(Box.createVerticalStrut(5)); 
		            pan.add(Gia);
		            pan.add(Box.createVerticalStrut(5)); 
		            pan.add(monan);
		            pan.add(Box.createVerticalStrut(10));
		            pan.add(ma);
		            
	    }
	    
	    public void tinhtongtien() {
	    	 double gia1=0;
			 for (int i = 0; i < viewDatMon.model.getRowCount(); i++) {
	             Object value = viewDatMon.model.getValueAt(i, 2);
	             if (value instanceof Number) {
	                 gia1 += ((Number) value).doubleValue(); 
	             } else if (value instanceof String) {       
	                     gia1 += Double.parseDouble(((String) value).replace(",", "").replace(".", ""));
	             }
	         }
	         String tien = String.valueOf(gia1);
	         viewDatMon.getTongTien().setText(tien);
	    }
	    
	        public void TimKiemKetQuaMonAn(JPanel pan,String id) {
		      JTextField layTenMon=viewDatMon.getTimKiem();
		      String tenMonAn=layTenMon.getText().trim();
		      if (tenMonAn.isEmpty()) {
		    	    pan.removeAll();
		    	    pan.setLayout(new GridLayout(3, 3, 5, 5));
		    	    List<MonAn> ds = DatMonAn.layDsMonAn(id);
		    	    HienThiMon(ds,pan);                    
		    	    pan.revalidate();
		    	    pan.repaint();
		    	    return;
		    	}

		      List<MonAn> dsMon=DatMonAn.timKiem(tenMonAn);    
				for(MonAn ma :dsMon) {			
					pan.removeAll();
					RoudedPanel panel=new RoudedPanel("#d5bdaf");
					pan.setLayout(null);
					panel.setBounds(10,0,200,250);
		
				    DatMon(ma.getHinhAnh(),ma.getTenMonAn(),panel,ma);
					pan.add(panel);
					pan.revalidate();
	              pan.repaint();
				}
			}
	        
	        public void resetTrangThaiNutDatMon() {
	            List<JPanel> danhSachPanelMon = List.of(viewDatMon.getdoan(), viewDatMon.getbestseller(), viewDatMon.gettrangmieng(), viewDatMon.getdouong());

	            for (JPanel panel : danhSachPanelMon) {
	                for (Component comp : panel.getComponents()) {
	                    if (comp instanceof RoudedPanel) {
	                        RoudedPanel rp = (RoudedPanel) comp;
	                        for (Component subComp : rp.getComponents()) {
	                            if (subComp instanceof JButton) {
	                                JButton button = (JButton) subComp;
	                                
	                                // ✅ Reset trạng thái
	                                button.setText("Đặt Món");
	                                button.setBackground(Color.decode("#f0ead2")); // hoặc màu mặc định
	                                button.setActionCommand("Đặt Món");
	                            }
	                        }
	                    }
	                }
	            }
	        }

	
	        public void HienThiMon(List<MonAn> DatMon, JPanel panel) {
	            for (MonAn mon : DatMon) {
	                String Ten = mon.getTenMonAn();
	                String hinhanh = mon.getHinhAnh();
	                RoudedPanel pan = new RoudedPanel("#eae2b7");
	                pan.setBorderColor(Color.BLACK);
	    		    pan.setBorderThickness(3);
	                pan.setLayout(new BoxLayout(pan, BoxLayout.Y_AXIS));
	                DatMon(hinhanh,Ten,pan,mon);
	                panel.add(pan);
	            }
	        }
	        
	        
	        
	   	 public static class RoudedPanel extends JPanel {
		        private Color currentColor;
		        private Color borderColor; 
		        private int borderThickness;
		        private String idBan;
		        public RoudedPanel(String hexColor) {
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

	         
	        class SpinnerEditor extends AbstractCellEditor implements TableCellEditor {
	            private final JSpinner spinner;
	            
	            
	            public SpinnerEditor() {
	                spinner = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1)); // min=1, max=10
	                
	            }

	            @Override
	            public Object getCellEditorValue() {
	            	return spinner.getValue();
	            }

	            @Override
	            public Component getTableCellEditorComponent(JTable table, Object value,
	                                                         boolean isSelected, int row, int column) {
	                if (value == null) {
	                    spinner.setValue(1);
	                } else {
	                    spinner.setValue(value); 
	                }
	                return spinner;
	            }

	        }

	        public void ThanhToanMonAn(int LayIDBAN) {      
	            for (int row = 0; row < viewDatMon.table.getRowCount(); row++) {
	                GoiMon.setIDDATBAN(LayIDBAN);
	                
	                Object giatri = viewDatMon.table.getValueAt(row, 0);  // Cột 0: ID món ăn
	                Object soluong = viewDatMon.table.getValueAt(row, 3); // Cột 3: Số lượng món
	                
	                if (giatri != null && soluong != null) {
	                    try {
	                        String IDMA = (String) giatri;
	                        int Soluong = Integer.parseInt(soluong.toString());

	                        System.out.println(Soluong);

	                            GoiMon.setIDMA(IDMA);
	                            GoiMon.setSoLuong(Soluong);
	                            GoiMon.setGhiChu("Ít Cay");
	                           GoiMon.setThanhTien(DatMonAn.LayDonGiaTuMonAn(IDMA));
	                            DatMonAn.DatMonAn(GoiMon); // Thêm món vào cơ sở dữ liệu
	                    } catch (Exception ex) {
	                        ex.printStackTrace();
	                    }
	                }
	            }
	        } 
	        
	        public void ShowDataTable(List<GoiMonAn> GoiMon,String TongTien) {
	        	viewDatMon.model.setRowCount(0);
	            
	        	ImageIcon icon = new ImageIcon("C:\\java\\DACS1\\src\\hinhanh\\ghichu.png");
	        	for (GoiMonAn gm : GoiMon) {
	        	    viewDatMon.model.addRow(new Object[]{
	        	        gm.getIDMA(),
	        	        gm.getTenMonAn(),
	        	        gm.getThanhTien(),
	        	        gm.getSoLuong(),
	        	        icon,
	        	        gm.getTinhTrang()
	        	    });
	        	}
	        	viewDatMon.getTongTien().setText(TongTien);

	        	// 4. Gán renderer cho cột chứa icon
	        	viewDatMon.table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
	        	    @Override
	        	    public void setValue(Object value) {
	        	        if (value instanceof Icon) {
	        	            setIcon((Icon) value);
	        	        } else {
	        	            super.setValue(value);
	        	        }
	        	    }
	        	});

	        }
	        public void GoiMonChoBanGop(int IDDATBAN) {
	        	if(DatMonAn.KiemTraID(IDDATBAN) && viewDatMon.model.getValueAt(0,1)!="") {	
	        	 ThanhToanMonAn(DatMonAn.LayIDNHOMGOP(IDDATBAN));
	        	  System.out.println(DatMonAn.LayIDNHOMGOP(IDDATBAN));
	        	}else {
	        		ThanhToanMonAn(KetNoiBan.LayIDDatBan(viewDatMon.getLuaChonMonAn()));
	        		System.out.println(KetNoiBan.LayIDDatBan(viewDatMon.getLuaChonMonAn()));
	        	}
	        }
     
	        public void LuuVaoHoaDon(int IDDATBAN,String IDNV,double Tongtien) {
	        	hoadon = new HoaDon();
	        	hoadon.setIDDATBAN(IDDATBAN);
	        	hoadon.setNHANVIEN(IDNV);
	        	hoadon.setTONGTIEN(Tongtien);
	        	Timestamp now = new Timestamp(System.currentTimeMillis());
	        	hoadon.setNGAYLAP(now);
	        	HoaDon.LuuVaoBangHoaDon(hoadon);
	        }
	        
	        public void XoaMonAnVaBanAn(int IDDATBAN) {
	            if (DatMonAn.KiemTraID(IDDATBAN)) {
	                List<Integer> danhSachIDDATBAN = KetNoiBan1.LayIDDATBAN(IDDATBAN); 
	                KetNoiBan1.XoaBanGop(IDDATBAN);
	                DatMonAn.XoaDsMonAn(IDDATBAN);
	                for (int i = 0; i < danhSachIDDATBAN.size(); i++) {
	                    KetNoiBan1.XoaBanDat(danhSachIDDATBAN.get(i));
	                }
	            } else {
	            	DatMonAn.XoaDsMonAn(IDDATBAN);
	                KetNoiBan1.XoaBanDat(IDDATBAN);
	            }
	        }
	        
	        
	        public void SuKienLayThongTinCuaBep() {
	        	viewDatMon.getTable().getSelectionModel().addListSelectionListener(event ->{
	        		if(!event.getValueIsAdjusting() && viewDatMon.getTable().getSelectedRow() != -1) {
	        			int bien = viewDatMon.getTable().getSelectedRow();
	        			if(bien != -1) {
	        				String IDMA = String.valueOf(viewDatMon.getTable().getValueAt(bien, 0));
	        				int iddatban = DatMonAn.TruyCapIDDATBANMoi((String) viewDatMon.getLuaChon().getSelectedItem());
	        				String thongtin = DatMonAn.ThongTinBep(iddatban, IDMA);
	        				viewDatMon.getNhanthongtinbep().setText(thongtin);
	        			}
	        		}
	        	});
	        }

}
