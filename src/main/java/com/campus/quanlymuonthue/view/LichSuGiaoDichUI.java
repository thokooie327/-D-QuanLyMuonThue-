
package com.campus.quanlymuonthue.view;

public class LichSuGiaoDichUI extends javax.swing.JPanel {
    private void hienGoiY() {
    if (!txtTimKiem.hasFocus()
            && txtTimKiem.getText().trim().isEmpty()) {
        txtTimKiem.setText(HINT);
        txtTimKiem.setForeground(java.awt.Color.GRAY);
    }
}
    public static void main(String[] args) {
    javax.swing.SwingUtilities.invokeLater(() -> {
        LichSuGiaoDichUI panel = new LichSuGiaoDichUI();
        panel.setFocusable(true);

        javax.swing.JFrame frame = new javax.swing.JFrame("Lịch sử giao dịch");
        frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        panel.requestFocusInWindow();   // cho con trỏ rơi vào panel, không rơi vào ô tìm kiếm
    });
}
    private static final String HINT = "Tìm kiếm đồ dùng, người giao dịch...";
    private final java.util.List<Object[]> duLieuGoc =
        new java.util.ArrayList<>();
    /**
     * Creates new form LichSuGiaoDichUI
     */
    
public LichSuGiaoDichUI() {
    initComponents();
    // Sự kiện các nút
    btnNutLoc.addActionListener(e -> locGiaoDich());
    btnXemChiTiet.addActionListener(e -> xemChiTiet());
    btnLamMoi.addActionListener(e -> lamMoi());
    

    
    // Lưu dữ liệu ban đầu của bảng
javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel) tblGiaoDich.getModel();

for (int i = 0; i < model.getRowCount(); i++) {
    Object[] row = new Object[model.getColumnCount()];

    for (int j = 0; j < model.getColumnCount(); j++) {
        row[j] = model.getValueAt(i, j);
    }

    duLieuGoc.add(row);
}

    // Danh sách loại giao dịch
    cboLoaiGiaoDich.setModel(
        new javax.swing.DefaultComboBoxModel<>(
            new String[]{
                "Tất cả các loại",
                "Mượn",
                "Cho thuê"
            }
        )
    );
    // Danh sách trạng thái
    cboTrangThai.setModel(
        new javax.swing.DefaultComboBoxModel<>(
            new String[]{
                "Trạng thái",
                "Đang mượn",
                "Đã trả",
                "Quá hạn",
                "Đã huỷ"
            }
        )
    );

    // Hiển thị chữ gợi ý
    hienGoiY();

    // Sự kiện ô tìm kiếm
    txtTimKiem.addFocusListener(new java.awt.event.FocusAdapter() {
        @Override
        public void focusGained(java.awt.event.FocusEvent e) {
            if (txtTimKiem.getText().equals(HINT)) {
                txtTimKiem.setText("");
                txtTimKiem.setForeground(java.awt.Color.BLACK);
            }
        }

        @Override
        public void focusLost(java.awt.event.FocusEvent e) {
            hienGoiY();
        }
    });

    // Nhấn Enter để tìm kiếm
    txtTimKiem.addActionListener(e -> locGiaoDich());

 
}


private void locGiaoDich() {

    // Lấy lựa chọn từ hai ComboBox
    String loai = cboLoaiGiaoDich.getSelectedItem().toString();
    String trangThai = cboTrangThai.getSelectedItem().toString();

    // Lấy từ khóa tìm kiếm
    String tuKhoa = txtTimKiem.getText().trim().toLowerCase();

    if (tuKhoa.equals(HINT.toLowerCase())) {
        tuKhoa = "";
    }

    // Lấy model của bảng
    javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel) tblGiaoDich.getModel();

    // Xóa dữ liệu đang hiển thị để lọc lại
    model.setRowCount(0);

    // Duyệt toàn bộ dữ liệu ban đầu
    for (Object[] row : duLieuGoc) {

        String doDung = row[1].toString().toLowerCase();
        String loaiGD = row[2].toString();
        String nguoiGD = row[3].toString().toLowerCase();
        String trangThaiGD = row[5].toString();

        // Kiểm tra loại giao dịch
        boolean dungLoai =
                loai.equals("Tất cả các loại")
                || loai.equals(loaiGD);

        // Kiểm tra trạng thái
        boolean dungTrangThai =
                trangThai.equals("Trạng thái")
                || trangThai.equals(trangThaiGD);

        // Kiểm tra từ khóa
        boolean dungTuKhoa =
                tuKhoa.isEmpty()
                || doDung.contains(tuKhoa)
                || nguoiGD.contains(tuKhoa);

        // Chỉ cần thỏa mãn tất cả điều kiện đã chọn
        if (dungLoai && dungTrangThai && dungTuKhoa) {
            model.addRow(row);
        }
    }
}

