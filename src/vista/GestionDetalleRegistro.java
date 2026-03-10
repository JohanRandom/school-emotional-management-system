/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import dao.DetalleRegistroDAO;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.text.*;

/**
 *
 * @author User
 */
public class GestionDetalleRegistro extends javax.swing.JFrame {

    private String usuarioLogueado;
    private int perfilLogueado;

    /**
     * Creates new form GestionPerfil
     */
    public GestionDetalleRegistro() {
        initComponents();
        
        ((AbstractDocument) txtFecha.getDocument()).setDocumentFilter(new FiltroFecha());
        ((AbstractDocument) txtHora.getDocument()).setDocumentFilter(new FiltroHora());
        
        cargarTabla();
        aplicarEstilos();
        cargarRegistros();
        cargarOrientaciones();

        this.setLocationRelativeTo(null);
        
        setTitle("Sistema de Gestión Emocional Escolar");
    }

    public GestionDetalleRegistro(String usuario, int perfil) {
        initComponents();
        cargarTabla();
        aplicarEstilos();
        cargarRegistros();
        cargarOrientaciones();

        this.usuarioLogueado = usuario;
        this.perfilLogueado = perfil;

        this.setLocationRelativeTo(null);
    }

    private void cargarTabla() {

        try {

            DetalleRegistroDAO dao = new DetalleRegistroDAO();
            java.sql.ResultSet rs = dao.listar();

            javax.swing.table.DefaultTableModel modelo
                    = (javax.swing.table.DefaultTableModel) tblDetalles.getModel();

            modelo.setRowCount(0);

            while (rs.next()) {

                modelo.addRow(new Object[]{
                    rs.getInt("codigodetalle"),
                    rs.getInt("idregistro"),
                    rs.getString("identificacion_estudiante"),
                    rs.getString("fecha"),
                    rs.getString("hora"),
                    rs.getString("criterio_alerta"),
                    rs.getString("nombreori"),
                    rs.getString("persona_realiza"),
                    rs.getString("observaciones")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarRegistros() {

        try {

            java.sql.Connection con = conexion.ConexionBD.conectar();

            String sql = "SELECT idregistro, identificacion_estudiante FROM registro_estudiante";

            java.sql.PreparedStatement ps = con.prepareStatement(sql);
            java.sql.ResultSet rs = ps.executeQuery();

            cmbRegistro.removeAllItems();
            
            cmbRegistro.addItem("Seleccione...");

            while (rs.next()) {

                cmbRegistro.addItem(
                        rs.getInt("idregistro") + " - "
                        + rs.getString("identificacion_estudiante")
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void cargarOrientaciones() {

        try {

            java.sql.Connection con = conexion.ConexionBD.conectar();

            String sql = "SELECT codorient, nombreori FROM orientaciones_clinicas";

            java.sql.PreparedStatement ps = con.prepareStatement(sql);
            java.sql.ResultSet rs = ps.executeQuery();

            cmbOrientacion.removeAllItems();
            
            cmbOrientacion.addItem("Seleccione...");

            while (rs.next()) {

                cmbOrientacion.addItem(
                        rs.getInt("codorient") + " - "
                        + rs.getString("nombreori")
                );

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void limpiarCampos() throws BadLocationException {
        
        txtIdDetalle.setText("");
        txtFecha.setText(""); 
        txtFecha.getDocument().remove(0, txtFecha.getDocument().getLength());
        txtHora.setText("");
        txtHora.getDocument().remove(0, txtHora.getDocument().getLength());
        txtCriterio.setText("");
        txtObservaciones.setText("");
        txtPersonaRealiza.setText("");
        
        cmbOrientacion.setSelectedIndex(0);
        cmbRegistro.setSelectedIndex(0);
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
        jLabel7.setForeground(labelColor);
        jLabel8.setForeground(labelColor);
        jLabel9.setForeground(labelColor);
        jLabel10.setForeground(labelColor);
        jLabel3.setForeground(labelColor);
        jLabel5.setForeground(labelColor);
        jLabel6.setForeground(labelColor);

        // 🧾 Campos de texto
        estilizarCampo(txtIdDetalle);
        estilizarCampo(txtFecha);
        estilizarCampo(txtHora);
        estilizarCampo(txtCriterio);
        estilizarCampo(txtPersonaRealiza);
        estilizarArea(txtObservaciones);
        estilizarCampo(buscarIdPerfil);

        // 🔽 ComboBox
        cmbOrientacion.setBackground(new java.awt.Color(30, 41, 59));
        cmbOrientacion.setForeground(java.awt.Color.WHITE);
        cmbRegistro.setBackground(new java.awt.Color(30, 41, 59));
        cmbRegistro.setForeground(java.awt.Color.WHITE);

        // 🧵 Tabla
        estilizarTabla();

        // 🔘 Botones
        estilizarBotonPrimario(btnGuardar);
        estilizarBotonSecundario(btnModificar);
        estilizarBotonSecundario(btnBuscar);
        estilizarBotonSecundario(btnLimpiar);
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

        tblDetalles.setBackground(new java.awt.Color(30, 41, 59));
        tblDetalles.setForeground(java.awt.Color.WHITE);
        tblDetalles.setRowHeight(25);
        
        tblDetalles.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);

        tblDetalles.getTableHeader().setBackground(new java.awt.Color(230, 230, 230));
        tblDetalles.getTableHeader().setForeground(new java.awt.Color(33,33,33));
        tblDetalles.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

        jScrollPane1.getViewport().setBackground(new java.awt.Color(30, 41, 59));

        txtObservaciones.setLineWrap(true);
        txtObservaciones.setWrapStyleWord(true);
        
        ajustarColumnas();
   
    }

    private void ajustarColumnas() {

        tblDetalles.getColumnModel().getColumn(0).setPreferredWidth(80);   // ID detalle
        tblDetalles.getColumnModel().getColumn(1).setPreferredWidth(80);   // ID registro
        tblDetalles.getColumnModel().getColumn(2).setPreferredWidth(80);  // Estudiante
        tblDetalles.getColumnModel().getColumn(3).setPreferredWidth(80);  // Fecha
        tblDetalles.getColumnModel().getColumn(4).setPreferredWidth(60);   // Hora
        tblDetalles.getColumnModel().getColumn(5).setPreferredWidth(150);  // Criterio
        tblDetalles.getColumnModel().getColumn(6).setPreferredWidth(150);  // Orientación
        tblDetalles.getColumnModel().getColumn(7).setPreferredWidth(130);  // Persona
        tblDetalles.getColumnModel().getColumn(8).setPreferredWidth(300);  // Observaciones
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
        jLabel3 = new javax.swing.JLabel();
        cmbOrientacion = new javax.swing.JComboBox<>();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDetalles = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        regresar = new javax.swing.JButton();
        buscarIdPerfil = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtHora = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtObservaciones = new javax.swing.JTextArea();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        cmbRegistro = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        txtPersonaRealiza = new javax.swing.JTextField();
        txtCriterio = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtIdDetalle = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Registro estudiante:");

        jLabel3.setText("Orientación clínica:");

        cmbOrientacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbOrientacionActionPerformed(evt);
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

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        tblDetalles.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Detalle", "ID Registro", "Estudiante", "Fecha", "Hora", "Criterio", "Orientación", "Persona", "Observaciones"
            }
        ));
        jScrollPane1.setViewportView(tblDetalles);

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel4.setText("GESTIÓN DETALLE REGISTRO");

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

        jLabel5.setText("Buscar por ID:");

        jLabel6.setText("Fecha: YYYY-MM-DD");

        txtHora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHoraActionPerformed(evt);
            }
        });

        jLabel2.setText("Hora:");

        txtObservaciones.setColumns(20);
        txtObservaciones.setRows(5);
        jScrollPane2.setViewportView(txtObservaciones);

        jLabel8.setText("Observaciones:");

        jLabel9.setText("Criterio alerta:");

        cmbRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbRegistroActionPerformed(evt);
            }
        });

        jLabel10.setText("Persona que realiza:");

        jLabel7.setText("ID detalle:");

        txtIdDetalle.setEditable(false);
        txtIdDetalle.setText("Automático");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel9)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(txtCriterio, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel7)
                                            .addComponent(jLabel1))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(cmbRegistro, 0, 199, Short.MAX_VALUE)
                                            .addComponent(txtIdDetalle)))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel10)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addGap(8, 8, 8)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                    .addComponent(cmbOrientacion, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtPersonaRealiza, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addGap(12, 12, 12)
                                    .addComponent(buscarIdPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(13, 13, 13)
                                .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(5, 5, 5)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtHora, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 935, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(regresar)
                        .addGap(168, 168, 168)
                        .addComponent(jLabel4)))
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(regresar)
                        .addGap(25, 25, 25))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 453, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtIdDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(cmbRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel2)
                            .addComponent(txtHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(txtCriterio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbOrientacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtPersonaRealiza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnGuardar)
                            .addComponent(btnModificar)
                            .addComponent(btnLimpiar))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnBuscar)
                            .addComponent(buscarIdPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5))))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbOrientacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbOrientacionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbOrientacionActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        if (buscarIdPerfil.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el ID del detalle");
            return;
        }

        try {

            int id = Integer.parseInt(buscarIdPerfil.getText().trim());

            DetalleRegistroDAO dao = new DetalleRegistroDAO();
            java.sql.ResultSet rs = dao.buscarPorId(id);

            if (rs.next()) {

                txtIdDetalle.setText(String.valueOf(rs.getInt("codigodetalle")));
                txtFecha.setText(rs.getString("fecha"));
                String horaCompleta = rs.getString("hora");
                txtHora.setText(horaCompleta.substring(0,5));
                txtCriterio.setText(rs.getString("criterio_alerta"));
                txtPersonaRealiza.setText(rs.getString("persona_realiza"));
                txtObservaciones.setText(rs.getString("observaciones"));

                int idRegistro = rs.getInt("idregistro");
                int codOrient = rs.getInt("codorient");
  
                // Seleccionar registro estudiante
                for (int i = 0; i < cmbRegistro.getItemCount(); i++) {
                    String item = cmbRegistro.getItemAt(i);

                    if (item.startsWith(idRegistro + " -")) {
                        cmbRegistro.setSelectedIndex(i);
                        break;
                    }
                }

                // Seleccionar orientación
                for (int i = 0; i < cmbOrientacion.getItemCount(); i++) {
                    String item = cmbOrientacion.getItemAt(i);

                    if (item.startsWith(codOrient + " -")) {
                        cmbOrientacion.setSelectedIndex(i);
                        break;
                    }
                }

            } else {

                JOptionPane.showMessageDialog(this, "Detalle no encontrado");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regresarActionPerformed
        // TODO add your handling code here:
        MenuPrincipal menu = new MenuPrincipal(usuarioLogueado, perfilLogueado);
        menu.setVisible(true);

        this.dispose(); // 🔥 Cierra la gestión
    }//GEN-LAST:event_regresarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        try {
            // TODO add your handling code here:
            limpiarCampos();
        } catch (BadLocationException ex) {
            Logger.getLogger(GestionDetalleRegistro.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        try {

            // VALIDACIONES
            if (cmbRegistro.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Seleccione un registro de estudiante");
                return;
            }

            if (cmbOrientacion.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Seleccione una orientación clínica");
                return;
            }

            if (txtFecha.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese la fecha");
                return;
            }

            if (txtHora.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese la hora");
                return;
            }

            if (txtCriterio.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese el criterio de alerta");
                return;
            }

            if (txtPersonaRealiza.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese la persona que realiza");
                return;
            }

            String seleccionRegistro = cmbRegistro.getSelectedItem().toString();
            int idregistro = Integer.parseInt(seleccionRegistro.split(" - ")[0]);

            String seleccionOrient = cmbOrientacion.getSelectedItem().toString();
            int codorient = Integer.parseInt(seleccionOrient.split(" - ")[0]);

            DetalleRegistroDAO dao = new DetalleRegistroDAO();

            boolean resultado = dao.insertar(
                    idregistro,
                    txtFecha.getText(),
                    txtHora.getText(),
                    txtCriterio.getText(),
                    codorient,
                    txtPersonaRealiza.getText(),
                    txtObservaciones.getText()
            );

            if (resultado) {
                javax.swing.JOptionPane.showMessageDialog(this, "Detalle guardado correctamente");
                cargarTabla();
                limpiarCampos();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error al guardar");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        if (txtIdDetalle.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero busque un registro");
            return;
        }

        try {

            int id = Integer.parseInt(txtIdDetalle.getText().trim());

            String seleccion = cmbOrientacion.getSelectedItem().toString();
            int codDiagnostico = Integer.parseInt(seleccion.split(" - ")[0]);

            dao.DetalleRegistroDAO dao = new dao.DetalleRegistroDAO();

            boolean resultado = dao.actualizar(
                    id,
                    txtFecha.getText(),
                    txtHora.getText(),
                    codDiagnostico,
                    txtObservaciones.getText(),
                    1
            );

            if (resultado) {
                JOptionPane.showMessageDialog(this, "Registro actualizado correctamente");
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

    private void buscarIdPerfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarIdPerfilActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buscarIdPerfilActionPerformed

    private void txtHoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHoraActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHoraActionPerformed

    private void cmbRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbRegistroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbRegistroActionPerformed

    class FiltroFecha extends DocumentFilter {

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {

            String actual = fb.getDocument().getText(0, fb.getDocument().getLength());
            String nuevo = actual.substring(0, offset) + text + actual.substring(offset);

            // eliminar todo lo que no sea número
            nuevo = nuevo.replaceAll("[^0-9]", "");

            if (nuevo.length() > 8) {
                return;
            }

            StringBuilder formateado = new StringBuilder();

            for (int i = 0; i < nuevo.length(); i++) {

                if (i == 4 || i == 6) {
                    formateado.append("-");
                }

                formateado.append(nuevo.charAt(i));
            }

            fb.replace(0, fb.getDocument().getLength(), formateado.toString(), attrs);
        }
    }
    
    class FiltroHora extends DocumentFilter {

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {

            String actual = fb.getDocument().getText(0, fb.getDocument().getLength());
            String nuevo = actual.substring(0, offset) + text + actual.substring(offset);

            // eliminar todo lo que no sea número
            nuevo = nuevo.replaceAll("[^0-9]", "");

            if (nuevo.length() > 4) {
                return;
            }

            StringBuilder formateado = new StringBuilder();

            for (int i = 0; i < nuevo.length(); i++) {

                if (i == 2) {
                    formateado.append(":");
                }

                formateado.append(nuevo.charAt(i));
            }

            fb.replace(0, fb.getDocument().getLength(), formateado.toString(), attrs);
        }
    }
    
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
            java.util.logging.Logger.getLogger(GestionDetalleRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GestionDetalleRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GestionDetalleRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GestionDetalleRegistro.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GestionDetalleRegistro().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JTextField buscarIdPerfil;
    private javax.swing.JComboBox<String> cmbOrientacion;
    private javax.swing.JComboBox<String> cmbRegistro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton regresar;
    private javax.swing.JTable tblDetalles;
    private javax.swing.JTextField txtCriterio;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtHora;
    private javax.swing.JTextField txtIdDetalle;
    private javax.swing.JTextArea txtObservaciones;
    private javax.swing.JTextField txtPersonaRealiza;
    // End of variables declaration//GEN-END:variables
}
