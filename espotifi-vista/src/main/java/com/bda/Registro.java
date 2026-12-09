package com.bda;

import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;
public class Registro extends javax.swing.JFrame {
    private String rutaImagen = null;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Registro.class.getName());

    public Registro() {
        initComponents();
        JtxtfNombreRegistro.setText(""); JtxtCorreoRegistro.setText("");
        JpwsfContraseñaRegistro.setText(""); JpwsfConfirmarContraseñaRegistro.setText("");
        JbtnCrearCuentaRegistro.addActionListener(e -> registrar());
        getRootPane().setDefaultButton(JbtnCrearCuentaRegistro);
        setTitle("Spotifi - Registro");
        setLocationRelativeTo(null);
    }

    private void registrar() {
        try {
            if (!java.util.Arrays.equals(JpwsfContraseñaRegistro.getPassword(), JpwsfConfirmarContraseñaRegistro.getPassword()))
                throw new IllegalArgumentException("Las contraseñas no coinciden");
            new com.bda.service.UsuarioService().registrarDTO(JtxtfNombreRegistro.getText(), JtxtCorreoRegistro.getText(),
                new String(JpwsfContraseñaRegistro.getPassword()), Imagenes.guardar(rutaImagen));
            JOptionPane.showMessageDialog(this, "Cuenta creada correctamente");
            new InicioSesion().setVisible(true); dispose();
        } catch (Exception e) { JOptionPane.showMessageDialog(this, e.getMessage(), "Registro", JOptionPane.ERROR_MESSAGE); }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        JpnlFondoRegistro = new javax.swing.JPanel();
        JpnlRegistro = new javax.swing.JPanel() {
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
        JlblTituloRegistro = new javax.swing.JLabel();
        JlblNombreRegistro = new javax.swing.JLabel();
        JlblCorreoRegistro = new javax.swing.JLabel();
        JlblContraseñaRegistro = new javax.swing.JLabel();
        JtxtfNombreRegistro = new javax.swing.JTextField();
        JtxtCorreoRegistro = new javax.swing.JTextField();
        JpwsfContraseñaRegistro = new javax.swing.JPasswordField();
        JbtnCrearCuentaRegistro = new javax.swing.JButton();
        JlblYatienesCuentaRegistro = new javax.swing.JLabel();
        JlblIniciarSesionRegistro = new javax.swing.JLabel();
        lblImagen = new javax.swing.JLabel();
        JbtnSubirImagenRegistro = new javax.swing.JButton();
        JlblConfirmarContraseñaRegistro = new javax.swing.JLabel();
        JpwsfConfirmarContraseñaRegistro = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(24, 24, 27));
        setForeground(new java.awt.Color(24, 24, 27));

        JpnlFondoRegistro.setBackground(new java.awt.Color(24, 24, 27));
        JpnlFondoRegistro.setForeground(new java.awt.Color(24, 24, 27));
        JpnlFondoRegistro.setLayout(new java.awt.GridBagLayout());

        JpnlRegistro.setBackground(new java.awt.Color(39, 39, 47));
        JpnlRegistro.setForeground(new java.awt.Color(39, 39, 47));

        JlblTituloRegistro.setFont(new java.awt.Font("Segoe UI", 1, 28));
        JlblTituloRegistro.setForeground(new java.awt.Color(199, 125, 255));
        JlblTituloRegistro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        JlblTituloRegistro.setText("Registrate en Spotifi");

        JlblNombreRegistro.setBackground(new java.awt.Color(255, 255, 255));
        JlblNombreRegistro.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblNombreRegistro.setForeground(new java.awt.Color(255, 255, 255));
        JlblNombreRegistro.setText("Nombre:");

        JlblCorreoRegistro.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblCorreoRegistro.setForeground(new java.awt.Color(255, 255, 255));
        JlblCorreoRegistro.setText("Correo:");

        JlblContraseñaRegistro.setBackground(new java.awt.Color(255, 255, 255));
        JlblContraseñaRegistro.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblContraseñaRegistro.setForeground(new java.awt.Color(255, 255, 255));
        JlblContraseñaRegistro.setText("Contraseña:");

        JtxtfNombreRegistro.setBackground(new java.awt.Color(24, 24, 27));
        JtxtfNombreRegistro.setForeground(new java.awt.Color(161, 161, 170));
        JtxtfNombreRegistro.setText("aaaa");
        JtxtfNombreRegistro.setSelectionColor(new java.awt.Color(124, 58, 237));
        JtxtfNombreRegistro.addActionListener(this::JtxtfNombreRegistroActionPerformed);

        JtxtCorreoRegistro.setBackground(new java.awt.Color(24, 24, 27));
        JtxtCorreoRegistro.setForeground(new java.awt.Color(161, 161, 170));
        JtxtCorreoRegistro.setText("aaaa");
        JtxtCorreoRegistro.setCaretColor(new java.awt.Color(161, 161, 170));
        JtxtCorreoRegistro.setSelectionColor(new java.awt.Color(124, 58, 237));
        JtxtCorreoRegistro.addActionListener(this::JtxtCorreoRegistroActionPerformed);

        JpwsfContraseñaRegistro.setBackground(new java.awt.Color(24, 24, 27));
        JpwsfContraseñaRegistro.setForeground(new java.awt.Color(161, 161, 170));
        JpwsfContraseñaRegistro.setText("jPasswordField1");
        JpwsfContraseñaRegistro.setSelectionColor(new java.awt.Color(124, 58, 237));
        JpwsfContraseñaRegistro.addActionListener(this::JpwsfContraseñaRegistroActionPerformed);

        JbtnCrearCuentaRegistro.setBackground(new java.awt.Color(124, 58, 237));
        JbtnCrearCuentaRegistro.setForeground(new java.awt.Color(255, 255, 255));
        JbtnCrearCuentaRegistro.setText("Crear Cuenta");

        JlblYatienesCuentaRegistro.setBackground(new java.awt.Color(161, 161, 170));
        JlblYatienesCuentaRegistro.setForeground(new java.awt.Color(161, 161, 170));
        JlblYatienesCuentaRegistro.setText("¿Ya tienes cuenta?");

        JlblIniciarSesionRegistro.setForeground(new java.awt.Color(199, 125, 255));
        JlblIniciarSesionRegistro.setText("Inciar Sesion");
        JlblIniciarSesionRegistro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JlblIniciarSesionRegistroMouseClicked(evt);
            }
        });

        lblImagen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblImagen.setText("Imagen");
        lblImagen.setMinimumSize(new java.awt.Dimension(100, 100));
        lblImagen.setPreferredSize(new java.awt.Dimension(100, 100));

        JbtnSubirImagenRegistro.setBackground(new java.awt.Color(124, 58, 237));
        JbtnSubirImagenRegistro.setForeground(new java.awt.Color(255, 255, 255));
        JbtnSubirImagenRegistro.setText("Subir Imagen");
        JbtnSubirImagenRegistro.addActionListener(this::JbtnSubirImagenRegistroActionPerformed);

        JlblConfirmarContraseñaRegistro.setBackground(new java.awt.Color(255, 255, 255));
        JlblConfirmarContraseñaRegistro.setFont(new java.awt.Font("Segoe UI", 0, 14));
        JlblConfirmarContraseñaRegistro.setForeground(new java.awt.Color(255, 255, 255));
        JlblConfirmarContraseñaRegistro.setText("Confirmar Contraseña:");

        JpwsfConfirmarContraseñaRegistro.setBackground(new java.awt.Color(24, 24, 27));
        JpwsfConfirmarContraseñaRegistro.setForeground(new java.awt.Color(161, 161, 170));
        JpwsfConfirmarContraseñaRegistro.setText("jPasswordField1");
        JpwsfConfirmarContraseñaRegistro.setSelectionColor(new java.awt.Color(124, 58, 237));
        JpwsfConfirmarContraseñaRegistro.addActionListener(this::JpwsfConfirmarContraseñaRegistroActionPerformed);

        javax.swing.GroupLayout JpnlRegistroLayout = new javax.swing.GroupLayout(JpnlRegistro);
        JpnlRegistro.setLayout(JpnlRegistroLayout);
        JpnlRegistroLayout.setHorizontalGroup(
            JpnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlRegistroLayout.createSequentialGroup()
                .addGroup(JpnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(JpnlRegistroLayout.createSequentialGroup()
                        .addGap(182, 182, 182)
                        .addComponent(lblImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(JpnlRegistroLayout.createSequentialGroup()
                        .addGap(133, 133, 133)
                        .addGroup(JpnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(JpnlRegistroLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(JlblYatienesCuentaRegistro)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(JlblIniciarSesionRegistro))
                            .addGroup(JpnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(JlblContraseñaRegistro)
                                .addComponent(JlblCorreoRegistro)
                                .addComponent(JlblNombreRegistro)
                                .addComponent(JtxtfNombreRegistro)
                                .addComponent(JtxtCorreoRegistro)
                                .addComponent(JpwsfContraseñaRegistro)
                                .addComponent(JbtnCrearCuentaRegistro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(JbtnSubirImagenRegistro, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE)
                                .addComponent(JlblConfirmarContraseñaRegistro)
                                .addComponent(JpwsfConfirmarContraseñaRegistro)))))
                .addContainerGap(133, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JpnlRegistroLayout.createSequentialGroup()
                .addGap(0, 16, Short.MAX_VALUE)
                .addComponent(JlblTituloRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );
        JpnlRegistroLayout.setVerticalGroup(
            JpnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JpnlRegistroLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(JlblTituloRegistro)
                .addGap(18, 18, 18)
                .addComponent(lblImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(JbtnSubirImagenRegistro)
                .addGap(18, 18, 18)
                .addComponent(JlblNombreRegistro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JtxtfNombreRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblCorreoRegistro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JtxtCorreoRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(JlblContraseñaRegistro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JpwsfContraseñaRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(JlblConfirmarContraseñaRegistro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(JpwsfConfirmarContraseñaRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(JbtnCrearCuentaRegistro)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(JpnlRegistroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(JlblYatienesCuentaRegistro)
                    .addComponent(JlblIniciarSesionRegistro))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 16;
        gridBagConstraints.ipady = 25;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(30, 70, 30, 70);
        JpnlFondoRegistro.add(JpnlRegistro, gridBagConstraints);

        getContentPane().add(JpnlFondoRegistro, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void JtxtfNombreRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtfNombreRegistroActionPerformed

    }//GEN-LAST:event_JtxtfNombreRegistroActionPerformed

    private void JtxtCorreoRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JtxtCorreoRegistroActionPerformed

    }//GEN-LAST:event_JtxtCorreoRegistroActionPerformed

    private void JpwsfContraseñaRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JpwsfContraseñaRegistroActionPerformed

    }//GEN-LAST:event_JpwsfContraseñaRegistroActionPerformed

    private void JlblIniciarSesionRegistroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JlblIniciarSesionRegistroMouseClicked
    new InicioSesion().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_JlblIniciarSesionRegistroMouseClicked

    private void JbtnSubirImagenRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JbtnSubirImagenRegistroActionPerformed
     JFileChooser selector = new JFileChooser();
    selector.setDialogTitle("Seleccionar imagen");
    selector.setFileFilter(
        new FileNameExtensionFilter(
            "Imagenes JPG y PNG", "jpg", "jpeg", "png"
        )
        );
        selector.setAcceptAllFileFilterUsed(false);
        int opcion = selector.showOpenDialog(this);
        if (opcion == JFileChooser.APPROVE_OPTION) {
            File archivo = selector.getSelectedFile();
            ImageIcon imagen = new ImageIcon(
                archivo.getAbsolutePath()
            );
            if (imagen.getIconWidth() <= 0) {
                JOptionPane.showMessageDialog(this,
                        "La imagen no es valida");
                return;
            }
            rutaImagen = archivo.getAbsolutePath();
            Image imagenAjustada = imagen.getImage()
                    .getScaledInstance(
                        lblImagen.getWidth(),
                        lblImagen.getHeight(),
                        Image.SCALE_SMOOTH
                    );
            lblImagen.setIcon(new ImageIcon(imagenAjustada));
            lblImagen.setText("");
        }
        JbtnSubirImagenRegistro.setText("Cambiar imagen");
    }//GEN-LAST:event_JbtnSubirImagenRegistroActionPerformed

    private void JpwsfConfirmarContraseñaRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JpwsfConfirmarContraseñaRegistroActionPerformed

    }//GEN-LAST:event_JpwsfConfirmarContraseñaRegistroActionPerformed

  public static void main(String args[]) {

    FlatDarkLaf.setup();

    UIManager.put("Button.arc", 15);
    UIManager.put("Component.arc", 15);
    UIManager.put("TextComponent.arc", 15);

    java.awt.EventQueue.invokeLater(() -> {
        new Registro().setVisible(true);
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton JbtnCrearCuentaRegistro;
    private javax.swing.JButton JbtnSubirImagenRegistro;
    private javax.swing.JLabel JlblConfirmarContraseñaRegistro;
    private javax.swing.JLabel JlblContraseñaRegistro;
    private javax.swing.JLabel JlblCorreoRegistro;
    private javax.swing.JLabel JlblIniciarSesionRegistro;
    private javax.swing.JLabel JlblNombreRegistro;
    private javax.swing.JLabel JlblTituloRegistro;
    private javax.swing.JLabel JlblYatienesCuentaRegistro;
    private javax.swing.JPanel JpnlFondoRegistro;
    private javax.swing.JPanel JpnlRegistro;
    private javax.swing.JPasswordField JpwsfConfirmarContraseñaRegistro;
    private javax.swing.JPasswordField JpwsfContraseñaRegistro;
    private javax.swing.JTextField JtxtCorreoRegistro;
    private javax.swing.JTextField JtxtfNombreRegistro;
    private javax.swing.JLabel lblImagen;
    // End of variables declaration//GEN-END:variables
}