private void xemChiTiet() {
    int dong = tblGiaoDich.getSelectedRow();

    if (dong == -1) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Vui lòng chọn một giao dịch!"
        );
        return;
    }

    String thongTin =
        "Mã giao dịch: " + tblGiaoDich.getValueAt(dong, 0)
        + "\nĐồ dùng: " + tblGiaoDich.getValueAt(dong, 1)
        + "\nLoại: " + tblGiaoDich.getValueAt(dong, 2)
        + "\nNgười cho/mượn: " + tblGiaoDich.getValueAt(dong, 3)
        + "\nNgày: " + tblGiaoDich.getValueAt(dong, 4)
        + "\nTrạng thái: " + tblGiaoDich.getValueAt(dong, 5);

    javax.swing.JOptionPane.showMessageDialog(
        this,
        thongTin,
        "Chi tiết giao dịch",
        javax.swing.JOptionPane.INFORMATION_MESSAGE
    );
}
private void lamMoi() {
    txtTimKiem.setText(HINT);
    txtTimKiem.setForeground(java.awt.Color.GRAY);

    cboLoaiGiaoDich.setSelectedIndex(0);
    cboTrangThai.setSelectedIndex(0);

    javax.swing.table.DefaultTableModel model =
        (javax.swing.table.DefaultTableModel) tblGiaoDich.getModel();

    model.setRowCount(0);

    for (Object[] row : duLieuGoc) {
        model.addRow(row);
    }

    tblGiaoDich.clearSelection();
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        cboLoaiGiaoDich = new javax.swing.JComboBox<>();
        cboTrangThai = new javax.swing.JComboBox<>();
        btnNutLoc = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblGiaoDich = new javax.swing.JTable();
        btnXemChiTiet = new javax.swing.JButton();
        btnLamMoi = new javax.swing.JButton();
        btnDong = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(750, 700));

        jPanel1.setBackground(new java.awt.Color(247, 248, 245));

        jPanel2.setBackground(new java.awt.Color(36, 92, 69));

        jLabel1.setFont(new java.awt.Font("SansSerif", 1, 21)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Lịch sử giao dịch");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        cboLoaiGiaoDich.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        cboLoaiGiaoDich.setForeground(new java.awt.Color(23, 43, 34));
        cboLoaiGiaoDich.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả các loại", "Mượn", "Cho thuê", " " }));

        cboTrangThai.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        cboTrangThai.setForeground(new java.awt.Color(23, 43, 34));
        cboTrangThai.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Trạng thái", "Cho mượn", "Cho thuê", "Đã trả", "Quá hạn ", "Đã huỷ " }));

        btnNutLoc.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        btnNutLoc.setForeground(new java.awt.Color(23, 43, 34));
        btnNutLoc.setText("Lọc");

        tblGiaoDich.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        tblGiaoDich.setForeground(new java.awt.Color(23, 43, 34));
        tblGiaoDich.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"GD001", "Sách toán", "Mượn", "Trần Thị Bình", "12/11/2026", "Đang mượn"},
                {"GD002", "Quạt mini", "Cho thuê", "Lê Mạnh", "1/12/2026", "Đã trả"},
                {"GD003", "Sạc pin", "Cho thuê", "Hjhj", "3/12/2026", "Đã huỷ"},
                {"GD004", "Giá vẽ", "Mượn", "Suzy", "8/12/2026", "Quá hạn"}
            },
            new String [] {
                "Mã GD", "Đồ dùng", "Loại", "Người cho/mượn", "Ngày", "Trạng thái"
            }
        ));
        jScrollPane1.setViewportView(tblGiaoDich);

        btnXemChiTiet.setBackground(new java.awt.Color(36, 92, 69));
        btnXemChiTiet.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        btnXemChiTiet.setForeground(new java.awt.Color(255, 255, 255));
        btnXemChiTiet.setText("Xem chi tiết");
        btnXemChiTiet.setBorderPainted(false);
        btnXemChiTiet.setOpaque(true);

        btnLamMoi.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(23, 43, 34));
        btnLamMoi.setText("Làm mới");

        btnDong.setFont(new java.awt.Font("SansSerif", 0, 15)); // NOI18N
        btnDong.setText("Đóng");
        btnDong.addActionListener(this::btnDongActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(cboLoaiGiaoDich, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnNutLoc)
                .addContainerGap(13, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnXemChiTiet)
                .addGap(18, 18, 18)
                .addComponent(btnLamMoi)
                .addGap(18, 18, 18)
                .addComponent(btnDong)
                .addGap(108, 108, 108))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboLoaiGiaoDich, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTrangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNutLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnXemChiTiet, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDong, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE))
                .addContainerGap(69, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnDongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDongActionPerformed
       int luaChon = javax.swing.JOptionPane.showConfirmDialog(
    this,
    "Bạn có chắc chắn muốn đóng lịch sử giao dịch không?",
    "Xác nhận đóng",
    javax.swing.JOptionPane.YES_NO_OPTION,
    javax.swing.JOptionPane.QUESTION_MESSAGE
);

if (luaChon == javax.swing.JOptionPane.YES_OPTION) {
    java.awt.Window window =
        javax.swing.SwingUtilities.getWindowAncestor(this);

    if (window != null) {
        window.dispose();
    }
}
    }//GEN-LAST:event_btnDongActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDong;
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnNutLoc;
    private javax.swing.JButton btnXemChiTiet;
    private javax.swing.JComboBox<String> cboLoaiGiaoDich;
    private javax.swing.JComboBox<String> cboTrangThai;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblGiaoDich;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables

}
