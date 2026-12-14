package com.campus.quanlymuonthue.view;

import com.campus.quanlymuonthue.controller.NghiepVuController;
import com.campus.quanlymuonthue.dao.*;
import com.campus.quanlymuonthue.model.*;
import com.campus.quanlymuonthue.util.*;
import java.awt.*;
import java.io.File;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.sql.Date;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {
    private final NguoiDungDAO ndDao = new NguoiDungDAO();
    private final DanhMucDAO dmDao = new DanhMucDAO();
    private final DoDungDAO ddDao = new DoDungDAO();
    private final GiaoDichDAO gdDao = new GiaoDichDAO();
    private final DanhGiaThongKeDAO tkDao = new DanhGiaThongKeDAO();
    private final NhatKyDAO nkDao = new NhatKyDAO();
    private final NghiepVuController controller = new NghiepVuController();

    private List<DoDung> dsKhamPha;
    private List<DoDung> dsCuaToi;
    private List<GiaoDich> dsYeuCauDen;
    private List<GiaoDich> dsToiMuon;
    private String pathAnhDoDung = "";
    private String pathAnhDaiDien = SessionManager.currentUser.getAnhDaiDien();

    private DefaultTableModel modelKhamPha, modelCuaToi, modelYeuCauDen, modelToiMuon, modelUserAdmin, modelDanhMucAdmin, modelNhatKy, modelTopDoDung;
    private JLabel lblStatTongDo, lblStatTongGd, lblStatDangMuon, lblStatQuaHan;
    private JComboBox<DanhMuc> cboDmFilter;
    private JComboBox<DanhMuc> cboDmForm;
    private JPanel pnlBieuDo;

    public MainFrame() {
        caiDatGiaoDien();

        setTitle("SHAREBOX | Hệ thống quản lý cho mượn / cho thuê đồ dùng");
        setSize(1320, 820);
        setMinimumSize(new Dimension(1100, 700));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(247, 249, 246));
        setLayout(new BorderLayout());

        try { gdDao.capNhatQuaHan(); } catch (Exception ignored) {}

        // Thanh thương hiệu phía trên
        JPanel pnlHeader = new JPanel(new BorderLayout(20, 0));
        pnlHeader.setBackground(new Color(36, 92, 69));
        pnlHeader.setBorder(BorderFactory.createEmptyBorder(16, 24, 16, 24));

        JPanel pnlBrand = new JPanel();
        pnlBrand.setOpaque(false);
        pnlBrand.setLayout(new BoxLayout(pnlBrand, BoxLayout.Y_AXIS));

        JLabel lblLogo = new JLabel("SHAREBOX");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 25));
        lblLogo.setForeground(Color.WHITE);

        JLabel lblSlogan = new JLabel("CHIA SẺ ĐỒ DÙNG • KẾT NỐI SINH VIÊN");
        lblSlogan.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblSlogan.setForeground(new Color(220, 235, 224));
        pnlBrand.add(lblLogo);
        pnlBrand.add(Box.createVerticalStrut(3));
        pnlBrand.add(lblSlogan);

        String roleText = SessionManager.isAdmin() ? "QUẢN TRỊ VIÊN" : "SINH VIÊN";
        JLabel lblUser = new JLabel("Xin chào, " +
                SessionManager.currentUser.getHoTen() + "  •  " + roleText);
        lblUser.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUser.setForeground(Color.WHITE);

        JButton btnLogout = new JButton("Đăng xuất");
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnLogout.setForeground(new Color(36, 92, 69));
        btnLogout.setBackground(new Color(245, 249, 245));
        btnLogout.setFocusPainted(false);
        btnLogout.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> {
            LogHelper.ghiNhatKy("Đăng xuất", SessionManager.currentUser.getEmail());
            SessionManager.logout();
            new LoginFrame().setVisible(true);
            dispose();
        });

        JPanel pnlUser = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 8));
        pnlUser.setOpaque(false);
        pnlUser.add(lblUser);
        pnlUser.add(btnLogout);

        pnlHeader.add(pnlBrand, BorderLayout.WEST);
        pnlHeader.add(pnlUser, BorderLayout.EAST);

        // Các tab chức năng hiện có được giữ nguyên
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabs.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);
        tabs.addTab("Khám phá & Mượn/Thuê", taoTabKhamPha());
        tabs.addTab("Đồ dùng của tôi", taoTabDoDungCuaToi());
        tabs.addTab("Quản lý giao dịch", taoTabGiaoDich());
        tabs.addTab("Thống kê hệ thống", taoTabThongKe());
        tabs.addTab("Hồ sơ cá nhân", taoTabHoSoCaNhan());

        JPanel pnlAdmin = taoTabAdmin();
        if (SessionManager.isAdmin()) {
            tabs.addTab("Quản trị & Nhật ký", pnlAdmin);
        }

        for (int i = 0; i < tabs.getTabCount(); i++) {
            lamDepThanhPhan(tabs.getComponentAt(i));
        }

        add(pnlHeader, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
        taiLaiTatCaDuLieu();
    }

    // Bảng màu SHAREBOX: xanh lá trầm, nền sáng và chữ dễ đọc
    private void caiDatGiaoDien() {
        Color xanh = new Color(36, 92, 69);
        Color nen = new Color(247, 249, 246);
        UIManager.put("Panel.background", nen);
        UIManager.put("TabbedPane.background", nen);
        UIManager.put("TabbedPane.foreground", new Color(38, 61, 49));
        UIManager.put("TabbedPane.selected", Color.WHITE);
        UIManager.put("TabbedPane.contentAreaColor", Color.WHITE);
        UIManager.put("TabbedPane.focus", new Color(190, 215, 197));
        UIManager.put("Button.arc", 10);
        UIManager.put("Component.arc", 10);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("ScrollBar.width", 10);
        UIManager.put("Table.selectionBackground", new Color(220, 237, 225));
        UIManager.put("Table.selectionForeground", new Color(38, 61, 49));
    }

    // Áp dụng thống nhất kiểu hiển thị cho các bảng, nút và trường nhập
    private void lamDepThanhPhan(Component component) {
        Color xanh = new Color(36, 92, 69);
        Color nen = new Color(247, 249, 246);
        Color vien = new Color(222, 229, 222);
        Font font = new Font("Segoe UI", Font.PLAIN, 13);

        if (component instanceof JPanel panel) {
            panel.setBackground(nen);
        }

        if (component instanceof JTable table) {
            table.setFont(font);
            table.setRowHeight(30);
            table.setShowGrid(false);
            table.setIntercellSpacing(new Dimension(0, 1));
            table.setFillsViewportHeight(true);
            table.setSelectionBackground(new Color(220, 237, 225));
            table.setSelectionForeground(new Color(38, 61, 49));
            table.setGridColor(vien);
            table.setBorder(BorderFactory.createEmptyBorder(2, 4, 2, 4));
            table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
            table.getTableHeader().setBackground(new Color(232, 240, 234));
            table.getTableHeader().setForeground(xanh);
            table.getTableHeader().setPreferredSize(new Dimension(0, 36));
            table.getTableHeader().setReorderingAllowed(false);
        } else if (component instanceof JButton button) {
            button.setFont(new Font("Segoe UI", Font.BOLD, 12));
            button.setBackground(xanh);
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(9, 15, 9, 15));
            button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        } else if (component instanceof JTextField field) {
            field.setFont(font);
            field.setPreferredSize(new Dimension(
                    Math.max(110, field.getPreferredSize().width), 34));
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(vien),
                    BorderFactory.createEmptyBorder(5, 9, 5, 9)));
        } else if (component instanceof JPasswordField field) {
            field.setFont(font);
            field.setPreferredSize(new Dimension(
                    Math.max(110, field.getPreferredSize().width), 34));
            field.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(vien),
                    BorderFactory.createEmptyBorder(5, 9, 5, 9)));
        } else if (component instanceof JComboBox<?> combo) {
            combo.setFont(font);
            combo.setBackground(Color.WHITE);
            combo.setPreferredSize(new Dimension(
                    Math.max(120, combo.getPreferredSize().width), 34));
        } else if (component instanceof JCheckBox check) {
            check.setFont(font);
            check.setBackground(nen);
            check.setForeground(new Color(55, 70, 59));
        } else if (component instanceof JLabel label) {
            label.setFont(font);
            label.setForeground(new Color(55, 70, 59));
        }

        if (component instanceof Container container) {
            for (Component child : container.getComponents()) {
                lamDepThanhPhan(child);
            }
        }
    }

    private JPanel taoTabKhamPha() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel pnlFilter = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtSearch = new JTextField(15);
        cboDmFilter = new JComboBox<>();
        JComboBox<String> cboHinhThuc = new JComboBox<>(new String[]{"Tất cả", "Cho mượn", "Cho thuê"});
        JTextField txtGiaMax = new JTextField(8);
        JCheckBox chkSanSang = new JCheckBox("Chỉ đồ sẵn sàng", true);
        JButton btnLoc = new JButton("Tìm kiếm / Lọc");

        pnlFilter.add(new JLabel("Tên:")); pnlFilter.add(txtSearch);
        pnlFilter.add(new JLabel("Danh mục:")); pnlFilter.add(cboDmFilter);
        pnlFilter.add(new JLabel("Hình thức:")); pnlFilter.add(cboHinhThuc);
        pnlFilter.add(new JLabel("Giá tối đa:")); pnlFilter.add(txtGiaMax);
        pnlFilter.add(chkSanSang);
        pnlFilter.add(btnLoc);

        modelKhamPha = new DefaultTableModel(new String[]{"Mã", "Tên đồ dùng", "Danh mục", "Chủ sở hữu", "Hình thức", "Giá thuê", "Trạng thái"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tbl = new JTable(modelKhamPha);
        tbl.setRowHeight(26);

        JPanel pnlBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnChiTiet = new JButton("Xem chi tiết & Đánh giá");
        JButton btnMuonThue = new JButton("Gửi yêu cầu mượn / thuê");
        pnlBottom.add(btnChiTiet);
        pnlBottom.add(btnMuonThue);

        btnLoc.addActionListener(e -> {
            try {
                DanhMuc dm = (DanhMuc) cboDmFilter.getSelectedItem();
                int maDm = (dm != null) ? dm.getMaDm() : 0;
                String ht = switch (cboHinhThuc.getSelectedIndex()) {
                    case 1 -> "CHO_MUON";
                    case 2 -> "CHO_THUE";
                    default -> "TAT_CA";
                };
                Double gia = txtGiaMax.getText().trim().isEmpty() ? null : Double.parseDouble(txtGiaMax.getText().trim());
                dsKhamPha = ddDao.timKiemVaLoc(txtSearch.getText(), maDm, ht, gia, chkSanSang.isSelected());
                doDuLieuKhamPha();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi lọc dữ liệu: " + ex.getMessage());
            }
        });

        btnChiTiet.addActionListener(e -> {
            int row = tbl.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Chọn một đồ dùng trên bảng!"); return; }
            hienThiChiTietDoDung(dsKhamPha.get(row));
        });

        btnMuonThue.addActionListener(e -> {
            int row = tbl.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Chọn một đồ dùng trên bảng!"); return; }
            DoDung dd = dsKhamPha.get(row);

            JSpinner spTu = new JSpinner(new SpinnerDateModel());
            spTu.setEditor(new JSpinner.DateEditor(spTu, "yyyy-MM-dd"));
            JSpinner spDen = new JSpinner(new SpinnerDateModel());
            spDen.setEditor(new JSpinner.DateEditor(spDen, "yyyy-MM-dd"));
            JTextField txtGhiChu = new JTextField();

            Object[] msg = {
                "Hình thức: " + formatTrangThai(dd.getHinhThuc()) + " (" + formatTien(dd.getGiaThue()) + ")",
                "Từ ngày:", spTu, "Đến ngày:", spDen, "Ghi chú:", txtGhiChu
            };
            if (JOptionPane.showConfirmDialog(this, msg, "Gửi yêu cầu: " + dd.getTenDoDung(), JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    String strTu = sdf.format((java.util.Date) spTu.getValue());
                    String strDen = sdf.format((java.util.Date) spDen.getValue());
                    long soNgay = tinhSoNgay(Date.valueOf(strTu), Date.valueOf(strDen));
                    double tongTien = soNgay * dd.getGiaThue();
                    String xacNhan = "Thời gian: " + soNgay + " ngày\nTổng chi phí: " + (tongTien > 0 ? new DecimalFormat("#,###").format(tongTien) + " VNĐ" : "Miễn phí") + "\nXác nhận gửi yêu cầu?";
                    if (JOptionPane.showConfirmDialog(this, xacNhan, "Xác nhận", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        controller.taoYeuCauMuonThue(dd, SessionManager.currentUser.getMaNd(), strTu, strDen, txtGhiChu.getText());
                        JOptionPane.showMessageDialog(this, "Đã gửi yêu cầu thành công!");
                        taiLaiTatCaDuLieu();
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        p.add(pnlFilter, BorderLayout.NORTH);
        p.add(new JScrollPane(tbl), BorderLayout.CENTER);
        p.add(pnlBottom, BorderLayout.SOUTH);
        return p;
    }

    private void hienThiChiTietDoDung(DoDung dd) {
        JDialog dlg = new JDialog(this, "Chi tiết: " + dd.getTenDoDung(), true);
        dlg.setSize(680, 480);
        dlg.setLocationRelativeTo(this);
        dlg.setLayout(new BorderLayout(12, 12));

        JPanel pTop = new JPanel(new BorderLayout(15, 10));
        pTop.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        JLabel lblAnh = new JLabel();
        lblAnh.setPreferredSize(new Dimension(210, 190));
        lblAnh.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        lblAnh.setHorizontalAlignment(SwingConstants.CENTER);
        ImageHelper.hienThiAnh(dd.getHinhAnh(), lblAnh);

        JTextArea txtInfo = new JTextArea();
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtInfo.setBackground(dlg.getBackground());
        txtInfo.setText("Tên đồ dùng: " + dd.getTenDoDung() + "\nDanh mục: " + dd.getTenDanhMuc()
            + "\nChủ sở hữu: " + dd.getTenChuSoHuu() + "\nHình thức: " + formatTrangThai(dd.getHinhThuc())
            + "\nGiá thuê: " + formatTien(dd.getGiaThue()) + "\nTrạng thái: " + formatTrangThai(dd.getTrangThai())
            + "\n\nMô tả:\n" + (dd.getMoTa() == null || dd.getMoTa().isEmpty() ? "Không có mô tả" : dd.getMoTa()));

        pTop.add(lblAnh, BorderLayout.WEST);
        pTop.add(new JScrollPane(txtInfo), BorderLayout.CENTER);

        DefaultTableModel modelDg = new DefaultTableModel(new String[]{"Người đánh giá", "Số sao", "Nhận xét", "Thời gian"}, 0);
        try {
            for (DanhGia dg : tkDao.layDanhGiaTheoDoDung(dd.getMaDd())) {
                modelDg.addRow(new Object[]{dg.getTenNguoiDanhGia(), dg.getSoSao() + " ★", dg.getNhanXet(), dg.getNgayDanhGia()});
            }
        } catch (Exception ignored) {}

        JTable tblDg = new JTable(modelDg);
        tblDg.setRowHeight(24);
        JScrollPane spDg = new JScrollPane(tblDg);
        spDg.setBorder(BorderFactory.createTitledBorder("Đánh giá từ sinh viên"));

        JButton btnDong = new JButton("Đóng");
        btnDong.addActionListener(e -> dlg.dispose());
        JPanel pBot = new JPanel();
        pBot.add(btnDong);

        dlg.add(pTop, BorderLayout.NORTH);
        dlg.add(spDg, BorderLayout.CENTER);
        dlg.add(pBot, BorderLayout.SOUTH);
        dlg.setVisible(true);
    }

    private JPanel taoTabDoDungCuaToi() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel pnlForm = new JPanel(new GridLayout(4, 4, 8, 8));
        JTextField txtTen = new JTextField();
        cboDmForm = new JComboBox<>();
        JComboBox<String> cboHinhThuc = new JComboBox<>(new String[]{"CHO_MUON", "CHO_THUE"});
        JTextField txtGia = new JTextField("0");
        JTextField txtMoTa = new JTextField();
        JComboBox<String> cboTrangThai = new JComboBox<>(new String[]{"SAN_SANG", "DA_AN"});
        JLabel lblAnh = new JLabel("Chưa chọn ảnh", SwingConstants.CENTER);
        JButton btnChonAnh = new JButton("Chọn ảnh đồ dùng");

        pnlForm.add(new JLabel("Tên đồ dùng:")); pnlForm.add(txtTen);
        pnlForm.add(new JLabel("Danh mục:"));    pnlForm.add(cboDmForm);
        pnlForm.add(new JLabel("Hình thức:"));   pnlForm.add(cboHinhThuc);
        pnlForm.add(new JLabel("Giá thuê/ngày:")); pnlForm.add(txtGia);
        pnlForm.add(new JLabel("Mô tả:"));       pnlForm.add(txtMoTa);
        pnlForm.add(new JLabel("Trạng thái:"));  pnlForm.add(cboTrangThai);
        pnlForm.add(btnChonAnh);                 pnlForm.add(lblAnh);

        modelCuaToi = new DefaultTableModel(new String[]{"Mã", "Tên đồ dùng", "Danh mục", "Hình thức", "Giá thuê", "Trạng thái"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tbl = new JTable(modelCuaToi);
        tbl.setRowHeight(26);

        JPanel pnlBtn = new JPanel();
        JButton btnThem = new JButton("Thêm đồ dùng");
        JButton btnSua = new JButton("Cập nhật");
        JButton btnAn = new JButton("Ẩn tin đăng");
        pnlBtn.add(btnThem); pnlBtn.add(btnSua); pnlBtn.add(btnAn);

        btnChonAnh.addActionListener(e -> {
            String path = ImageHelper.chonVaLuuAnh(this);
            if (path != null) { pathAnhDoDung = path; lblAnh.setText(path); }
        });

        tbl.getSelectionModel().addListSelectionListener(e -> {
            int row = tbl.getSelectedRow();
            if (row >= 0 && dsCuaToi != null && row < dsCuaToi.size()) {
                DoDung dd = dsCuaToi.get(row);
                txtTen.setText(dd.getTenDoDung());
                txtGia.setText(String.valueOf((long) dd.getGiaThue()));
                txtMoTa.setText(dd.getMoTa());
                cboHinhThuc.setSelectedItem(dd.getHinhThuc());
                pathAnhDoDung = dd.getHinhAnh();
                lblAnh.setText(pathAnhDoDung == null || pathAnhDoDung.isEmpty() ? "Chưa có ảnh" : pathAnhDoDung);
            }
        });

        btnThem.addActionListener(e -> {
            try {
                DoDung dd = new DoDung();
                dd.setMaChuSoHuu(SessionManager.currentUser.getMaNd());
                dd.setMaDm(((DanhMuc) cboDmForm.getSelectedItem()).getMaDm());
                dd.setTenDoDung(txtTen.getText().trim());
                dd.setHinhThuc(cboHinhThuc.getSelectedItem().toString());
                dd.setGiaThue(Double.parseDouble(txtGia.getText().trim()));
                dd.setMoTa(txtMoTa.getText().trim());
                dd.setHinhAnh(pathAnhDoDung);
                controller.luuDoDung(dd, true);
                JOptionPane.showMessageDialog(this, "Đã đăng đồ dùng thành công!");
                taiLaiTatCaDuLieu();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSua.addActionListener(e -> {
            int row = tbl.getSelectedRow();
            if (row < 0) return;
            try {
                DoDung dd = dsCuaToi.get(row);
                dd.setMaDm(((DanhMuc) cboDmForm.getSelectedItem()).getMaDm());
                dd.setTenDoDung(txtTen.getText().trim());
                dd.setHinhThuc(cboHinhThuc.getSelectedItem().toString());
                dd.setGiaThue(Double.parseDouble(txtGia.getText().trim()));
                dd.setMoTa(txtMoTa.getText().trim());
                dd.setTrangThai(cboTrangThai.getSelectedItem().toString());
                dd.setHinhAnh(pathAnhDoDung);
                controller.luuDoDung(dd, false);
                JOptionPane.showMessageDialog(this, "Đã cập nhật đồ dùng!");
                taiLaiTatCaDuLieu();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnAn.addActionListener(e -> {
            int row = tbl.getSelectedRow();
            if (row < 0) return;
            try {
                ddDao.anDoDung(dsCuaToi.get(row).getMaDd());
                taiLaiTatCaDuLieu();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        p.add(pnlForm, BorderLayout.NORTH);
        p.add(new JScrollPane(tbl), BorderLayout.CENTER);
        p.add(pnlBtn, BorderLayout.SOUTH);
        return p;
    }

    private JPanel taoTabGiaoDich() {
        JPanel p = new JPanel(new GridLayout(2, 1, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel pTop = new JPanel(new BorderLayout());
        pTop.setBorder(BorderFactory.createTitledBorder("Yêu cầu mượn/thuê gửi đến đồ dùng của tôi"));
        modelYeuCauDen = new DefaultTableModel(new String[]{"Mã GD", "Đồ dùng", "Người mượn", "Từ ngày", "Đến ngày", "Gia hạn đề xuất", "Phạt quá hạn", "Trạng thái"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblDen = new JTable(modelYeuCauDen);
        tblDen.setRowHeight(25);

        JPanel btnTop = new JPanel();
        JButton btnDuyet = new JButton("Chấp nhận");
        JButton btnTuChoi = new JButton("Từ chối");
        JButton btnGiaoDo = new JButton("Xác nhận giao đồ");
        JButton btnDuyetGiaHan = new JButton("Duyệt gia hạn");
        JButton btnHoanTra = new JButton("Xác nhận hoàn trả");
        btnTop.add(btnDuyet); btnTop.add(btnTuChoi); btnTop.add(btnGiaoDo); btnTop.add(btnDuyetGiaHan); btnTop.add(btnHoanTra);

        btnDuyet.addActionListener(e -> xuLyChuDo(tblDen, "DA_DUYET", null));
        btnTuChoi.addActionListener(e -> xuLyChuDo(tblDen, "TU_CHOI", null));
        btnGiaoDo.addActionListener(e -> xuLyChuDo(tblDen, "DANG_MUON", "DANG_GIAO_DICH"));
        btnHoanTra.addActionListener(e -> xuLyChuDo(tblDen, "HOAN_THANH", "SAN_SANG"));
        btnDuyetGiaHan.addActionListener(e -> {
            int row = tblDen.getSelectedRow();
            if (row < 0) return;
            try {
                gdDao.duyetGiaHan(dsYeuCauDen.get(row).getMaGd(), true);
                taiLaiTatCaDuLieu();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        pTop.add(new JScrollPane(tblDen), BorderLayout.CENTER);
        pTop.add(btnTop, BorderLayout.SOUTH);

        JPanel pBot = new JPanel(new BorderLayout());
        pBot.setBorder(BorderFactory.createTitledBorder("Lịch sử đồ dùng tôi đi mượn / thuê"));
        modelToiMuon = new DefaultTableModel(new String[]{"Mã GD", "Đồ dùng", "Chủ sở hữu", "Từ ngày", "Đến ngày", "Phạt quá hạn", "Trạng thái"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblMuon = new JTable(modelToiMuon);
        tblMuon.setRowHeight(25);

        JPanel btnBot = new JPanel();
        JButton btnGiaHan = new JButton("Yêu cầu gia hạn");
        JButton btnDanhGia = new JButton("Đánh giá sau hoàn thành");
        btnBot.add(btnGiaHan); btnBot.add(btnDanhGia);

        btnGiaHan.addActionListener(e -> {
            int row = tblMuon.getSelectedRow();
            if (row < 0) return;
            JSpinner spMoi = new JSpinner(new SpinnerDateModel());
            spMoi.setEditor(new JSpinner.DateEditor(spMoi, "yyyy-MM-dd"));
            if (JOptionPane.showConfirmDialog(this, new Object[]{"Chọn ngày kết thúc mới:", spMoi}, "Gia hạn", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    String ngayMoi = new SimpleDateFormat("yyyy-MM-dd").format((java.util.Date) spMoi.getValue());
                    gdDao.xinGiaHan(dsToiMuon.get(row).getMaGd(), Date.valueOf(ngayMoi));
                    taiLaiTatCaDuLieu();
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Lỗi ngày gia hạn: " + ex.getMessage()); }
            }
        });

        btnDanhGia.addActionListener(e -> {
            int row = tblMuon.getSelectedRow();
            if (row < 0) return;
            GiaoDich gd = dsToiMuon.get(row);
            if (!"HOAN_THANH".equals(gd.getTrangThai())) {
                JOptionPane.showMessageDialog(this, "Chỉ được đánh giá khi giao dịch đã Hoàn thành!");
                return;
            }
            JComboBox<Integer> cboSao = new JComboBox<>(new Integer[]{5, 4, 3, 2, 1});
            JTextField txtNhanXet = new JTextField();
            if (JOptionPane.showConfirmDialog(this, new Object[]{"Số sao:", cboSao, "Nhận xét:", txtNhanXet}, "Đánh giá đồ dùng", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                try {
                    tkDao.themDanhGia(gd.getMaGd(), gd.getMaDd(), SessionManager.currentUser.getMaNd(), (int) cboSao.getSelectedItem(), txtNhanXet.getText());
                    JOptionPane.showMessageDialog(this, "Cảm ơn bạn đã đánh giá!");
                } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Giao dịch này đã được đánh giá trước đó!"); }
            }
        });

        pBot.add(new JScrollPane(tblMuon), BorderLayout.CENTER);
        pBot.add(btnBot, BorderLayout.SOUTH);

        p.add(pTop);
        p.add(pBot);
        return p;
    }

    private void xuLyChuDo(JTable tbl, String ttGd, String ttDd) {
        int row = tbl.getSelectedRow();
        if (row < 0) return;
        GiaoDich gd = dsYeuCauDen.get(row);
        try {
            gdDao.capNhatTrangThaiGiaoDich(gd.getMaGd(), gd.getMaDd(), ttGd, ttDd);
            taiLaiTatCaDuLieu();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private JPanel taoTabThongKe() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel pCards = new JPanel(new GridLayout(1, 4, 15, 15));
        lblStatTongDo = new JLabel("Tổng đồ dùng: 0", SwingConstants.CENTER);
        lblStatTongGd = new JLabel("Tổng giao dịch: 0", SwingConstants.CENTER);
        lblStatDangMuon = new JLabel("Đang mượn: 0", SwingConstants.CENTER);
        lblStatQuaHan = new JLabel("Quá hạn: 0", SwingConstants.CENTER);
        for (JLabel l : new JLabel[]{lblStatTongDo, lblStatTongGd, lblStatDangMuon, lblStatQuaHan}) {
            l.setFont(new Font("Segoe UI", Font.BOLD, 15));
            l.setPreferredSize(new Dimension(180, 55));
            l.setBorder(BorderFactory.createLineBorder(new Color(180, 200, 225)));
            pCards.add(l);
        }

        modelTopDoDung = new DefaultTableModel(new String[]{"Tên đồ dùng", "Hình thức", "Số lượt mượn/thuê"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblTop = new JTable(modelTopDoDung);
        tblTop.setRowHeight(25);
        JScrollPane sp = new JScrollPane(tblTop);
        sp.setBorder(BorderFactory.createTitledBorder("Bảng xếp hạng đồ dùng được mượn / thuê nhiều nhất"));

        pnlBieuDo = taoBieuDoTopDoDung();
        pnlBieuDo.setBorder(BorderFactory.createTitledBorder("Biểu đồ trực quan lượt mượn / thuê"));
        pnlBieuDo.setPreferredSize(new Dimension(800, 230));

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, sp, pnlBieuDo);
        split.setResizeWeight(0.5);

        JButton btnExport = new JButton("Xuất báo cáo Excel (CSV)");
        btnExport.addActionListener(e -> xuatTableRaCSV(tblTop, "ThongKe_DoDung_PhoBien.csv"));
        JPanel pBot = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pBot.add(btnExport);

        p.add(pCards, BorderLayout.NORTH);
        p.add(split, BorderLayout.CENTER);
        p.add(pBot, BorderLayout.SOUTH);
        return p;
    }

    private JPanel taoBieuDoTopDoDung() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (modelTopDoDung == null || modelTopDoDung.getRowCount() == 0) return;
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int rows = modelTopDoDung.getRowCount();
                int maxVal = 1;
                for (int i = 0; i < rows; i++) {
                    int val = Integer.parseInt(modelTopDoDung.getValueAt(i, 2).toString());
                    if (val > maxVal) maxVal = val;
                }

                int width = getWidth();
                int height = getHeight();
                int barWidth = Math.min(80, Math.max(30, (width - 100) / rows - 25));
                int startX = 50;

                for (int i = 0; i < rows; i++) {
                    String ten = modelTopDoDung.getValueAt(i, 0).toString();
                    if (ten.length() > 14) ten = ten.substring(0, 14) + "...";
                    int val = Integer.parseInt(modelTopDoDung.getValueAt(i, 2).toString());

                    int barHeight = (int) ((double) val / maxVal * (height - 85));
                    int x = startX + i * (barWidth + 25);
                    int y = height - 40 - barHeight;

                    g2.setColor(new Color(52, 120, 246));
                    g2.fillRoundRect(x, y, barWidth, barHeight, 8, 8);

                    g2.setColor(Color.DARK_GRAY);
                    g2.drawString(val + " lượt", x + 8, y - 6);
                    g2.drawString(ten, x, height - 20);
                }
            }
        };
    }

    private JPanel taoTabHoSoCaNhan() {
        JPanel p = new JPanel(new GridLayout(1, 2, 20, 20));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        NguoiDung u = SessionManager.currentUser;
        JPanel pInfo = new JPanel(new GridLayout(6, 2, 8, 8));
        pInfo.setBorder(BorderFactory.createTitledBorder("Thông tin cá nhân"));
        JTextField txtHoTen = new JTextField(u.getHoTen());
        JTextField txtSdt = new JTextField(u.getSoDienThoai());
        JLabel lblAvatar = new JLabel();
        ImageHelper.hienThiAnh(pathAnhDaiDien, lblAvatar);
        JButton btnAnh = new JButton("Đổi ảnh đại diện");
        JButton btnLuu = new JButton("Lưu thông tin");

        pInfo.add(new JLabel("Mã SV:"));      pInfo.add(new JLabel(u.getMaSv()));
        pInfo.add(new JLabel("Email:"));      pInfo.add(new JLabel(u.getEmail()));
        pInfo.add(new JLabel("Họ và tên:"));  pInfo.add(txtHoTen);
        pInfo.add(new JLabel("Điện thoại:")); pInfo.add(txtSdt);
        pInfo.add(btnAnh);                    pInfo.add(lblAvatar);
        pInfo.add(new JLabel());              pInfo.add(btnLuu);

        btnAnh.addActionListener(e -> {
            String path = ImageHelper.chonVaLuuAnh(this);
            if (path != null) { pathAnhDaiDien = path; ImageHelper.hienThiAnh(path, lblAvatar); }
        });
        btnLuu.addActionListener(e -> {
            try {
                u.setHoTen(txtHoTen.getText().trim());
                u.setSoDienThoai(txtSdt.getText().trim());
                u.setAnhDaiDien(pathAnhDaiDien);
                ndDao.capNhatThongTin(u);
                JOptionPane.showMessageDialog(this, "Đã cập nhật hồ sơ!");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        JPanel pPass = new JPanel(new GridLayout(4, 2, 8, 8));
        pPass.setBorder(BorderFactory.createTitledBorder("Đổi mật khẩu"));
        JPasswordField txtCu = new JPasswordField();
        JPasswordField txtMoi = new JPasswordField();
        JPasswordField txtXacNhan = new JPasswordField();
        JButton btnDoiMk = new JButton("Xác nhận đổi mật khẩu");

        pPass.add(new JLabel("Mật khẩu cũ:"));     pPass.add(txtCu);
        pPass.add(new JLabel("Mật khẩu mới:"));    pPass.add(txtMoi);
        pPass.add(new JLabel("Nhập lại MK mới:")); pPass.add(txtXacNhan);
        pPass.add(new JLabel());                   pPass.add(btnDoiMk);

        btnDoiMk.addActionListener(e -> {
            try {
                String moi = new String(txtMoi.getPassword());
                if (!moi.equals(new String(txtXacNhan.getPassword()))) throw new Exception("Mật khẩu mới không khớp!");
                ndDao.doiMatKhau(u.getMaNd(), new String(txtCu.getPassword()), moi);
                JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE); }
        });

        p.add(pInfo);
        p.add(pPass);
        return p;
    }

    private JPanel taoTabAdmin() {
        JTabbedPane subTabs = new JTabbedPane();

        JPanel pUser = new JPanel(new BorderLayout(8, 8));
        pUser.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        modelUserAdmin = new DefaultTableModel(new String[]{"ID", "Mã SV", "Họ tên", "Email", "Vai trò (1:Admin, 2:User)", "Trạng thái"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblUser = new JTable(modelUserAdmin);
        tblUser.setRowHeight(25);

        JPanel pBtnUser = new JPanel();
        JButton btnKhoa = new JButton("Khóa tài khoản");
        JButton btnMoKhoa = new JButton("Mở khóa");
        JButton btnLenAdmin = new JButton("Cấp quyền Admin");
        JButton btnVeUser = new JButton("Hạ về User");
        pBtnUser.add(btnKhoa); pBtnUser.add(btnMoKhoa); pBtnUser.add(btnLenAdmin); pBtnUser.add(btnVeUser);

        btnKhoa.addActionListener(e -> capNhatUserAdmin(tblUser, "BI_KHOA", -1));
        btnMoKhoa.addActionListener(e -> capNhatUserAdmin(tblUser, "HOAT_DONG", -1));
        btnLenAdmin.addActionListener(e -> capNhatUserAdmin(tblUser, null, 1));
        btnVeUser.addActionListener(e -> capNhatUserAdmin(tblUser, null, 2));

        pUser.add(new JScrollPane(tblUser), BorderLayout.CENTER);
        pUser.add(pBtnUser, BorderLayout.SOUTH);

        JPanel pDm = new JPanel(new BorderLayout(8, 8));
        pDm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JPanel pFormDm = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtTenDm = new JTextField(25);
        JButton btnThemDm = new JButton("Thêm danh mục");
        JButton btnSuaDm = new JButton("Sửa tên");
        JButton btnXoaDm = new JButton("Xóa danh mục");
        pFormDm.add(new JLabel("Tên danh mục:"));
        pFormDm.add(txtTenDm);
        pFormDm.add(btnThemDm);
        pFormDm.add(btnSuaDm);
        pFormDm.add(btnXoaDm);

        modelDanhMucAdmin = new DefaultTableModel(new String[]{"Mã danh mục", "Tên danh mục"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblDm = new JTable(modelDanhMucAdmin);
        tblDm.setRowHeight(25);

        tblDm.getSelectionModel().addListSelectionListener(e -> {
            int row = tblDm.getSelectedRow();
            if (row >= 0) txtTenDm.setText(modelDanhMucAdmin.getValueAt(row, 1).toString());
        });

        btnThemDm.addActionListener(e -> {
            try {
                if (txtTenDm.getText().trim().isEmpty()) throw new Exception("Nhập tên danh mục!");
                dmDao.them(txtTenDm.getText().trim());
                LogHelper.ghiNhatKy("Thêm danh mục", txtTenDm.getText().trim());
                txtTenDm.setText("");
                taiLaiTatCaDuLieu();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        btnSuaDm.addActionListener(e -> {
            int row = tblDm.getSelectedRow();
            if (row < 0) return;
            try {
                int maDm = (int) modelDanhMucAdmin.getValueAt(row, 0);
                dmDao.sua(maDm, txtTenDm.getText().trim());
                LogHelper.ghiNhatKy("Sửa danh mục", "ID=" + maDm + " -> " + txtTenDm.getText().trim());
                taiLaiTatCaDuLieu();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
        });

        btnXoaDm.addActionListener(e -> {
            int row = tblDm.getSelectedRow();
            if (row < 0) return;
            try {
                int maDm = (int) modelDanhMucAdmin.getValueAt(row, 0);
                dmDao.xoa(maDm);
                LogHelper.ghiNhatKy("Xóa danh mục", "ID=" + maDm);
                txtTenDm.setText("");
                taiLaiTatCaDuLieu();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Không thể xóa danh mục đang có đồ dùng!"); }
        });

        pDm.add(pFormDm, BorderLayout.NORTH);
        pDm.add(new JScrollPane(tblDm), BorderLayout.CENTER);

        JPanel pLog = new JPanel(new BorderLayout(8, 8));
        pLog.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        modelNhatKy = new DefaultTableModel(new String[]{"Mã NK", "Người thực hiện", "Hành động", "Mô tả", "Thời gian"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tblLog = new JTable(modelNhatKy);
        tblLog.setRowHeight(24);
        JButton btnExportLog = new JButton("Xuất nhật ký (CSV)");
        btnExportLog.addActionListener(e -> xuatTableRaCSV(tblLog, "NhatKy_HeThong.csv"));
        JPanel pLogBot = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pLogBot.add(btnExportLog);

        pLog.add(new JScrollPane(tblLog), BorderLayout.CENTER);
        pLog.add(pLogBot, BorderLayout.SOUTH);

        subTabs.addTab("Tài khoản & Phân quyền", pUser);
        subTabs.addTab("Danh mục đồ dùng", pDm);
        subTabs.addTab("Nhật ký hệ thống", pLog);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(subTabs, BorderLayout.CENTER);
        return wrapper;
    }

    private void capNhatUserAdmin(JTable tbl, String trangThaiMoi, int roleMoi) {
        int row = tbl.getSelectedRow();
        if (row < 0) return;
        int id = (int) modelUserAdmin.getValueAt(row, 0);
        int roleHienTai = (int) modelUserAdmin.getValueAt(row, 4);
        String ttHienTai = modelUserAdmin.getValueAt(row, 5).toString();
        try {
            ndDao.capNhatTrangThaiVaQuyen(id, trangThaiMoi != null ? trangThaiMoi : ttHienTai, roleMoi != -1 ? roleMoi : roleHienTai);
            taiLaiTatCaDuLieu();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void taiLaiTatCaDuLieu() {
        try {
            List<DanhMuc> dsDm = dmDao.layTatCa();
            cboDmFilter.removeAllItems();
            cboDmFilter.addItem(new DanhMuc(0, "Tất cả danh mục"));
            cboDmForm.removeAllItems();
            for (DanhMuc dm : dsDm) {
                cboDmFilter.addItem(dm);
                cboDmForm.addItem(dm);
            }

            dsKhamPha = ddDao.timKiemVaLoc("", 0, "TAT_CA", null, true);
            doDuLieuKhamPha();

            dsCuaToi = ddDao.layDoDungCuaToi(SessionManager.currentUser.getMaNd());
            modelCuaToi.setRowCount(0);
            for (DoDung d : dsCuaToi) {
                modelCuaToi.addRow(new Object[]{
                    d.getMaDd(), d.getTenDoDung(), d.getTenDanhMuc(),
                    formatTrangThai(d.getHinhThuc()), formatTien(d.getGiaThue()), formatTrangThai(d.getTrangThai())
                });
            }

            dsYeuCauDen = gdDao.layYeuCauChoChuDo(SessionManager.currentUser.getMaNd());
            modelYeuCauDen.setRowCount(0);
            for (GiaoDich g : dsYeuCauDen) {
                modelYeuCauDen.addRow(new Object[]{
                    g.getMaGd(), g.getTenDoDung(), g.getTenNguoiMuon(),
                    g.getNgayBatDau(), g.getNgayKetThuc(), g.getNgayGiaHanDeXuat(),
                    tinhTienPhatQuaHan(g), formatTrangThai(g.getTrangThai())
                });
            }

            dsToiMuon = gdDao.layGiaoDichNguoiMuon(SessionManager.currentUser.getMaNd());
            modelToiMuon.setRowCount(0);
            for (GiaoDich g : dsToiMuon) {
                modelToiMuon.addRow(new Object[]{
                    g.getMaGd(), g.getTenDoDung(), g.getTenChuDo(),
                    g.getNgayBatDau(), g.getNgayKetThuc(),
                    tinhTienPhatQuaHan(g), formatTrangThai(g.getTrangThai())
                });
            }

            int[] stats = tkDao.layThongKeTongQuan();
            lblStatTongDo.setText("Tổng đồ dùng: " + stats[0]);
            lblStatTongGd.setText("Tổng giao dịch: " + stats[1]);
            lblStatDangMuon.setText("Đang mượn: " + stats[2]);
            lblStatQuaHan.setText("Quá hạn: " + stats[3]);

            modelTopDoDung.setRowCount(0);
            for (Object[] r : tkDao.layTopDoDungNhieuLuot()) {
                modelTopDoDung.addRow(new Object[]{r[0], formatTrangThai(r[1].toString()), r[2]});
            }
            if (pnlBieuDo != null) pnlBieuDo.repaint();

            if (SessionManager.isAdmin()) {
                modelUserAdmin.setRowCount(0);
                for (NguoiDung u : ndDao.layTatCa()) {
                    modelUserAdmin.addRow(new Object[]{u.getMaNd(), u.getMaSv(), u.getHoTen(), u.getEmail(), u.getMaVaiTro(), formatTrangThai(u.getTrangThai())});
                }
                modelDanhMucAdmin.setRowCount(0);
                for (DanhMuc dm : dsDm) {
                    modelDanhMucAdmin.addRow(new Object[]{dm.getMaDm(), dm.getTenDm()});
                }
                modelNhatKy.setRowCount(0);
                for (NhatKy nk : nkDao.layTatCa()) {
                    modelNhatKy.addRow(new Object[]{nk.getMaNk(), nk.getHoTenNguoiDung(), nk.getHanhDong(), nk.getMoTa(), nk.getThoiGian()});
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void doDuLieuKhamPha() {
        modelKhamPha.setRowCount(0);
        for (DoDung d : dsKhamPha) {
            modelKhamPha.addRow(new Object[]{
                d.getMaDd(), d.getTenDoDung(), d.getTenDanhMuc(), d.getTenChuSoHuu(),
                formatTrangThai(d.getHinhThuc()), formatTien(d.getGiaThue()), formatTrangThai(d.getTrangThai())
            });
        }
    }

    private void xuatTableRaCSV(JTable table, String defaultFileName) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new File(defaultFileName));
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (PrintWriter pw = new PrintWriter(chooser.getSelectedFile(), StandardCharsets.UTF_8)) {
                pw.print('\uFEFF');
                for (int c = 0; c < table.getColumnCount(); c++) {
                    pw.print(table.getColumnName(c) + (c < table.getColumnCount() - 1 ? "," : "\n"));
                }
                for (int r = 0; r < table.getRowCount(); r++) {
                    for (int c = 0; c < table.getColumnCount(); c++) {
                        Object val = table.getValueAt(r, c);
                        pw.print("\"" + (val == null ? "" : val.toString()) + "\"" + (c < table.getColumnCount() - 1 ? "," : "\n"));
                    }
                }
                JOptionPane.showMessageDialog(this, "Xuất báo cáo thành công!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi xuất file: " + ex.getMessage());
            }
        }
    }

    private String formatTien(double gia) {
        if (gia <= 0) return "Miễn phí";
        return new DecimalFormat("#,###").format(gia) + " VNĐ/ngày";
    }

    private String formatTrangThai(String code) {
        if (code == null) return "";
        return switch (code) {
            case "CHO_MUON" -> "Cho mượn";
            case "CHO_THUE" -> "Cho thuê";
            case "SAN_SANG" -> "Sẵn sàng";
            case "DANG_GIAO_DICH" -> "Đang giao dịch";
            case "DA_AN" -> "Đã ẩn";
            case "CHO_DUYET" -> "Chờ duyệt";
            case "DA_DUYET" -> "Đã duyệt";
            case "TU_CHOI" -> "Từ chối";
            case "DANG_MUON" -> "Đang mượn/thuê";
            case "CHO_GIA_HAN" -> "Chờ gia hạn";
            case "QUA_HAN" -> "Quá hạn trả";
            case "HOAN_THANH" -> "Hoàn thành";
            case "HOAT_DONG" -> "Hoạt động";
            case "BI_KHOA" -> "Bị khóa";
            default -> code;
        };
    }

    private long tinhSoNgay(Date tu, Date den) {
        long diff = den.getTime() - tu.getTime();
        long days = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
        return Math.max(1, days + 1);
    }

    private String tinhTienPhatQuaHan(GiaoDich g) {
        if (!"QUA_HAN".equals(g.getTrangThai()) || g.getNgayKetThuc() == null) return "0 VNĐ";
        long diff = System.currentTimeMillis() - g.getNgayKetThuc().getTime();
        long soNgay = Math.max(1, TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS));
        return new DecimalFormat("#,###").format(soNgay * 10000) + " VNĐ (" + soNgay + " ngày)";
    }
}
// END OF MAINFRAME
