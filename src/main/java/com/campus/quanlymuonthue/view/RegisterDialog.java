package com.campus.quanlymuonthue.view;

import com.campus.quanlymuonthue.dao.NguoiDungDAO;
import com.campus.quanlymuonthue.model.NguoiDung;

import java.awt.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Hộp thoại đăng ký tài khoản sinh viên cho SHAREBOX.
 * Sử dụng NguoiDungDAO.dangKy() để lưu dữ liệu vào CSDL.
 */
public class RegisterDialog extends JDialog {

    private static final Color GREEN = new Color(36, 92, 69);
    private static final Color DARK_GREEN = new Color(38, 61, 49);
    private static final Color BACKGROUND = new Color(247, 248, 245);
    private static final Color BORDER = new Color(215, 224, 216);

    private final NguoiDungDAO ndDao = new NguoiDungDAO();

    private final JTextField txtMaSv = new JTextField();
    private final JTextField txtHoTen = new JTextField();
    private final JTextField txtEmail = new JTextField();
    private final JTextField txtSoDienThoai = new JTextField();
    private final JPasswordField txtMatKhau = new JPasswordField();
    private final JPasswordField txtXacNhanMatKhau = new JPasswordField();

    private final JButton btnDangKy = new JButton("TẠO TÀI KHOẢN");
    private final JButton btnHuy = new JButton("Hủy");

    public RegisterDialog(LoginFrame parent) {
        super(parent, "SHAREBOX - Đăng ký tài khoản", true);

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(500, 650);
        setResizable(false);
        setLocationRelativeTo(parent);

        khoiTaoGiaoDien();
        ganSuKien();
    }

    private void khoiTaoGiaoDien() {
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout());

        // Header
        JPanel pnlHeader = new JPanel();
        pnlHeader.setLayout(new BoxLayout(pnlHeader, BoxLayout.Y_AXIS));
        pnlHeader.setBackground(GREEN);
        pnlHeader.setBorder(new EmptyBorder(20, 20, 18, 20));

        JLabel lblTieuDe = new JLabel("TẠO TÀI KHOẢN SHAREBOX");
        lblTieuDe.setFont(new Font("Segoe UI", Font.BOLD, 21));
        lblTieuDe.setForeground(Color.WHITE);
        lblTieuDe.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblMoTa = new JLabel("Đăng ký để chia sẻ và mượn đồ dùng trong trường");
        lblMoTa.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblMoTa.setForeground(new Color(225, 238, 229));
        lblMoTa.setAlignmentX(Component.CENTER_ALIGNMENT);

        pnlHeader.add(lblTieuDe);
        pnlHeader.add(Box.createVerticalStrut(7));
        pnlHeader.add(lblMoTa);

        // Form
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(BACKGROUND);
        pnlForm.setBorder(new EmptyBorder(18, 45, 12, 45));

