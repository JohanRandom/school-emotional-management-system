/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import javax.swing.JOptionPane;
import vista.MenuPrincipal;

/**
 *
 * @author User
 */
public class GestionTipoPersona extends javax.swing.JFrame {

    private String usuarioLogueado;
    private int perfilLogueado;

    /**
     * Creates new form GestionPerfil
     */
    public GestionTipoPersona() {
        initComponents();
        cargarTabla();
        aplicarEstilos();

        this.setLocationRelativeTo(null);
        
        setTitle("Sistema de Gestión Emocional Escolar");
    }

    public GestionTipoPersona(String usuario, int perfil) {
        initComponents();
        cargarTabla();
        aplicarEstilos();

        this.usuarioLogueado = usuario;
        this.perfilLogueado = perfil;

        this.setLocationRelativeTo(null);
    }

    private void cargarTabla() {

        try {
            dao.TipoPersonaDAO dao = new dao.TipoPersonaDAO();
            java.sql.ResultSet rs = dao.listar();

            javax.swing.table.DefaultTableModel modelo
                    = (javax.swing.table.DefaultTableModel) tblTipoPersona.getModel();

            modelo.setRowCount(0);

            while (rs.next()) {

                String estadoTexto = rs.getInt("estado") == 1 ? "Activo" : "Inactivo";

                modelo.addRow(new Object[]{
                    rs.getInt("codigotp"),
                    rs.getString("nombretp"),
                    rs.getString("descripciontp"),
                    estadoTexto
                });
            }
            tblTipoPersona.getColumnModel().getColumn(0).setPreferredWidth(80);   // Código
            tblTipoPersona.getColumnModel().getColumn(1).setPreferredWidth(120);  // Nombre
            tblTipoPersona.getColumnModel().getColumn(2).setPreferredWidth(400);  // Descripción
            tblTipoPersona.getColumnModel().getColumn(3).setPreferredWidth(80);   // Estado

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void limpiarCampos() {
        txtIdPerfil.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        buscarIdPerfil.setText("");
        jComboBox1.setSelectedIndex(0);
    }

    private void aplicarEstilos() {

        // 🎨 Fondo general
        getContentPane().setBackground(new java.awt.Color(15, 23, 42));

        // 🏷 Título principal
        jLabel4.setForeground(java.awt.Color.WHITE);
        jLabel4.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));

        // 🏷 Labels secundarios
        java.awt.Color labelColor = new java.awt.Color(148, 163, 184);
        jLabel1.setForeground(labelColor);
        jLabel2.setForeground(labelColor);
        jLabel3.setForeground(labelColor);
        jLabel5.setForeground(labelColor);
        jLabel6.setForeground(labelColor);

        // 🧾 Campos de texto
        estilizarCampo(txtIdPerfil);
        estilizarCampo(txtNombre);
        estilizarArea(txtDescripcion);
        estilizarCampo(buscarIdPerfil);

        // 🔽 ComboBox
        jComboBox1.setBackground(new java.awt.Color(30, 41, 59));
        jComboBox1.setForeground(java.awt.Color.WHITE);

        // 🧵 Tabla
        estilizarTabla();

        // 🔘 Botones
        estilizarBotonPrimario(btnGuardar);
        estilizarBotonSecundario(btnModificar);
        estilizarBotonSecundario(btnBuscar);
        estilizarBotonSecundario(btnLimpiar);
        estilizarBotonPeligro(btnInhabilitar);
        estilizarBotonSecundario(regresar);
    }

