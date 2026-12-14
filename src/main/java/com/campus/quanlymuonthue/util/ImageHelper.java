package com.campus.quanlymuonthue.util;

import java.awt.Image;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ImageHelper {
    public static String chonVaLuuAnh(java.awt.Component parent) {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Hình ảnh (JPG, PNG)", "jpg", "jpeg", "png"));
        if (chooser.showOpenDialog(parent) == JFileChooser.APPROVE_OPTION) {
            try {
                File srcFile = chooser.getSelectedFile();
                File dir = new File("images");
                if (!dir.exists()) dir.mkdirs();
                String fileName = System.currentTimeMillis() + "_" + srcFile.getName();
                Path destPath = Paths.get(dir.getAbsolutePath(), fileName);
                Files.copy(srcFile.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);
                return "images/" + fileName;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static void hienThiAnh(String path, JLabel label) {
        if (path == null || path.isEmpty() || !new File(path).exists()) {
            label.setIcon(null);
            label.setText("Chưa có ảnh");
            return;
        }
        ImageIcon icon = new ImageIcon(path);
        int w = label.getWidth() > 0 ? label.getWidth() : 140;
        int h = label.getHeight() > 0 ? label.getHeight() : 140;
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        label.setText("");
        label.setIcon(new ImageIcon(img));
    }
}
