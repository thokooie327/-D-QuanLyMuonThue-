
package com.campus.quanlymuonthue.view;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import com.campus.quanlymuonthue.dao.DanhMucDAO;
import com.campus.quanlymuonthue.model.DanhMuc;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class QuanLyDanhMuc extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(QuanLyDanhMuc.class.getName());
    private final DanhMucDAO danhMucDAO = new DanhMucDAO();
    private int maDmDangChon = -1;
    public QuanLyDanhMuc() {
        initComponents();
        setLocationRelativeTo(null);
        apDungStyleShareBox();
        ganSuKien();
        loadBangDanhMuc();
    }

    private void apDungStyleShareBox() {
        Color xanhLa = new Color(36, 92, 69);
        Color trangKem = new Color(247, 248, 245);
        Color mauChu = new Color(23, 43, 34);
        Font fontChuan = new Font("SansSerif", Font.PLAIN, 13);
        Font fontDam = new Font("SansSerif", Font.BOLD, 13);

        getContentPane().setBackground(trangKem);

        jPanel1.setBackground(xanhLa);
        jLabel2.setText("QUẢN LÝ DANH MỤC");
        jLabel2.setForeground(trangKem);
        jLabel2.setFont(new Font("SansSerif", Font.BOLD, 20));

        jPanel2.setBackground(trangKem);
        jPanel3.setBackground(trangKem);

        jTextField1.setFont(fontChuan);
        jTextField1.setForeground(mauChu);
        jTextField1.setBackground(Color.WHITE);

        for (javax.swing.JButton btn : new javax.swing.JButton[]{jButton1, jButton2, jButton3}) {
            btn.setBackground(xanhLa);
            btn.setForeground(trangKem);
            btn.setFont(fontDam);
            btn.setFocusPainted(false);
        }

        jTable1.setFont(fontChuan);
        jTable1.setForeground(mauChu);
        jTable1.setBackground(Color.WHITE);
        jTable1.setRowHeight(26);
        jTable1.getTableHeader().setBackground(xanhLa);
        jTable1.getTableHeader().setForeground(trangKem);
        jTable1.getTableHeader().setFont(fontDam);
    }

    private void ganSuKien() {
        jButton1.addActionListener(evt -> xuLyThem());
        jButton2.addActionListener(evt -> xuLySua());
        jTable1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = jTable1.getSelectedRow();
                if (row >= 0) {
                    maDmDangChon = Integer.parseInt(jTable1.getValueAt(row, 0).toString());
                    Object tenObj = jTable1.getValueAt(row, 1);
                    jTextField1.setText(tenObj != null ? tenObj.toString() : "");
                }
            }
        });
    }

    private void loadBangDanhMuc() {
        try {
            DefaultTableModel model = new DefaultTableModel(new Object[]{"Mã DM", "Tên danh mục"}, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            for (DanhMuc dm : danhMucDAO.layTatCa()) {
                model.addRow(new Object[]{dm.getMaDm(), dm.getTenDm()});
            }
            jTable1.setModel(model);
            maDmDangChon = -1;
            jTextField1.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi tải danh mục: " + ex.getMessage());
        }
    }
    private boolean isTrungTenDanhMuc(String tenMoi, int maDmLoaiTru) {
        try {
            for (DanhMuc dm : danhMucDAO.layTatCa()) {
                if (dm.getMaDm() != maDmLoaiTru
                        && dm.getTenDm() != null
                        && dm.getTenDm().trim().equalsIgnoreCase(tenMoi.trim())) {
                    return true;
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi kiểm tra trùng tên danh mục: " + ex.getMessage());
        }
        return false;
    }
    private void xuLyThem() {
        String ten = jTextField1.getText().trim();
        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên danh mục!");
            jTextField1.requestFocus();
            return;
        }
        if (isTrungTenDanhMuc(ten, -1)) { // dùng trong xuLyThem()
            JOptionPane.showMessageDialog(this, "Tên danh mục này đã tồn tại!");
            jTextField1.requestFocus();
            return;
        }
        try {
            if (danhMucDAO.them(ten)) {
                JOptionPane.showMessageDialog(this, "Thêm danh mục thành công!");
                loadBangDanhMuc();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi thêm danh mục: " + ex.getMessage());
        }
    }

    private void xuLySua() {
        if (maDmDangChon <= 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn một danh mục trên bảng trước khi sửa!");
            return;
        }
        String ten = jTextField1.getText().trim();
        if (ten.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên danh mục không được để trống!");
            jTextField1.requestFocus();
            return;
        }
        if (isTrungTenDanhMuc(ten, maDmDangChon)) { // dùng trong xuLySua()
            JOptionPane.showMessageDialog(this, "Tên danh mục này đã tồn tại!");
            jTextField1.requestFocus();
            return;
        }
        try {
            if (danhMucDAO.sua(maDmDangChon, ten)) {
                JOptionPane.showMessageDialog(this, "Cập nhật danh mục thành công!");
                loadBangDanhMuc();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Lỗi sửa danh mục: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CHƯƠNG TRÌNH QUẢN LÝ DANH MỤC");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("QUẢN LÝ DANH MỤC");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 466, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(jLabel2)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        jButton1.setText("Thêm");

        jButton2.setText("Sửa");

        jButton3.setText("Xóa");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jLabel1.setText("Mã Danh Mục:");

        jLabel3.setText("Tên Danh Mục:");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField1)
                            .addComponent(jTextField2, javax.swing.GroupLayout.DEFAULT_SIZE, 147, Short.MAX_VALUE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(52, 52, 52))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton3)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã Danh Mục", "Tên Danh Mục", "Mô Tả"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(152, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(110, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(22, 22, 22))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
                                       
        if (maDmDangChon <= 0) {
            JOptionPane.showMessageDialog(this, "Hãy bấm chọn một danh mục trên bảng trước khi xóa!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa danh mục này không?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                if (danhMucDAO.xoa(maDmDangChon)) {
                    JOptionPane.showMessageDialog(this, "Đã xóa danh mục!");
                    loadBangDanhMuc();
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Không thể xóa danh mục (có thể đang có đồ dùng sử dụng): " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    /**
     * @param args the command line arguments
     */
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
        java.awt.EventQueue.invokeLater(() -> new QuanLyDanhMuc().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}