    private void estilizarCampo(javax.swing.JTextField campo) {
        campo.setBackground(new java.awt.Color(30, 41, 59));
        campo.setForeground(java.awt.Color.WHITE);
        campo.setCaretColor(java.awt.Color.WHITE);
        campo.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 8, 5, 8));
    }

    private void estilizarArea(javax.swing.JTextArea area) {
        area.setBackground(new java.awt.Color(30, 41, 59));
        area.setForeground(java.awt.Color.WHITE);
        area.setCaretColor(java.awt.Color.WHITE);
        area.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 8, 5, 8));
    }

    private void estilizarTabla() {

        tblTipoPersona.setBackground(new java.awt.Color(30, 41, 59));
        tblTipoPersona.setForeground(java.awt.Color.WHITE);
        tblTipoPersona.setRowHeight(25);

        tblTipoPersona.getTableHeader().setBackground(new java.awt.Color(230, 230, 230));
        tblTipoPersona.getTableHeader().setForeground(new java.awt.Color(33,33,33));
        tblTipoPersona.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

        jScrollPane1.getViewport().setBackground(new java.awt.Color(30, 41, 59));

        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
    }

    private void estilizarBotonPrimario(javax.swing.JButton boton) {
        boton.setBackground(new java.awt.Color(59, 130, 246)); // azul moderno
        boton.setForeground(java.awt.Color.WHITE);
        boton.setFocusPainted(false);
    }

    private void estilizarBotonSecundario(javax.swing.JButton boton) {
        boton.setBackground(new java.awt.Color(51, 65, 85));
        boton.setForeground(java.awt.Color.WHITE);
        boton.setFocusPainted(false);
    }

    private void estilizarBotonPeligro(javax.swing.JButton boton) {
        boton.setBackground(new java.awt.Color(220, 38, 38)); // rojo elegante
        boton.setForeground(java.awt.Color.WHITE);
        boton.setFocusPainted(false);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtIdPerfil = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnInhabilitar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTipoPersona = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        regresar = new javax.swing.JButton();
        buscarIdPerfil = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Código:");

        jLabel2.setText("Descripción:");

        txtIdPerfil.setEditable(false);
        txtIdPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdPerfilActionPerformed(evt);
            }
        });

        jLabel3.setText("Estado:");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnBuscar.setText("Consultar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnInhabilitar.setText("Inhabilitar");
        btnInhabilitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInhabilitarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        tblTipoPersona.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Código", "Nombre", "Descripción", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblTipoPersona);

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel4.setText("GESTIÓN TIPO PERSONA");

        regresar.setText("Regresar");
        regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                regresarActionPerformed(evt);
            }
        });

        buscarIdPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarIdPerfilActionPerformed(evt);
            }
        });

        jLabel5.setText("Buscar por Código:");

        jLabel6.setText("Nombre:");

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(5);
        jScrollPane2.setViewportView(txtDescripcion);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(buscarIdPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnInhabilitar, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                                    .addComponent(btnBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 199, Short.MAX_VALUE)
                                    .addComponent(txtNombre)
                                    .addComponent(txtIdPerfil)
                                    .addComponent(jComboBox1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 515, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(regresar)
                        .addGap(213, 213, 213)
                        .addComponent(jLabel4)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(regresar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel4)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtIdPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jScrollPane2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnGuardar)
                            .addComponent(btnModificar)
                            .addComponent(btnInhabilitar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnBuscar)
                            .addComponent(buscarIdPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))
                        .addGap(12, 12, 12)
                        .addComponent(btnLimpiar))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        if (buscarIdPerfil.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el ID para buscar");
            return;
        }

        try {

            int id = Integer.parseInt(buscarIdPerfil.getText().trim());

            dao.TipoPersonaDAO dao = new dao.TipoPersonaDAO();
            java.sql.ResultSet rs = dao.buscarPorId(id);

            if (rs.next()) {

                txtIdPerfil.setText(String.valueOf(rs.getInt("codigotp")));
                txtNombre.setText(rs.getString("nombretp"));
                txtDescripcion.setText(rs.getString("descripciontp"));

                if (rs.getInt("estado") == 1) {
                    jComboBox1.setSelectedIndex(0);
                } else {
                    jComboBox1.setSelectedIndex(1);
                }

            } else {
                JOptionPane.showMessageDialog(this, "Tipo de persona no encontrado");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regresarActionPerformed
        // TODO add your handling code here:
        MenuPrincipal menu = new MenuPrincipal(usuarioLogueado, perfilLogueado);
        menu.setVisible(true);

        this.dispose(); // 🔥 Cierra la gestión
    }//GEN-LAST:event_regresarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        if (txtNombre.getText().trim().isEmpty() || txtDescripcion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese nombre y descripción");
            return;
        }

        int estadoValor = jComboBox1.getSelectedIndex() == 0 ? 1 : 0;

        dao.TipoPersonaDAO dao = new dao.TipoPersonaDAO();

        boolean resultado = dao.insertar(
                txtNombre.getText().trim(),
                txtDescripcion.getText().trim(),
                estadoValor
        );

        if (resultado) {
            JOptionPane.showMessageDialog(this, "Tipo de persona registrado correctamente");
            limpiarCampos();
            cargarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar tipo de persona");
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        if (txtIdPerfil.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero busque un perfil");
            return;
        }

        try {

            int id = Integer.parseInt(txtIdPerfil.getText().trim());
            int estadoValor = jComboBox1.getSelectedIndex() == 0 ? 1 : 0;

            dao.TipoPersonaDAO dao = new dao.TipoPersonaDAO();

            boolean resultado = dao.actualizar(
                    id,
                    txtNombre.getText().trim(),
                    txtDescripcion.getText().trim(),
                    estadoValor
            );

            if (resultado) {
                JOptionPane.showMessageDialog(this, "Tipo de persona actualizado correctamente");
                cargarTabla();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnInhabilitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInhabilitarActionPerformed
        // TODO add your handling code here:
        if (txtIdPerfil.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero busque un código");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Desea inhabilitar este tipo de persona?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int id = Integer.parseInt(txtIdPerfil.getText().trim());

            dao.TipoPersonaDAO dao = new dao.TipoPersonaDAO();
            boolean resultado = dao.inhabilitar(id);

            if (resultado) {
                JOptionPane.showMessageDialog(this, "Tipo de persona inhabilitado correctamente");
                cargarTabla();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al inhabilitar");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnInhabilitarActionPerformed

    private void buscarIdPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarIdPerfilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buscarIdPerfilActionPerformed

    private void txtIdPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdPerfilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtIdPerfilActionPerformed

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
            java.util.logging.Logger.getLogger(GestionTipoPersona.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GestionTipoPersona.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GestionTipoPersona.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GestionTipoPersona.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GestionTipoPersona().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnInhabilitar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JTextField buscarIdPerfil;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton regresar;
    private javax.swing.JTable tblTipoPersona;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtIdPerfil;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