        dinhDangTruong(txtMaSv);
        dinhDangTruong(txtHoTen);
        dinhDangTruong(txtEmail);
        dinhDangTruong(txtSoDienThoai);
        dinhDangTruong(txtMatKhau);
        dinhDangTruong(txtXacNhanMatKhau);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 0, 4, 0);

        int y = 0;
        themTruong(pnlForm, gbc, y++, "Mã sinh viên", txtMaSv);
        themTruong(pnlForm, gbc, y++, "Họ và tên", txtHoTen);
        themTruong(pnlForm, gbc, y++, "Email", txtEmail);
        themTruong(pnlForm, gbc, y++, "Số điện thoại", txtSoDienThoai);
        themTruong(pnlForm, gbc, y++, "Mật khẩu", txtMatKhau);
        themTruong(pnlForm, gbc, y, "Nhập lại mật khẩu", txtXacNhanMatKhau);

        // Buttons
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 12));
        pnlButtons.setBackground(BACKGROUND);
        pnlButtons.setBorder(new EmptyBorder(0, 20, 16, 20));

        btnDangKy.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnDangKy.setBackground(GREEN);
        btnDangKy.setForeground(Color.WHITE);
        btnDangKy.setFocusPainted(false);
        btnDangKy.setBorderPainted(false);
        btnDangKy.setPreferredSize(new Dimension(175, 40));
        btnDangKy.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnHuy.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnHuy.setForeground(DARK_GREEN);
        btnHuy.setPreferredSize(new Dimension(100, 40));
        btnHuy.setCursor(new Cursor(Cursor.HAND_CURSOR));

        pnlButtons.add(btnDangKy);
        pnlButtons.add(btnHuy);

        add(pnlHeader, BorderLayout.NORTH);
        add(pnlForm, BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);
    }

    private void themTruong(JPanel panel, GridBagConstraints gbc,
                            int row, String tenTruong, JTextField field) {
        JLabel label = new JLabel(tenTruong);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(DARK_GREEN);

        gbc.gridy = row * 2;
        gbc.insets = new Insets(5, 0, 2, 0);
        panel.add(label, gbc);

        gbc.gridy = row * 2 + 1;
        gbc.insets = new Insets(2, 0, 5, 0);
        panel.add(field, gbc);
    }

    private void dinhDangTruong(JTextField field) {
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(300, 36));
        field.setBackground(Color.WHITE);
        field.setForeground(DARK_GREEN);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
    }

    private void ganSuKien() {
        btnDangKy.addActionListener(e -> xuLyDangKy());
        btnHuy.addActionListener(e -> dispose());

        getRootPane().setDefaultButton(btnDangKy);
    }

    private void xuLyDangKy() {
        String maSv = txtMaSv.getText().trim();
        String hoTen = txtHoTen.getText().trim();
        String email = txtEmail.getText().trim();
        String soDienThoai = txtSoDienThoai.getText().trim();
        String matKhau = new String(txtMatKhau.getPassword());
        String xacNhan = new String(txtXacNhanMatKhau.getPassword());

        // Kiểm tra dữ liệu bắt buộc
        if (maSv.isEmpty() || hoTen.isEmpty() || email.isEmpty()
                || soDienThoai.isEmpty() || matKhau.isEmpty() || xacNhan.isEmpty()) {
            thongBao("Vui lòng nhập đầy đủ tất cả thông tin.", "Thiếu thông tin",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            thongBao("Email không đúng định dạng.", "Email không hợp lệ",
                    JOptionPane.WARNING_MESSAGE);
            txtEmail.requestFocus();
            return;
        }

        if (!soDienThoai.matches("[0-9]{9,11}")) {
            thongBao("Số điện thoại phải gồm 9–11 chữ số.", "Số điện thoại không hợp lệ",
                    JOptionPane.WARNING_MESSAGE);
            txtSoDienThoai.requestFocus();
            return;
        }

        if (matKhau.length() < 6) {
            thongBao("Mật khẩu phải có ít nhất 6 ký tự.", "Mật khẩu quá ngắn",
                    JOptionPane.WARNING_MESSAGE);
            txtMatKhau.requestFocus();
            return;
        }

        if (!matKhau.equals(xacNhan)) {
            thongBao("Mật khẩu xác nhận không khớp.", "Kiểm tra mật khẩu",
                    JOptionPane.WARNING_MESSAGE);
            txtXacNhanMatKhau.requestFocus();
            return;
        }

        NguoiDung nd = new NguoiDung();
        nd.setMaSv(maSv);
        nd.setHoTen(hoTen);
        nd.setEmail(email);
        nd.setSoDienThoai(soDienThoai);
        nd.setMatKhau(matKhau);

        try {
            boolean thanhCong = ndDao.dangKy(nd);

            if (thanhCong) {
                JOptionPane.showMessageDialog(
                        this,
                        "Đăng ký tài khoản thành công!\nBạn có thể quay lại màn hình đăng nhập.",
                        "Đăng ký thành công",
                        JOptionPane.INFORMATION_MESSAGE
                );
                dispose();
            } else {
                thongBao("Không thể tạo tài khoản. Vui lòng thử lại.",
                        "Đăng ký thất bại", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException ex) {
            String message = ex.getMessage() == null ? "" : ex.getMessage().toLowerCase();

            if (message.contains("duplicate") || message.contains("unique")
                    || message.contains("1062")) {
                thongBao("Email hoặc mã sinh viên đã được sử dụng.",
                        "Thông tin bị trùng", JOptionPane.WARNING_MESSAGE);
            } else {
                thongBao("Không thể đăng ký do lỗi cơ sở dữ liệu:\n" + ex.getMessage(),
                        "Lỗi cơ sở dữ liệu", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            thongBao("Đã xảy ra lỗi:\n" + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void thongBao(String noiDung, String tieuDe, int loai) {
        JOptionPane.showMessageDialog(this, noiDung, tieuDe, loai);
    }
}
