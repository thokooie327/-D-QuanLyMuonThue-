
package com.campus.quanlymuonthue.view;

import com.campus.quanlymuonthue.dao.NguoiDungDAO;
import com.campus.quanlymuonthue.model.NguoiDung;
import com.campus.quanlymuonthue.util.LogHelper;
import com.campus.quanlymuonthue.util.SessionManager;

import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {

    private final JTextField txtEmail =
            new JTextField("admin@campus.edu.vn");

    private final JPasswordField txtPass =
            new JPasswordField("123456");

    private final NguoiDungDAO ndDao = new NguoiDungDAO();

    // ================= CONSTRUCTOR =================
    public LoginFrame() {

        setTitle("SHAREBOX - Đăng nhập");
        setSize(520, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        getContentPane().setBackground(new Color(247, 248, 245));
        setLayout(new BorderLayout(15, 15));

        // 1. KHU VỰC HEADER
        JPanel pnlHeader = new JPanel();

        pnlHeader.setBackground(new Color(36, 92, 69));
        pnlHeader.setLayout(
                new BoxLayout(pnlHeader, BoxLayout.Y_AXIS)
        );

        pnlHeader.setBorder(
                BorderFactory.createEmptyBorder(25, 10, 25, 10)
        );

        JLabel lblLogo = new JLabel("SHAREBOX");

        lblLogo.setFont(
                new Font("Segoe UI", Font.BOLD, 28)
        );

        lblLogo.setForeground(Color.WHITE);
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSlogan = new JLabel(
                "CHIA SẺ ĐỒ DÙNG - KẾT NỐI SINH VIÊN"
        );

        lblSlogan.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        lblSlogan.setForeground(
                new Color(225, 238, 229)
        );

        lblSlogan.setAlignmentX(Component.CENTER_ALIGNMENT);

        pnlHeader.add(lblLogo);
        pnlHeader.add(Box.createVerticalStrut(8));
        pnlHeader.add(lblSlogan);

        // 2. KHU VỰC FORM
        JPanel pnlForm = new JPanel(new GridBagLayout());

        pnlForm.setBackground(
                new Color(247, 248, 245)
        );

        pnlForm.setBorder(
                BorderFactory.createEmptyBorder(15, 45, 10, 45)
        );

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.gridx = 0;

        JLabel lblWelcome = new JLabel("Chào mừng trở lại!");

        lblWelcome.setFont(
                new Font("Segoe UI", Font.BOLD, 21)
        );

        lblWelcome.setForeground(
                new Color(38, 61, 49)
        );

        JLabel lblDescription = new JLabel(
                "Đăng nhập để tiếp tục sử dụng SHAREBOX."
        );

        lblDescription.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        lblDescription.setForeground(
                new Color(132, 145, 136)
        );

        JLabel lblEmail = new JLabel("Email đăng nhập");
        JLabel lblPass = new JLabel("Mật khẩu");

        lblEmail.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        lblPass.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        dinhDangTruong(txtEmail);
        dinhDangTruong(txtPass);

        // Hàng 1
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 0, 5, 0);
        pnlForm.add(lblWelcome, gbc);

        // Hàng 2
        gbc.gridy = 1;
        pnlForm.add(lblDescription, gbc);

        // Hàng 3
        gbc.gridy = 2;
        gbc.insets = new Insets(15, 0, 5, 0);
        pnlForm.add(lblEmail, gbc);

        // Hàng 4
        gbc.gridy = 3;
        gbc.insets = new Insets(3, 0, 8, 0);
        pnlForm.add(txtEmail, gbc);

        // Hàng 5
        gbc.gridy = 4;
        gbc.insets = new Insets(8, 0, 5, 0);
        pnlForm.add(lblPass, gbc);

        // Hàng 6
        gbc.gridy = 5;
        gbc.insets = new Insets(3, 0, 5, 0);
        pnlForm.add(txtPass, gbc);

        // 3. KHU VỰC BUTTON
        JButton btnLogin = new JButton("ĐĂNG NHẬP");

        JButton btnRegister =
                new JButton("Đăng ký sinh viên");

        btnLogin.setFont(
                new Font("Segoe UI", Font.BOLD, 13)
        );

        btnLogin.setBackground(
                new Color(36, 92, 69)
        );

        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);

        btnLogin.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        btnLogin.setPreferredSize(
                new Dimension(300, 42)
        );

        btnRegister.setFont(
                new Font("Segoe UI", Font.PLAIN, 12)
        );

        btnRegister.setForeground(
                new Color(36, 92, 69)
        );

        btnRegister.setBorderPainted(false);
        btnRegister.setContentAreaFilled(false);

        btnRegister.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        JPanel pnlButtons = new JPanel();

        pnlButtons.setBackground(
                new Color(247, 248, 245)
        );

        pnlButtons.setLayout(
                new BoxLayout(pnlButtons, BoxLayout.Y_AXIS)
        );

        pnlButtons.setBorder(
                BorderFactory.createEmptyBorder(0, 45, 20, 45)
        );

        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);

        pnlButtons.add(btnLogin);
        pnlButtons.add(Box.createVerticalStrut(8));
        pnlButtons.add(btnRegister);

        // 4. GHÉP GIAO DIỆN
        add(pnlHeader, BorderLayout.NORTH);
        add(pnlForm, BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        // 5. GẮN SỰ KIỆN
        btnLogin.addActionListener(
                e -> xuLyDangNhap()
        );

        btnRegister.addActionListener(
                e -> new RegisterDialog(this).setVisible(true)
        );

    } // Đóng constructor

    // ================= ĐỊNH DẠNG Ô NHẬP =================
    private void dinhDangTruong(JTextField field) {

        field.setFont(
                new Font("Segoe UI", Font.PLAIN, 13)
        );

        field.setPreferredSize(
                new Dimension(300, 38)
        );

        field.setBackground(Color.WHITE);

        field.setForeground(
                new Color(38, 61, 49)
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215, 224, 216)
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 10, 5, 10
                        )
                )
        );
    }

    // ================= XỬ LÝ ĐĂNG NHẬP =================
    private void xuLyDangNhap() {

        try {

            NguoiDung nd = ndDao.dangNhap(
                    txtEmail.getText().trim(),
                    new String(txtPass.getPassword())
            );

            if (nd != null) {

                SessionManager.currentUser = nd;

                LogHelper.ghiNhatKy(
                        "Đăng nhập",
                        nd.getEmail() + " đăng nhập hệ thống"
                );

                new MainFrame().setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Sai email hoặc mật khẩu!",
                        "Thất bại",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Lỗi",
                    JOptionPane.ERROR_MESSAGE
            );
        }

    } // Đóng xuLyDangNhap

    // ================= MAIN =================
    public static void main(String[] args) {

        try {

            com.formdev.flatlaf.FlatLightLaf.setup();

            UIManager.put("Button.arc", 8);
            UIManager.put("Component.arc", 8);
            UIManager.put("TextComponent.arc", 8);

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });

    }

} // Đóng class LoginFrame
