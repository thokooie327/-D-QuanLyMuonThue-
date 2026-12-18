
package com.campus.quanlymuonthue.view;

import com.campus.quanlymuonthue.dao.DanhMucDAO;
import com.campus.quanlymuonthue.dao.DoDungDAO;
import com.campus.quanlymuonthue.model.DanhMuc;
import com.campus.quanlymuonthue.model.DoDung;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DoDungFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(DoDungFrame.class.getName());

    private static final Color CREAM_BG = new Color(247, 248, 245);
    private static final Color TEXT_DARK = new Color(23, 43, 34);

    private final DoDungDAO doDungDAO = new DoDungDAO();
    private final DanhMucDAO danhMucDAO = new DanhMucDAO();
    private final int maNguoiDung;
    private List<DoDung> danhSachHienTai = new ArrayList<>();

    public DoDungFrame() {
        this(1); // Đổi thành ma_nd có thật trong bảng nguoi_dung khi test
    }

    public DoDungFrame(int maNguoiDung) {
        this.maNguoiDung = maNguoiDung;
        initComponents();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        apDungMauVaFont();
        cauHinhBang();
        ganSuKienBoSung();
        taiDuLieu();
    }

    private void apDungMauVaFont() {
        Font sansBase = new Font("SansSerif", Font.PLAIN, 13);
        Font sansBold = new Font("SansSerif", Font.BOLD, 13);

        getContentPane().setBackground(CREAM_BG);
        pnlNoiDung.setBackground(CREAM_BG);
        jLabel1.setFont(new Font("SansSerif", Font.BOLD, 28));
        jLabel1.setForeground(CREAM_BG);

        txtTimKiem.setFont(sansBase);
        txtTimKiem.setForeground(TEXT_DARK);
        txtTimKiem.setBackground(Color.WHITE);

        for (JButton btn : new JButton[]{btnTimKiem, btnThem, btnSua, btnChiTiet, btnAn}) {
            btn.setFont(sansBold);
            btn.setFocusPainted(false);
        }

        jTable1.setFont(sansBase);
        jTable1.setForeground(TEXT_DARK);
        jTable1.setBackground(Color.WHITE);
        jTable1.setRowHeight(26);
        jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void cauHinhBang() {
        jTable1.setModel(new DefaultTableModel(
                new Object[]{"Mã Đồ Dùng", "Tên Đồ Dùng", "Hình Thức", "Giá Thuê", "Trạng Thái"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
    }

    private void ganSuKienBoSung() {
        btnTimKiem.addActionListener(evt -> taiDuLieu());
        btnThem.addActionListener(evt -> xuLyThem());
    }

    private void taiDuLieu() {
        String tuKhoa = txtTimKiem.getText().trim();
        setControlsEnabled(false);

        new SwingWorker<List<DoDung>, Void>() {
            @Override
            protected List<DoDung> doInBackground() throws SQLException {
                return doDungDAO.timKiemVaLoc(tuKhoa, 0, "TAT_CA", null, false);
            }

            @Override
            protected void done() {
                try {
                    danhSachHienTai = get();
                    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                    model.setRowCount(0);
                    for (DoDung dd : danhSachHienTai) {
                        model.addRow(new Object[]{
                                dd.getMaDd(),
                                dd.getTenDoDung(),
                                dd.getHinhThuc(),
                                dd.getGiaThue(),
                                dd.getTrangThai()
                        });
                    }
                } catch (Exception ex) {
                    hienThiLoi("Lỗi tải danh sách đồ dùng", ex);
                } finally {
                    setControlsEnabled(true);
                }
            }
        }.execute();
    }

    private DoDung layDoDungDangChon() {
        int row = jTable1.getSelectedRow();
        if (row < 0 || row >= danhSachHienTai.size()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn một đồ dùng trong bảng.");
            return null;
        }
        return danhSachHienTai.get(row);
    }

    private void xuLyThem() {
        try {
            List<DanhMuc> dsDm = danhMucDAO.layTatCa();
            if (dsDm.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Chưa có danh mục nào trong cơ sở dữ liệu.");
                return;
            }

            JComboBox<DanhMuc> cboDm = new JComboBox<>(dsDm.toArray(new DanhMuc[0]));
            JTextField txtTen = new JTextField();
            JTextArea txtMoTa = new JTextArea(3, 22);
            JTextField txtAnh = new JTextField();
            JComboBox<String> cboHt = new JComboBox<>(new String[]{"CHO_MUON", "CHO_THUE"});
            JTextField txtGia = new JTextField("0");

            Object[] fields = {
                    "Danh mục:", cboDm,
                    "Tên đồ dùng:", txtTen,
                    "Mô tả:", new JScrollPane(txtMoTa),
                    "Hình ảnh:", txtAnh,
                    "Hình thức:", cboHt,
                    "Giá thuê:", txtGia
            };

            int ok = JOptionPane.showConfirmDialog(this, fields, "Thêm đồ dùng", JOptionPane.OK_CANCEL_OPTION);
            if (ok != JOptionPane.OK_OPTION) return;

            String ten = txtTen.getText().trim();
            if (ten.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tên đồ dùng không được để trống.");
                return;
            }

            String hinhThuc = (String) cboHt.getSelectedItem();
            double gia = Double.parseDouble(txtGia.getText().trim());
            if (gia < 0 || ("CHO_THUE".equals(hinhThuc) && gia == 0)) {
                JOptionPane.showMessageDialog(this, "Giá thuê không hợp lệ (CHO_THUE cần > 0).");
                return;
            }

            DoDung dd = new DoDung();
            dd.setMaChuSoHuu(maNguoiDung);
            dd.setMaDm(((DanhMuc) cboDm.getSelectedItem()).getMaDm());
            dd.setTenDoDung(ten);
            dd.setMoTa(txtMoTa.getText().trim());
            dd.setHinhAnh(txtAnh.getText().trim());
            dd.setHinhThuc(hinhThuc);
            dd.setGiaThue(gia);
            dd.setTrangThai("SAN_SANG");

            if (doDungDAO.themDoDung(dd)) {
                JOptionPane.showMessageDialog(this, "Đã thêm đồ dùng.");
                taiDuLieu();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Giá thuê phải là số hợp lệ.");
        } catch (SQLException ex) {
            hienThiLoi("Lỗi thêm đồ dùng", ex);
        }
    }

    private void setControlsEnabled(boolean enabled) {
        btnTimKiem.setEnabled(enabled);
        btnThem.setEnabled(enabled);
        btnSua.setEnabled(enabled);
        btnChiTiet.setEnabled(enabled);
        btnAn.setEnabled(enabled);
    }

    private void hienThiLoi(String title, Exception ex) {
        Throwable cause = ex.getCause() != null ? ex.getCause() : ex;
        JOptionPane.showMessageDialog(
                this,
                title + "\n" + cause.getMessage(),
                "Lỗi",
                JOptionPane.ERROR_MESSAGE
        );
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pnlNoiDung = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnThem = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        btnChiTiet = new javax.swing.JButton();
        btnAn = new javax.swing.JButton();
        btnTimKiem = new javax.swing.JButton();
        txtTimKiem = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("QUẢN LÝ ĐỒ DÙNG");

        pnlHeader.setBackground(new java.awt.Color(36, 92, 69));

        jLabel1.setFont(new java.awt.Font("Sans Serif Collection", 1, 30)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(247, 248, 245));
        jLabel1.setText("QUẢN LÝ ĐỒ DÙNG");

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(177, 177, 177)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã Đồ Dùng", "Tên Đồ Dùng", "Hình Thức", "Giá Thuê ", "Trạng Thái"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        btnThem.setBackground(new java.awt.Color(36, 92, 69));
        btnThem.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnThem.setForeground(new java.awt.Color(247, 248, 245));
        btnThem.setText("Thêm");

        btnSua.setBackground(new java.awt.Color(36, 92, 69));
        btnSua.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSua.setForeground(new java.awt.Color(247, 248, 245));
        btnSua.setText("Sửa");
        btnSua.addActionListener(this::btnSuaActionPerformed);

        btnChiTiet.setBackground(new java.awt.Color(36, 92, 69));
        btnChiTiet.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnChiTiet.setForeground(new java.awt.Color(247, 248, 245));
        btnChiTiet.setText("Chi tiết");
        btnChiTiet.addActionListener(this::btnChiTietActionPerformed);

        btnAn.setBackground(new java.awt.Color(36, 92, 69));
        btnAn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAn.setForeground(new java.awt.Color(247, 248, 245));
        btnAn.setText("Ẩn");
        btnAn.addActionListener(this::btnAnActionPerformed);

        btnTimKiem.setBackground(new java.awt.Color(36, 92, 69));
        btnTimKiem.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnTimKiem.setForeground(new java.awt.Color(247, 248, 245));
        btnTimKiem.setText("Tìm kiếm");

        txtTimKiem.addActionListener(this::txtTimKiemActionPerformed);

        javax.swing.GroupLayout pnlNoiDungLayout = new javax.swing.GroupLayout(pnlNoiDung);
        pnlNoiDung.setLayout(pnlNoiDungLayout);
        pnlNoiDungLayout.setHorizontalGroup(
            pnlNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNoiDungLayout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(btnThem)
                .addGap(96, 96, 96)
                .addComponent(btnSua)
                .addGap(109, 109, 109)
                .addComponent(btnChiTiet)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAn)
                .addGap(60, 60, 60))
            .addGroup(pnlNoiDungLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(pnlNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlNoiDungLayout.createSequentialGroup()
                        .addComponent(txtTimKiem)
                        .addGap(18, 18, 18)
                        .addComponent(btnTimKiem)
                        .addGap(33, 33, 33))
                    .addGroup(pnlNoiDungLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 646, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(25, Short.MAX_VALUE))))
        );
        pnlNoiDungLayout.setVerticalGroup(
            pnlNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNoiDungLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTimKiem)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlNoiDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnThem)
                    .addComponent(btnSua)
                    .addComponent(btnChiTiet)
                    .addComponent(btnAn))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlNoiDung, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pnlNoiDung, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimKiemActionPerformed
       taiDuLieu();
    }//GEN-LAST:event_txtTimKiemActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        DoDung dd = layDoDungDangChon();
      if (dd == null) return;
         try {
        List<DanhMuc> dsDm = danhMucDAO.layTatCa();
         JComboBox<DanhMuc> cboDm = new JComboBox<>(dsDm.toArray(new DanhMuc[0]));
         JTextField txtTen = new JTextField(dd.getTenDoDung());
            JTextArea txtMoTa = new JTextArea(dd.getMoTa(), 3, 22);
          JTextField txtAnh = new JTextField(dd.getHinhAnh());
          JComboBox<String> cboHt = new JComboBox<>(new String[]{"CHO_MUON", "CHO_THUE"});
         JTextField txtGia = new JTextField(String.valueOf(dd.getGiaThue()));
         JComboBox<String> cboTt = new JComboBox<>(new String[]{"SAN_SANG", "DANG_GIAO_DICH", "DA_AN"});

         cboHt.setSelectedItem(dd.getHinhThuc());
          cboTt.setSelectedItem(dd.getTrangThai());
          for (int i = 0; i < dsDm.size(); i++) {
            if (dsDm.get(i).getMaDm() == dd.getMaDm()) {
                 cboDm.setSelectedIndex(i);
                 break;
             }
         }
            Object[] fields = {
                 "Danh mục:", cboDm,
                 "Tên đồ dùng:", txtTen,
                "Mô tả:", new JScrollPane(txtMoTa),
                "Hình ảnh:", txtAnh,
                 "Hình thức:", cboHt,
                "Giá thuê:", txtGia,
                 "Trạng thái:", cboTt
       };
       int ok = JOptionPane.showConfirmDialog(this, fields, "Sửa đồ dùng", JOptionPane.OK_CANCEL_OPTION);
         if (ok != JOptionPane.OK_OPTION) return;
         String ten = txtTen.getText().trim();
          if (ten.isEmpty()) {
              JOptionPane.showMessageDialog(this, "Tên đồ dùng không được để trống.");
             return;
           }

          String hinhThuc = (String) cboHt.getSelectedItem();
        double gia = Double.parseDouble(txtGia.getText().trim());
         if (gia < 0 || ("CHO_THUE".equals(hinhThuc) && gia == 0)) {
            JOptionPane.showMessageDialog(this, "Giá thuê không hợp lệ (CHO_THUE cần > 0).");
          return;
      }
       dd.setMaDm(((DanhMuc) cboDm.getSelectedItem()).getMaDm());
       dd.setTenDoDung(ten);
       dd.setMoTa(txtMoTa.getText().trim());
       dd.setHinhAnh(txtAnh.getText().trim());
       dd.setHinhThuc(hinhThuc);
       dd.setGiaThue(gia);
       dd.setTrangThai((String) cboTt.getSelectedItem());
       if (doDungDAO.capNhatDoDung(dd)) {
              JOptionPane.showMessageDialog(this, "Đã cập nhật đồ dùng.");
             taiDuLieu();
         }
    } catch (NumberFormatException ex) {
         JOptionPane.showMessageDialog(this, "Giá thuê phải là số hợp lệ.");
     } catch (SQLException ex) {
           hienThiLoi("Lỗi cập nhật đồ dùng", ex);
}                                          
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnChiTietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChiTietActionPerformed
        DoDung dd = layDoDungDangChon();
   if (dd == null) return;
   String info = "Mã DD: " + dd.getMaDd()
          + "\nTên đồ dùng: " + dd.getTenDoDung()
          + "\nDanh mục: " + dd.getTenDanhMuc()
          + "\nChủ sở hữu: " + dd.getTenChuSoHuu()
          + "\nHình thức: " + dd.getHinhThuc()
          + "\nGiá thuê: " + dd.getGiaThue()
          + "\nTrạng thái: " + dd.getTrangThai()
          + "\nHình ảnh: " + dd.getHinhAnh()
          + "\nMô tả: " + dd.getMoTa();
      JOptionPane.showMessageDialog(this, info, "Chi tiết đồ dùng", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnChiTietActionPerformed

    private void btnAnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnActionPerformed
        DoDung dd = layDoDungDangChon();
       if (dd == null) return;
       int confirm = JOptionPane.showConfirmDialog(
             this,
           "Ẩn tin đăng \"" + dd.getTenDoDung() + "\"?",
           "Xác nhận ẩn tin",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );
   if (confirm != JOptionPane.YES_OPTION) return;

   try {
    if (doDungDAO.anDoDung(dd.getMaDd())) {
             JOptionPane.showMessageDialog(this, "Đã ẩn tin đăng.");
            taiDuLieu();
        }
      } catch (SQLException ex) {
         hienThiLoi("Lỗi ẩn tin đăng", ex);
     }
    }//GEN-LAST:event_btnAnActionPerformed

    
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new DoDungFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAn;
    private javax.swing.JButton btnChiTiet;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThem;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlNoiDung;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables
}
