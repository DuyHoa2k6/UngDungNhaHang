package Controller;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.swing.JPanel;
import javax.swing.JScrollPane;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import Model.LichSuMonAn;
import View.GiaoDienThongKe;

public class SuKienThongKe {
    private GiaoDienThongKe thongke;
    private Dao.KetNoiMonAn KetNoiThongKe = new Dao.KetNoiMonAn();
    private Dao.KetNoiHoaDon KetNoiHoaDon = new Dao.KetNoiHoaDon();

    public SuKienThongKe(GiaoDienThongKe tk) {
        thongke = tk;
        SuKienChonThang();
        SuKienChonNam();
        double nam2025 = KetNoiHoaDon.LayTongTien("2025");
        double[] doanhThuTheoNam = {1200000, 24000000, 48000000, 70000000, nam2025};
        int[] cacNam = {2021, 2022, 2023, 2024, 2025};

        hienThiBieuDoTheoNam(doanhThuTheoNam, cacNam, thongke.panel_3);
    }

    public void SuKienChonThang() {
        thongke.chonthang.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String thang = thongke.chonthang.getSelectedItem().toString();
                String nam = thongke.nam.getSelectedItem().toString();
                List<LichSuMonAn> lsmonan = KetNoiThongKe.LayThang(thang, nam);

                Map<String, Integer> totals = new HashMap<>();
                for (LichSuMonAn ls : lsmonan) {
                    totals.merge(ls.getIDMA(), (int) ls.getSOLUONG(), Integer::sum);
                }

                List<Map.Entry<String, Integer>> top5 = totals.entrySet().stream()
                        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                        .limit(5)
                        .collect(Collectors.toList());

                thongke.model.setRowCount(0);
                for (Map.Entry<String, Integer> entry : top5) {
                    String tenmonan = KetNoiThongKe.LayTenMA(entry.getKey());
                    thongke.model.addRow(new Object[] {
                            entry.getKey(),
                            tenmonan,
                            entry.getValue()
                    });
                }
                
                String tongsoluong = String.valueOf(KetNoiThongKe.TongMonBanRa(thang, nam));
                thongke.TongSo.setText(tongsoluong);
            }
        });
    }

    public void SuKienChonNam() {
        thongke.nam.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String thang = thongke.chonthang.getSelectedItem().toString();
                String nam = thongke.nam.getSelectedItem().toString();
                List<LichSuMonAn> lsmonan = KetNoiThongKe.LayThang(thang, nam);

                // Tính tổng SOLUONG theo IDMA
                Map<String, Integer> totals = new HashMap<>();
                for (LichSuMonAn ls : lsmonan) {
                    totals.merge(ls.getIDMA(), (int) ls.getSOLUONG(), Integer::sum);
                }

                // Lấy top 5 món ăn bán chạy nhất
                List<Map.Entry<String, Integer>> top5 = totals.entrySet().stream()
                        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                        .limit(5)
                        .collect(Collectors.toList());

                // Cập nhật bảng với top 5
                thongke.model.setRowCount(0);
                for (Map.Entry<String, Integer> entry : top5) {
                    String tenmonan = KetNoiThongKe.LayTenMA(entry.getKey());
                    thongke.model.addRow(new Object[] {
                            entry.getKey(),
                            tenmonan,
                            entry.getValue()
                    });
                }

                // Cập nhật tổng số lượng
                String tongsoluong = String.valueOf(KetNoiThongKe.TongMonBanRa(thang, nam));
                thongke.TongSo.setText(tongsoluong);
            }
        });
    }

    public static void hienThiBieuDoTheoNam(double[] doanhThuTheoNam, int[] cacNam, JPanel panelHienThi) {
        // Dataset
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (int i = 0; i < doanhThuTheoNam.length; i++) {
            String nam = String.valueOf(cacNam[i]);
            dataset.addValue(doanhThuTheoNam[i], "Doanh thu", nam);
        }

        // Tạo biểu đồ
        JFreeChart chart = ChartFactory.createBarChart(
                "Tổng doanh thu theo năm",
                "Năm",
                "Doanh thu (VNĐ)",
                dataset
        );

        // Tuỳ chỉnh biểu đồ
        CategoryPlot plot = chart.getCategoryPlot();
        CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryMargin(0.4);

        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setBarPainter(new org.jfree.chart.renderer.category.StandardBarPainter());
        renderer.setShadowVisible(true);
        renderer.setMaximumBarWidth(0.15);
        renderer.setSeriesPaint(0, Color.decode("#bc4749"));

        chart.setAntiAlias(true);
        chart.getTitle().setFont(new Font("Tahamo", Font.BOLD, 16));
        chart.getCategoryPlot().getDomainAxis().setTickLabelFont(new Font("Tahamo", Font.BOLD, 12));
        chart.getCategoryPlot().getRangeAxis().setTickLabelFont(new Font("Tahamo", Font.BOLD, 12));

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(700, 500));
        JScrollPane scrollPane = new JScrollPane(chartPanel);
        scrollPane.setPreferredSize(new Dimension(560, 500));
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        panelHienThi.removeAll();
        panelHienThi.setBackground(Color.decode("#b08968"));
        panelHienThi.setLayout(new BorderLayout());
        panelHienThi.add(scrollPane, BorderLayout.CENTER);
        panelHienThi.revalidate();
        panelHienThi.repaint();
    }
}