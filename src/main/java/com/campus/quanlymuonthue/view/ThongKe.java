
package com.campus.quanlymuonthue.view;
public class ThongKe extends javax.swing.JFrame {
    public ThongKe() {
        initComponents();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jOptionPane1 = new javax.swing.JOptionPane();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        pnlTyLeDoDung = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        txtTieuDeChoMuon = new javax.swing.JLabel();
        txtTieuDeChoTang = new javax.swing.JLabel();
        progressChoMuon = new javax.swing.JProgressBar();
        progressChoTang = new javax.swing.JProgressBar();
        lblTyLeChoMuon = new javax.swing.JLabel();
        lblTyLeChoTang = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lblTieuDeTongGiaoDich = new javax.swing.JLabel();
        lblTongGiaoDich = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblTieuDeTongDoDung = new javax.swing.JLabel();
        lblTongDoDung = new javax.swing.JLabel();
        pnlTop5 = new javax.swing.JPanel();
        lblTitleTop5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstTopDoDung = new javax.swing.JList<>();
        jScrollPane2 = new javax.swing.JScrollPane();
        lstTopDoDung1 = new javax.swing.JList<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        jLabel1.setText("THỐNG KÊ HỆ THỐNG ");

        jLabel2.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel2.setText("Tổng quan hoạt động cho tặng và mượn đồ");

        pnlTyLeDoDung.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel5.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        jLabel5.setText("Phân loại đồ dùng");

        txtTieuDeChoMuon.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        txtTieuDeChoMuon.setText("Cho mượn");

        txtTieuDeChoTang.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        txtTieuDeChoTang.setText("Cho tặng");

        progressChoMuon.setForeground(new java.awt.Color(102, 102, 102));
        progressChoMuon.setValue(65);

        progressChoTang.setForeground(new java.awt.Color(102, 102, 102));
        progressChoTang.setToolTipText("");
        progressChoTang.setValue(35);

        lblTyLeChoMuon.setText("65%");

        lblTyLeChoTang.setText("35%");

        javax.swing.GroupLayout pnlTyLeDoDungLayout = new javax.swing.GroupLayout(pnlTyLeDoDung);
        pnlTyLeDoDung.setLayout(pnlTyLeDoDungLayout);
        pnlTyLeDoDungLayout.setHorizontalGroup(
            pnlTyLeDoDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTyLeDoDungLayout.createSequentialGroup()
                .addGroup(pnlTyLeDoDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlTyLeDoDungLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnlTyLeDoDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlTyLeDoDungLayout.createSequentialGroup()
                                .addComponent(txtTieuDeChoMuon)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblTyLeChoMuon, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(pnlTyLeDoDungLayout.createSequentialGroup()
                                .addComponent(txtTieuDeChoTang)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblTyLeChoTang, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTyLeDoDungLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(41, 41, 41))))
                    .addGroup(pnlTyLeDoDungLayout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(progressChoMuon, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTyLeDoDungLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(progressChoTang, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10))
        );
        pnlTyLeDoDungLayout.setVerticalGroup(
            pnlTyLeDoDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTyLeDoDungLayout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlTyLeDoDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTyLeChoMuon)
                    .addComponent(txtTieuDeChoMuon, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(1, 1, 1)
                .addComponent(progressChoMuon, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(pnlTyLeDoDungLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlTyLeDoDungLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(lblTyLeChoTang))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlTyLeDoDungLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtTieuDeChoTang)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(progressChoTang, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        lblTieuDeTongGiaoDich.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        lblTieuDeTongGiaoDich.setText("Tổng giao dịch");

        lblTongGiaoDich.setFont(new java.awt.Font("SansSerif", 0, 30)); // NOI18N
        lblTongGiaoDich.setText("50");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lblTongGiaoDich))
                    .addComponent(lblTieuDeTongGiaoDich))
                .addContainerGap(204, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTieuDeTongGiaoDich)
                .addGap(2, 2, 2)
                .addComponent(lblTongGiaoDich, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        lblTieuDeTongDoDung.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        lblTieuDeTongDoDung.setText("Tổng đồ dùng");

        lblTongDoDung.setFont(new java.awt.Font("SansSerif", 0, 30)); // NOI18N
        lblTongDoDung.setText("100");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lblTongDoDung))
                    .addComponent(lblTieuDeTongDoDung))
                .addContainerGap(204, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTieuDeTongDoDung)
                .addGap(2, 2, 2)
                .addComponent(lblTongDoDung, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pnlTop5.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        lblTitleTop5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblTitleTop5.setText("TOP 5 ĐỒ DÙNG ĐƯỢC MƯỢN HOẶC THUÊ NHIỀU NHẤT");

        lstTopDoDung.setBackground(java.awt.SystemColor.control);
        lstTopDoDung.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Máy tính cầm tay       ", "Bộ thước vẽ kỹ thuật", "Sách giáo trình        ", "Vợt cầu lông           ", "Quạt mini              " };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        lstTopDoDung.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                lstTopDoDungFocusGained(evt);
            }
        });
        jScrollPane1.setViewportView(lstTopDoDung);

        lstTopDoDung1.setBackground(java.awt.SystemColor.control);
        lstTopDoDung1.setBorder(null);
        lstTopDoDung1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "35%", "20%", "10%", "10%", "5%", " " };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(lstTopDoDung1);

        jLabel3.setText("Tên đồ dùng");

        jLabel4.setText("Tỷ lệ sử dụng");

        javax.swing.GroupLayout pnlTop5Layout = new javax.swing.GroupLayout(pnlTop5);
        pnlTop5.setLayout(pnlTop5Layout);
        pnlTop5Layout.setHorizontalGroup(
            pnlTop5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTop5Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63))
            .addGroup(pnlTop5Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
            .addGroup(pnlTop5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitleTop5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlTop5Layout.setVerticalGroup(
            pnlTop5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTop5Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lblTitleTop5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlTop5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlTop5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(41, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlTyLeDoDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pnlTop5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 243, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(59, 59, 59)
                .addComponent(jLabel1)
                .addGap(41, 41, 41)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(pnlTyLeDoDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlTop5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(252, 252, 252))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lstTopDoDungFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_lstTopDoDungFocusGained
        // TODO add your handling code here:
        
    }//GEN-LAST:event_lstTopDoDungFocusGained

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ThongKe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ThongKe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ThongKe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ThongKe.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ThongKe().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JOptionPane jOptionPane1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTieuDeTongDoDung;
    private javax.swing.JLabel lblTieuDeTongGiaoDich;
    private javax.swing.JLabel lblTitleTop5;
    private javax.swing.JLabel lblTongDoDung;
    private javax.swing.JLabel lblTongGiaoDich;
    private javax.swing.JLabel lblTyLeChoMuon;
    private javax.swing.JLabel lblTyLeChoTang;
    private javax.swing.JList<String> lstTopDoDung;
    private javax.swing.JList<String> lstTopDoDung1;
    private javax.swing.JPanel pnlTop5;
    private javax.swing.JPanel pnlTyLeDoDung;
    private javax.swing.JProgressBar progressChoMuon;
    private javax.swing.JProgressBar progressChoTang;
    private javax.swing.JLabel txtTieuDeChoMuon;
    private javax.swing.JLabel txtTieuDeChoTang;
    // End of variables declaration//GEN-END:variables
}
