package com.bda;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.UIManager;

public class InicioSesion extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(InicioSesion.class.getName());

    public InicioSesion() {
        initComponents();
        JtxtCorreoIniciarSesion.setText("");
        JpwsfContraseñaIniciarSesion.setText("");
        JbtnInciarSesion.addActionListener(e -> iniciar());
        getRootPane().setDefaultButton(JbtnInciarSesion);
        setTitle("Spotifi - Inicio de sesion");
        setLocationRelativeTo(null);
    }

    private void iniciar() {
        try {
            var usuario = new com.bda.service.UsuarioService().iniciarSesionDTO(
                JtxtCorreoIniciarSesion.getText(), new String(JpwsfContraseñaIniciarSesion.getPassword()));
            new PantallaPrincipal(usuario).setVisible(true);
            dispose();
        } catch (RuntimeException e) {
            javax.swing.JOptionPane.showMessageDialog(this, e.getMessage(), "Inicio de sesion", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        JpnlFondoIniciarSesion = new javax.swing.JPanel();
        JpnlIniciarSesion = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                java.awt.Graphics2D g2 = (java.awt.Graphics2D) g.create();

                g2.setRenderingHint(
                    java.awt.RenderingHints.KEY_ANTIALIASING,
                    java.awt.RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.dispose();
            }
        };
        JlblTituloIniciarSesion = new javax.swing.JLabel();
        JlblCorreoIniciarSesion = new javax.swing.JLabel();
        JlblContraseñaIniciarSesion = new javax.swing.JLabel();
        JtxtCorreoIniciarSesion = new javax.swing.JTextField();
        JpwsfContraseñaIniciarSesion = new javax.swing.JPasswordField();
        JbtnInciarSesion = new javax.swing.JButton();
        JlblNoTienesCuentaIniciarSesion = new javax.swing.JLabel();
        JlblRegistrarseInciarSesion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Registro Spotifi");

        JpnlFondoIniciarSesion.setBackground(new java.awt.Color(24, 24, 27));
        JpnlFondoIniciarSesion.setForeground(new java.awt.Color(24, 24, 27));
        JpnlFondoIniciarSesion.setLayout(new java.awt.GridBagLayout());

        JpnlIniciarSesion.setBackground(new java.awt.Color(39, 39, 47));
        JpnlIniciarSesion.setForeground(new java.awt.Color(39, 39, 47));

        JlblTituloIniciarSesion.setFont(new java.awt.Font("Segoe UI", 1, 28));
        JlblTituloIniciarSesion.setForeground(new java.awt.Color(199, 125, 255));
        JlblTituloIniciarSesion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JlblTituloIniciarSesion.setText("Iniciar Sesion");

        JlblCorreoIniciarSesion.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblCorreoIniciarSesion.setForeground(new java.awt.Color(255, 255, 255));
        JlblCorreoIniciarSesion.setText("Correo:");

        JlblContraseñaIniciarSesion.setBackground(new java.awt.Color(255, 255, 255));
        JlblContraseñaIniciarSesion.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblContraseñaIniciarSesion.setForeground(new java.awt.Color(255, 255, 255));
        JlblContraseñaIniciarSesion.setText("Contraseña:");

        JtxtCorreoIniciarSesion.setBackground(new java.awt.Color(24, 24, 27));
        JtxtCorreoIniciarSesion.setForeground(new java.awt.Color(161, 161, 170));
        JtxtCorreoIniciarSesion.setText("aaaa");
        JtxtCorreoIniciarSesion.setCaretColor(new java.awt.Color(161, 161, 170));
        JtxtCorreoIniciarSesion.setSelectionColor(new java.awt.Color(124, 58, 237));
        JtxtCorreoIniciarSesion.addActionListener(this::JtxtCorreoIniciarSesionActionPerformed);

        JpwsfContraseñaIniciarSesion.setBackground(new java.awt.Color(24, 24, 27));
        JpwsfContraseñaIniciarSesion.setForeground(new java.awt.Color(161, 161, 170));
        JpwsfContraseñaIniciarSesion.setText("jPasswordField1");
        JpwsfContraseñaIniciarSesion.setSelectionColor(new java.awt.Color(124, 58, 237));
        JpwsfContraseñaIniciarSesion.addActionListener(this::JpwsfContraseñaIniciarSesionActionPerformed);

        JbtnInciarSesion.setBackground(new java.awt.Color(124, 58, 237));
        JbtnInciarSesion.setForeground(new java.awt.Color(255, 255, 255));
        JbtnInciarSesion.setText("Iniciar Sesion");

        JlblNoTienesCuentaIniciarSesion.setBackground(new java.awt.Color(161, 161, 170));
        JlblNoTienesCuentaIniciarSesion.setForeground(new java.awt.Color(161, 161, 170));
        JlblNoTienesCuentaIniciarSesion.setText("¿No tienes cuenta?");

        JlblRegistrarseInciarSesion.setForeground(new java.awt.Color(199, 125, 255));
        JlblRegistrarseInciarSesion.setText("Registrarse");
        JlblRegistrarseInciarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JlblRegistrarseInciarSesionMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout JpnlIniciarSesionLayout = new javax.swing.GroupLayout(JpnlIniciarSesion);
        JpnlIniciarSesion.setLayout(JpnlIniciarSesionLayout);
        JpnlIniciarSesionLayout.setHorizontalGroup(
            JpnlIniciarSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlIniciarSesionLayout.createSequentialGroup()
                .addGroup(JpnlIniciarSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlIniciarSesionLayout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(JlblNoTienesCuentaIniciarSesion)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(JlblRegistrarseInciarSesion))
                    .addGroup(JpnlIniciarSesionLayout.createSequentialGroup()
                        .addGap(129, 129, 129)
                        .addGroup(JpnlIniciarSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JlblCorreoIniciarSesion)
                            .addComponent(JlblContraseñaIniciarSesion)
                            .addComponent(JtxtCorreoIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JpwsfContraseñaIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JbtnInciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(JpnlIniciarSesionLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(JlblTituloIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 389, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        JpnlIniciarSesionLayout.setVerticalGroup(
            JpnlIniciarSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlIniciarSesionLayout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(JlblTituloIniciarSesion)
                .addGap(55, 55, 55)
                .addComponent(JlblCorreoIniciarSesion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JtxtCorreoIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JlblContraseñaIniciarSesion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JpwsfContraseñaIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(JbtnInciarSesion)
                .addGap(32, 32, 32)
                .addGroup(JpnlIniciarSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblNoTienesCuentaIniciarSesion)
                    .addComponent(JlblRegistrarseInciarSesion))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 14;
        gridBagConstraints.ipady = 25;
        gridBagConstraints.insets = new java.awt.Insets(50, 70, 50, 70);
        JpnlFondoIniciarSesion.add(JpnlIniciarSesion, gridBagConstraints);

        getContentPane().add(JpnlFondoIniciarSesion, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void JtxtCorreoIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtCorreoIniciarSesionActionPerformed

    }//GEN-LAST:event_JtxtCorreoIniciarSesionActionPerformed

    private void JpwsfContraseñaIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JpwsfContraseñaIniciarSesionActionPerformed

    }//GEN-LAST:event_JpwsfContraseñaIniciarSesionActionPerformed

    private void JlblRegistrarseInciarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JlblRegistrarseInciarSesionMouseClicked
        new Registro().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_JlblRegistrarseInciarSesionMouseClicked

    public static void main(String args[]) {

        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">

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
FlatDarkLaf.setup();

UIManager.put("Button.arc", 15);
UIManager.put("Component.arc", 15);
UIManager.put("TextComponent.arc", 15);

        java.awt.EventQueue.invokeLater(() -> new InicioSesion().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton JbtnInciarSesion;
    private javax.swing.JLabel JlblContraseñaIniciarSesion;
    private javax.swing.JLabel JlblCorreoIniciarSesion;
    private javax.swing.JLabel JlblNoTienesCuentaIniciarSesion;
    private javax.swing.JLabel JlblRegistrarseInciarSesion;
    private javax.swing.JLabel JlblTituloIniciarSesion;
    private javax.swing.JPanel JpnlFondoIniciarSesion;
    private javax.swing.JPanel JpnlIniciarSesion;
    private javax.swing.JPasswordField JpwsfContraseñaIniciarSesion;
    private javax.swing.JTextField JtxtCorreoIniciarSesion;
    // End of variables declaration//GEN-END:variables
}
