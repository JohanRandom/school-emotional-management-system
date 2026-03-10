/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import vista.MenuPrincipal;
import javax.swing.text.*;

/**
 *
 * @author User
 */
public class GestionRegistroEstudiante extends javax.swing.JFrame {

    private String usuarioLogueado;
    private int perfilLogueado;

    /**
     * Creates new form GestionPerfil
     */
    public GestionRegistroEstudiante() {
        initComponents();
        
        ((AbstractDocument) txtFecha.getDocument()).setDocumentFilter(new FiltroFecha());
        
        cargarTabla();
        aplicarEstilos();
        cargarDiagnosticos();

        this.setLocationRelativeTo(null);
        
        setTitle("Sistema de Gestión Emocional Escolar");
    }

    public GestionRegistroEstudiante(String usuario, int perfil) {
        initComponents();
        cargarTabla();
        aplicarEstilos();
        cargarDiagnosticos();

        this.usuarioLogueado = usuario;
        this.perfilLogueado = perfil;

        this.setLocationRelativeTo(null);
    }

    private void cargarTabla() {

        try {
            dao.RegistroEstudianteDAO dao = new dao.RegistroEstudianteDAO();
            java.sql.ResultSet rs = dao.listar();

            javax.swing.table.DefaultTableModel modelo
                    = (javax.swing.table.DefaultTableModel) tblRegistro.getModel();

            modelo.setRowCount(0);
               
            if (rs == null) {
                return;
            }
            while (rs.next()) {

                String estadoTexto = rs.getInt("estado") == 1 ? "Activo" : "Inactivo";

                modelo.addRow(new Object[]{
                    rs.getInt("idregistro"),
                    rs.getString("identificacion_estudiante"),
                    rs.getString("fecha_nac_persona"),
                    rs.getString("nombre"),
                    rs.getString("observaciones"),
                    estadoTexto
                });
            }
            
            tblRegistro.getColumnModel().getColumn(0).setPreferredWidth(80);     // Código
            tblRegistro.getColumnModel().getColumn(1).setPreferredWidth(140);    // Identificación
            tblRegistro.getColumnModel().getColumn(2).setPreferredWidth(100);     // Fecha
            tblRegistro.getColumnModel().getColumn(3).setPreferredWidth(140);    // Diagnostico
            tblRegistro.getColumnModel().getColumn(4).setPreferredWidth(350);    // Observaciones
            tblRegistro.getColumnModel().getColumn(5).setPreferredWidth(70);     // Estado

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarDiagnosticos() {

        try {

            dao.DiagnosticoDAO dao = new dao.DiagnosticoDAO();
            java.sql.ResultSet rs = dao.listar();

            cmbDiagnostico.removeAllItems();

            while (rs.next()) {

                cmbDiagnostico.addItem(rs.getInt("codigod") + " - " + rs.getString("nombre"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    private void limpiarCampos() throws BadLocationException {
        
        txtIdPerfil.setText("");
        txtIdentificacion.setText("");      
        txtFecha.setText("");       
        txtFecha.getDocument().remove(0, txtFecha.getDocument().getLength());
        txtObservaciones.setText("");
        
        cmbDiagnostico.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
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
        jLabel3.setForeground(labelColor);
        jLabel5.setForeground(labelColor);
        jLabel6.setForeground(labelColor);

        // 🧾 Campos de texto
        estilizarCampo(txtIdPerfil);
        estilizarCampo(txtIdentificacion);
        estilizarCampo(txtFecha);
        estilizarArea(txtObservaciones);
        estilizarCampo(buscarIdPerfil);

        // 🔽 ComboBox
        cmbDiagnostico.setBackground(new java.awt.Color(30, 41, 59));
        cmbDiagnostico.setForeground(java.awt.Color.WHITE);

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

        tblRegistro.setBackground(new java.awt.Color(30, 41, 59));
        tblRegistro.setForeground(java.awt.Color.WHITE);
        tblRegistro.setRowHeight(25);

        tblRegistro.getTableHeader().setBackground(new java.awt.Color(230, 230, 230));
        tblRegistro.getTableHeader().setForeground(new java.awt.Color(33,33,33));
        tblRegistro.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

        jScrollPane1.getViewport().setBackground(new java.awt.Color(30, 41, 59));

        txtObservaciones.setLineWrap(true);
        txtObservaciones.setWrapStyleWord(true);
        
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
        txtIdPerfil = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cmbDiagnostico = new javax.swing.JComboBox<>();
        btnGuardar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnInhabilitar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRegistro = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        regresar = new javax.swing.JButton();
        buscarIdPerfil = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtIdentificacion = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtObservaciones = new javax.swing.JTextArea();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Código:");

        txtIdPerfil.setEditable(false);
        txtIdPerfil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdPerfilActionPerformed(evt);
            }
        });

        jLabel3.setText("Diagnóstico:");

        cmbDiagnostico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDiagnosticoActionPerformed(evt);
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

        tblRegistro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Código", "Identificación", "Fecha Nac", "Diagnóstico", "Observaciones", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblRegistro);

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel4.setText("GESTIÓN REGISTRO ESTUDIANTE");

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

        jLabel6.setText("Identificación:");

        txtFecha.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFechaActionPerformed(evt);
            }
        });

        jLabel2.setText("Fecha nacimiento:");

        jLabel7.setText("(Formato YYYY-MM-DD)");

        txtObservaciones.setColumns(20);
        txtObservaciones.setRows(5);
        jScrollPane2.setViewportView(txtObservaciones);

        jLabel8.setText("Observaciones:");

        jLabel9.setText("Estado:");

        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));
        cmbEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbEstadoActionPerformed(evt);
            }
        });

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
                                    .addComponent(btnInhabilitar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel9))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtFecha)
                                    .addComponent(txtIdentificacion, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 199, Short.MAX_VALUE)
                                    .addComponent(txtIdPerfil, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel7)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                                    .addComponent(cmbDiagnostico, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 664, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(regresar)
                        .addGap(168, 168, 168)
                        .addComponent(jLabel4)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtIdPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtIdentificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbDiagnostico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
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
                    .addComponent(jScrollPane1))
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbDiagnosticoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDiagnosticoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbDiagnosticoActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
        if (buscarIdPerfil.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el Código para buscar");
            return;
        }

        try {

            int id = Integer.parseInt(buscarIdPerfil.getText().trim());

            dao.RegistroEstudianteDAO dao = new dao.RegistroEstudianteDAO();
            java.sql.ResultSet rs = dao.buscarPorId(id);

            if (rs.next()) {
                
                txtIdPerfil.setText(String.valueOf(rs.getInt("idregistro")));
                txtIdentificacion.setText(rs.getString("identificacion_estudiante"));
                txtFecha.setText(rs.getString("fecha_nac_persona"));
                txtObservaciones.setText(rs.getString("observaciones"));

                cmbEstado.setSelectedIndex(rs.getInt("estado") == 1 ? 0 : 1);
                
                int codDiagnostico = rs.getInt("codigod");

                for (int i = 0; i < cmbDiagnostico.getItemCount(); i++) {
                    if (cmbDiagnostico.getItemAt(i).startsWith(codDiagnostico + " -")) {
                        cmbDiagnostico.setSelectedIndex(i);
                        break;
                    }
                }

            } else {
                JOptionPane.showMessageDialog(this, "Registro no encontrado");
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
        try {
            // TODO add your handling code here:
            limpiarCampos();
        } catch (BadLocationException ex) {
            Logger.getLogger(GestionRegistroEstudiante.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        // TODO add your handling code here:
        if (txtIdentificacion.getText().trim().isEmpty()
                || txtFecha.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(this, "Complete los campos");
            return;
        }
        
        if (!txtIdentificacion.getText().matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "La identificación solo debe contener números");
            return;
        }

        try {
            
            if (cmbDiagnostico.getSelectedIndex() == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un diagnóstico");
                return;
            }
            
            String seleccion = cmbDiagnostico.getSelectedItem().toString();
            int codDiagnostico = Integer.parseInt(seleccion.split(" - ")[0]);

            if (!txtFecha.getText().matches("\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Use YYYY-MM-DD");
                return;
            }

            dao.RegistroEstudianteDAO dao = new dao.RegistroEstudianteDAO();
            
            int estado = cmbEstado.getSelectedIndex() == 0 ? 1 : 0;

            boolean resultado = dao.insertar(
                    txtIdentificacion.getText(),
                    txtFecha.getText(),
                    codDiagnostico,
                    txtObservaciones.getText(),
                    estado
            );

            if (resultado) {

                JOptionPane.showMessageDialog(this, "Registro guardado");
                limpiarCampos();
                cargarTabla();

            } else {

                JOptionPane.showMessageDialog(this, "Error al guardar");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        if (txtIdPerfil.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero busque un registro");
            return;
        }

        try {

            int id = Integer.parseInt(txtIdPerfil.getText().trim());

            String seleccion = cmbDiagnostico.getSelectedItem().toString();
            int codDiagnostico = Integer.parseInt(seleccion.split(" - ")[0]);

            dao.RegistroEstudianteDAO dao = new dao.RegistroEstudianteDAO();
            int estado = cmbEstado.getSelectedIndex() == 0 ? 1 : 0;

            boolean resultado = dao.actualizar(
                    id,
                    txtIdentificacion.getText(),
                    txtFecha.getText(),
                    codDiagnostico,
                    txtObservaciones.getText(),
                    estado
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

    private void btnInhabilitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInhabilitarActionPerformed
        // TODO add your handling code here:
        if (txtIdPerfil.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero busque un código");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Desea inhabilitar este registro?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int id = Integer.parseInt(txtIdPerfil.getText().trim());

            dao.RegistroEstudianteDAO dao = new dao.RegistroEstudianteDAO();
            boolean resultado = dao.inhabilitar(id);

            if (resultado) {
                JOptionPane.showMessageDialog(this, "Registro inhabilitado correctamente");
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

    private void txtFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFechaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFechaActionPerformed

    private void cmbEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbEstadoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbEstadoActionPerformed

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
            java.util.logging.Logger.getLogger(GestionRegistroEstudiante.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GestionRegistroEstudiante.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GestionRegistroEstudiante.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GestionRegistroEstudiante.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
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
                new GestionRegistroEstudiante().setVisible(true);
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
    private javax.swing.JComboBox<String> cmbDiagnostico;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JTable tblRegistro;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtIdPerfil;
    private javax.swing.JTextField txtIdentificacion;
    private javax.swing.JTextArea txtObservaciones;
    // End of variables declaration//GEN-END:variables
}
