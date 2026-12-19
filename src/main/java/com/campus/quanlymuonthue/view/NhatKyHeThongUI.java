
package com.campus.quanlymuonthue.view;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.FileWriter;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;


public class NhatKyHeThongUI extends javax.swing.JPanel {
    private void locTheoHanhDong() {

    String hanhDong = cboTatCaHanhDong.getSelectedItem().toString();

    DefaultTableModel model =
            (DefaultTableModel) tblNhatKy.getModel();

    model.setRowCount(0);

    for (Object[] dong : danhSachNhatKy) {

        String hanhDongTrongBang = dong[3].toString();

        if (hanhDong.equals("Tất cả các hành động")
        || chuanHoa(hanhDong).equals(chuanHoa(hanhDongTrongBang))) {

    model.addRow(dong);
        }
    }
}
    private String chuanHoa(String chuoi) {
    chuoi = java.text.Normalizer.normalize(
            chuoi, java.text.Normalizer.Form.NFD);

    chuoi = chuoi.replaceAll("\\p{M}", "");
    chuoi = chuoi.replace("đ", "d").replace("Đ", "D");

    return chuoi.trim().toLowerCase();
}
    private void locTheoNgay() {

    String tuNgay = txtTuNgay.getText().trim();
    String denNgay = txtDenNgay.getText().trim();

    java.time.format.DateTimeFormatter dinhDang =
            java.time.format.DateTimeFormatter.ofPattern("d/M/uuuu");

    try {

        java.time.LocalDate ngayBatDau = tuNgay.isEmpty()
                ? null : java.time.LocalDate.parse(tuNgay, dinhDang);

        java.time.LocalDate ngayKetThuc = denNgay.isEmpty()
                ? null : java.time.LocalDate.parse(denNgay, dinhDang);

        if (ngayBatDau != null && ngayKetThuc != null
                && ngayBatDau.isAfter(ngayKetThuc)) {

            javax.swing.JOptionPane.showMessageDialog(
                    this, "Ngày bắt đầu không được lớn hơn ngày kết thúc!");
            return;
        }

        DefaultTableModel model =
                (DefaultTableModel) tblNhatKy.getModel();

        model.setRowCount(0);

        for (Object[] dong : danhSachNhatKy) {

            String ngay = dong[1].toString().split(" ")[0];

            java.time.LocalDate ngayNhatKy =
                    java.time.LocalDate.parse(ngay, dinhDang);

            boolean hopLe =
                    (ngayBatDau == null || !ngayNhatKy.isBefore(ngayBatDau))
                    && (ngayKetThuc == null || !ngayNhatKy.isAfter(ngayKetThuc));

            if (hopLe) {
                model.addRow(dong);
            }
        }

    } catch (java.time.format.DateTimeParseException e) {

        javax.swing.JOptionPane.showMessageDialog(
                this, "Vui lòng nhập ngày theo định dạng dd/MM/yyyy!");
    }
}
    private final String PLACEHOLDER = "Tìm người dùng, nội dung...";
    public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(() -> {
        javax.swing.JFrame frame = new javax.swing.JFrame("Nhật ký hệ thống");

        frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
         frame.setSize(1185, 800);
        frame.setLocationRelativeTo(null);

        frame.setContentPane(new NhatKyHeThongUI());
        frame.setVisible(true);
    });
}
    private void lamMoiNhatKy() {
    cboTatCaHanhDong.setSelectedIndex(0);
    txtTuNgay.setText("");
    txtDenNgay.setText("");
    txtTimKiem.setText(PLACEHOLDER);
    txtTimKiem.setForeground(java.awt.Color.GRAY);
    hienThiTrang(1);
}
    private int trangHienTai = 1;
    private final int soDongMoiTrang = 5;
    private ArrayList<Object[]> danhSachNhatKy = new ArrayList<>();
  private void xuatFileCSV() {

    JFileChooser chooser = new JFileChooser();
    chooser.setSelectedFile(new File("NhatKyHeThong.csv"));

    int chon = chooser.showSaveDialog(this);

    if (chon == JFileChooser.APPROVE_OPTION) {

        File file = chooser.getSelectedFile();

        try (FileWriter writer = new FileWriter(file)) {

            // BOM để Excel đọc tiếng Việt đúng
            writer.write("\uFEFF");

            DefaultTableModel model =
                    (DefaultTableModel) tblNhatKy.getModel();

            // Ghi tên cột
            for (int j = 0; j < model.getColumnCount(); j++) {
                writer.write("\"" + model.getColumnName(j) + "\"");

                if (j < model.getColumnCount() - 1) {
                    writer.write(",");
                }
            }

            writer.write("\n");

            // Ghi dữ liệu
            for (int i = 0; i < model.getRowCount(); i++) {

                for (int j = 0; j < model.getColumnCount(); j++) {

                    String giaTri = String.valueOf(
                            model.getValueAt(i, j));

                    giaTri = giaTri.replace("\"", "\"\"");

                    writer.write("\"" + giaTri + "\"");

                    if (j < model.getColumnCount() - 1) {
                        writer.write(",");
                    }
                }

                writer.write("\n");
            }

            javax.swing.JOptionPane.showMessageDialog(
                    this, "Xuất file CSV thành công!");

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    this, "Lỗi khi xuất file: " + e.getMessage());
        }
    }
}
private void xoaNhatKyCu() {
    String ngayNhap = JOptionPane.showInputDialog(
            this,
            "Nhập ngày cần xóa nhật ký trước đó (dd/MM/yyyy):",
            "Xóa nhật ký cũ",
            JOptionPane.QUESTION_MESSAGE
    );

    if (ngayNhap == null || ngayNhap.trim().isEmpty()) {
        return;
    }

    try {
        java.time.LocalDate ngayCanXoa =
                java.time.LocalDate.parse(
                        ngayNhap.trim(),
                        java.time.format.DateTimeFormatter.ofPattern("dd/MM/uuuu")
                );

        int xacNhan = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc muốn xóa nhật ký trước ngày "
                + ngayNhap + " không?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION
        );

        if (xacNhan != JOptionPane.YES_OPTION) {
            return;
        }

        java.time.format.DateTimeFormatter dinhDang =
                java.time.format.DateTimeFormatter.ofPattern("d/M/uuuu");

        danhSachNhatKy.removeIf(dong -> {
            java.time.LocalDate ngayNhatKy =
                    java.time.LocalDate.parse(
                            dong[1].toString(),
                            dinhDang
                    );

            return ngayNhatKy.isBefore(ngayCanXoa);
        });

        hienThiTrang(1);

        JOptionPane.showMessageDialog(
                this,
                "Đã xóa nhật ký cũ thành công!"
        );

    } catch (Exception e) {
        JOptionPane.showMessageDialog(
                this,
                "Ngày không hợp lệ! Hãy nhập theo dạng dd/MM/yyyy."
        );
    }
}
    /**
     * Creates new form NhatKyHeThongUI
     */
    public NhatKyHeThongUI() {
        initComponents();
        luuDanhSachNhatKy();

        btnXuatCSV.addActionListener(e -> xuatFileCSV());
        hienThiTrang(1);
        xuLyPlaceholder();
         jPanel1.setFocusable(true);

    jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mousePressed(java.awt.event.MouseEvent evt) {
            jPanel1.requestFocusInWindow();
        }
    });
    cboTatCaHanhDong.addActionListener(e -> locTheoHanhDong());
    }
    private void luuDanhSachNhatKy() {
    DefaultTableModel model =
            (DefaultTableModel) tblNhatKy.getModel();

    danhSachNhatKy.clear();

    for (int i = 0; i < model.getRowCount(); i++) {
        Object[] dong = new Object[model.getColumnCount()];

        for (int j = 0; j < model.getColumnCount(); j++) {
            dong[j] = model.getValueAt(i, j);
        }

        danhSachNhatKy.add(dong);
    }
    btnLoc.addActionListener(e -> locTheoNgay());
}
    private void hienThiTrang(int trang) {
    DefaultTableModel model =
            (DefaultTableModel) tblNhatKy.getModel();

    model.setRowCount(0);

    int batDau = (trang - 1) * soDongMoiTrang;
    int ketThuc = Math.min(
            batDau + soDongMoiTrang,
            danhSachNhatKy.size()
    );

    for (int i = batDau; i < ketThuc; i++) {
        model.addRow(danhSachNhatKy.get(i));
    }

    trangHienTai = trang;

    int tongTrang = (int) Math.ceil(
            (double) danhSachNhatKy.size() / soDongMoiTrang
    );

    lblTrang.setText("Trang " + trang + "/" + tongTrang);

    lblSoDong.setText(
            "Hiển thị " + (ketThuc - batDau)
            + "/" + danhSachNhatKy.size() + " dòng nhật ký"
    );

    btnTrangTruoc.setEnabled(trang > 1);
    btnTrangSau.setEnabled(trang < tongTrang);
}
private void xuLyPlaceholder() {

    txtTimKiem.setText(PLACEHOLDER);
    txtTimKiem.setForeground(java.awt.Color.GRAY);

    txtTimKiem.addFocusListener(new java.awt.event.FocusAdapter() {

        @Override
        public void focusGained(java.awt.event.FocusEvent evt) {

            if (txtTimKiem.getText().equals(PLACEHOLDER)) {
                txtTimKiem.setText("");
                txtTimKiem.setForeground(java.awt.Color.BLACK);
            }
        }

        @Override
        public void focusLost(java.awt.event.FocusEvent evt) {

            if (txtTimKiem.getText().trim().isEmpty()) {
                txtTimKiem.setText(PLACEHOLDER);
                txtTimKiem.setForeground(java.awt.Color.GRAY);
            }
        }
    });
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
        txtTimKiem = new javax.swing.JTextField();
        cboTatCaHanhDong = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtTuNgay = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtDenNgay = new javax.swing.JTextField();
        btnLoc = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblNhatKy = new javax.swing.JTable();
        lblSoDong = new javax.swing.JLabel();
        btnLamMoi = new javax.swing.JButton();
        btnXuatCSV = new javax.swing.JButton();
        btnXoaNhatKyCu = new javax.swing.JButton();
        btnTrangTruoc = new javax.swing.JButton();
        btnTrangSau = new javax.swing.JButton();
        lblTrang = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(1185, 800));

        jPanel1.setBackground(new java.awt.Color(247, 248, 245));
        jPanel1.setPreferredSize(new java.awt.Dimension(1185, 800));

        txtTimKiem.setForeground(new java.awt.Color(153, 153, 153));
        txtTimKiem.setText("Tìm người dùng, nội dung...");

        cboTatCaHanhDong.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        cboTatCaHanhDong.setForeground(new java.awt.Color(23, 43, 34));
        cboTatCaHanhDong.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tất cả các hành động", "Đăng nhập", "Đăng xuất", "Khóa tài khoản", "Mở khóa tài khoản", "Mượn đồ", "Trả đồ", "Thêm đồ dùng", "Phân quyền", "Đổi mật khẩu", " " }));

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(23, 43, 34));
        jLabel2.setText("Từ");

        jLabel3.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(23, 43, 34));
        jLabel3.setText("đến ");

        btnLoc.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        btnLoc.setForeground(new java.awt.Color(23, 43, 34));
        btnLoc.setText("Lọc");

        tblNhatKy.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        tblNhatKy.setForeground(new java.awt.Color(23, 43, 34));
        tblNhatKy.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"10", "5/12/2026 00:19", "ADMIN01", "Đăng nhập", "Đăng nhập hệ thống thành công"},
                {" 9", "7/12/2026 21:42", "ADMIN01", "Khoá tài khoản", "Khoá tài khoản SV2024008"},
                {" 8", "10/12/2026 20:05", "SV2024001", "Mượn đồ", "Mượn quạt mini"},
                {" 7", "11/12/2026 15:30", "SV2024002", "Thêm đồ dùng", "Thêm đèn học để bàn vào Đồ dùng của tôi"},
                {" 6", "11/12/2026 18:23", "SV2024002", "Thêm đồ", "Vợt Yonex"},
                {" 5", "2/12/2026 6:50", "SV2024009", "Mượn đồ", "Sách giáo trình"},
                {" 4", "1/12/2026 21:45", "ADMIN01", "Phân quyền", "Cấp quyền Admin cho SV2024002"},
                {" 3", "1/12/2026 23:22", "SV2024005", "Đăng nhập", "Đăng nhập hệ thống thành công"},
                {" 2", "3/12/2026 8:03", "SV2024008", "Thêm đồ", "Bình giữ nhiệt"},
                {" 1", "4/12/2026 16:09", "ADMIN01", "Mượn đồ", "Giày thể thao"}
            },
            new String [] {
                "ID", "Thời gian", "Người dùng", "Hành động", "Nội dung"
            }
        ));
        jScrollPane1.setViewportView(tblNhatKy);

        lblSoDong.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        lblSoDong.setForeground(new java.awt.Color(153, 153, 153));
        lblSoDong.setText("Hiển thị 5/10 dòng nhật ký");

        btnLamMoi.setBackground(new java.awt.Color(36, 92, 69));
        btnLamMoi.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnLamMoi.setForeground(new java.awt.Color(255, 255, 255));
        btnLamMoi.setText("Làm mới");
        btnLamMoi.addActionListener(this::btnLamMoiActionPerformed);

        btnXuatCSV.setBackground(new java.awt.Color(36, 92, 69));
        btnXuatCSV.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnXuatCSV.setForeground(new java.awt.Color(255, 255, 255));
        btnXuatCSV.setText("Xuất file CSV");
        btnXuatCSV.addActionListener(this::btnXuatCSVActionPerformed);

        btnXoaNhatKyCu.setBackground(new java.awt.Color(36, 92, 69));
        btnXoaNhatKyCu.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnXoaNhatKyCu.setForeground(new java.awt.Color(255, 255, 255));
        btnXoaNhatKyCu.setText("Xoá nhật ký cũ");
        btnXoaNhatKyCu.addActionListener(this::btnXoaNhatKyCuActionPerformed);

        btnTrangTruoc.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnTrangTruoc.setText("Trang trước");
        btnTrangTruoc.addActionListener(this::btnTrangTruocActionPerformed);

        btnTrangSau.setBackground(new java.awt.Color(36, 92, 69));
        btnTrangSau.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnTrangSau.setForeground(new java.awt.Color(255, 255, 255));
        btnTrangSau.setText("Trang sau ->");
        btnTrangSau.addActionListener(this::btnTrangSauActionPerformed);

        lblTrang.setFont(new java.awt.Font("SansSerif", 0, 13)); // NOI18N
        lblTrang.setForeground(new java.awt.Color(23, 43, 34));
        lblTrang.setText("Trang 1/2");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblSoDong)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cboTatCaHanhDong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTuNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDenNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 324, Short.MAX_VALUE)
                        .addComponent(btnLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btnTrangTruoc)
                                .addGap(20, 20, 20)
                                .addComponent(lblTrang)
                                .addGap(18, 18, 18)
                                .addComponent(btnTrangSau))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btnLamMoi)
                                .addGap(18, 18, 18)
                                .addComponent(btnXuatCSV)
                                .addGap(18, 18, 18)
                                .addComponent(btnXoaNhatKyCu)))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTatCaHanhDong, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtTuNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(txtDenNgay, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLoc, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblSoDong)
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTrangTruoc, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTrangSau, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTrang))
                .addGap(97, 97, 97)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXuatCSV, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoaNhatKyCu, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(107, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 533, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnTrangTruocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrangTruocActionPerformed
        if (trangHienTai > 1) {
        hienThiTrang(trangHienTai - 1);
    }
    }//GEN-LAST:event_btnTrangTruocActionPerformed

    private void btnTrangSauActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrangSauActionPerformed
         if (trangHienTai < 2) {
        hienThiTrang(trangHienTai + 1);
    }
    }//GEN-LAST:event_btnTrangSauActionPerformed

    private void btnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLamMoiActionPerformed
       lamMoiNhatKy();
    }//GEN-LAST:event_btnLamMoiActionPerformed

    private void btnXuatCSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXuatCSVActionPerformed
         xuatFileCSV();
    }//GEN-LAST:event_btnXuatCSVActionPerformed

    private void btnXoaNhatKyCuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaNhatKyCuActionPerformed
         xoaNhatKyCu();
    }//GEN-LAST:event_btnXoaNhatKyCuActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLamMoi;
    private javax.swing.JButton btnLoc;
    private javax.swing.JButton btnTrangSau;
    private javax.swing.JButton btnTrangTruoc;
    private javax.swing.JButton btnXoaNhatKyCu;
    private javax.swing.JButton btnXuatCSV;
    private javax.swing.JComboBox<String> cboTatCaHanhDong;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblSoDong;
    private javax.swing.JLabel lblTrang;
    private javax.swing.JTable tblNhatKy;
    private javax.swing.JTextField txtDenNgay;
    private javax.swing.JTextField txtTimKiem;
    private javax.swing.JTextField txtTuNgay;
    // End of variables declaration//GEN-END:variables
}
