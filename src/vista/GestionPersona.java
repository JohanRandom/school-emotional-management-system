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
public class GestionPersona extends javax.swing.JFrame {

    private String usuarioLogueado;
    private int perfilLogueado;

    /**
     * Creates new form GestionPersona
     */
    public GestionPersona() {
        initComponents();
        cargarTabla();
        aplicarEstilos();
        this.setLocationRelativeTo(null);
        
        setTitle("Sistema de Gestión Emocional Escolar");
    }

    public GestionPersona(String usuario, int perfil) {
        initComponents();
        cargarTabla();
        aplicarEstilos();

        this.usuarioLogueado = usuario;
        this.perfilLogueado = perfil;

        this.setLocationRelativeTo(null);
        
        // 🔐 Permisos
        if (perfilLogueado != 1) {
            inhabilitar.setEnabled(false);
        }
    }

    private void limpiarCampos() {
        Idpersona.setText("");
        nom1.setText("");
        nom2.setText("");
        apell1.setText("");
        apell2.setText("");
        direccion.setText("");
        tele.setText("");
        movil.setText("");
        correo.setText("");
        fecha_nac.setText("");
        estado.setSelectedIndex(0);
        buscarId.setText("");
    }

    private void cargarTabla() {
        try {
            dao.PersonaDAO dao = new dao.PersonaDAO();
            java.sql.ResultSet rs = dao.listar();

            javax.swing.table.DefaultTableModel modelo
                    = (javax.swing.table.DefaultTableModel) tablaPersona.getModel();

            modelo.setRowCount(0); // limpiar tabla

            while (rs.next()) {

                String estadoTexto = rs.getInt("estado") == 1 ? "Activo" : "Inactivo";

                modelo.addRow(new Object[]{
                    rs.getInt("idpersona"),
                    rs.getString("nom1"),
                    rs.getString("apell1"),
                    rs.getString("correo"),
                    estadoTexto
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void aplicarEstilos() {

        // 🎨 Fondo general dark
        getContentPane().setBackground(new java.awt.Color(15, 23, 42));

        // 🏷 Título
        jLabel13.setForeground(java.awt.Color.WHITE);
        jLabel13.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));

        // 🏷 Labels secundarios
        java.awt.Color labelColor = new java.awt.Color(148, 163, 184);

        jLabel1.setForeground(labelColor);
        jLabel2.setForeground(labelColor);
        jLabel3.setForeground(labelColor);
        jLabel4.setForeground(labelColor);
        jLabel5.setForeground(labelColor);
        jLabel6.setForeground(labelColor);
        jLabel7.setForeground(labelColor);
        jLabel8.setForeground(labelColor);
        jLabel9.setForeground(labelColor);
        jLabel10.setForeground(labelColor);
        jLabel11.setForeground(new java.awt.Color(100, 116, 139)); // más suave
        jLabel12.setForeground(labelColor);
        jLabel14.setForeground(labelColor);

        // 🧾 Campos
        estilizarCampo(Idpersona);
        estilizarCampo(nom1);
        estilizarCampo(nom2);
        estilizarCampo(apell1);
        estilizarCampo(apell2);
        estilizarCampo(direccion);
        estilizarCampo(tele);
        estilizarCampo(movil);
        estilizarCampo(correo);
        estilizarCampo(fecha_nac);
        estilizarCampo(buscarId);

        // 🔽 ComboBox
        estado.setBackground(new java.awt.Color(30, 41, 59));
        estado.setForeground(java.awt.Color.WHITE);

        // 🧵 Tabla
        estilizarTabla();

        // 🔘 Botones
        estilizarBotonPrimario(guardar);
        estilizarBotonSecundario(modificar);
        estilizarBotonSecundario(buscar);
        estilizarBotonSecundario(limpiar);
        estilizarBotonPeligro(inhabilitar);
        estilizarBotonSecundario(regresar);

        // ⭐ Campos obligatorios con asterisco rojo
        jLabel2.setText("<html>Primer Nombre <font color='red'>*</font></html>");
        jLabel4.setText("<html>Primer Apellido <font color='red'>*</font></html>");
        jLabel8.setText("<html>Móvil <font color='red'>*</font></html>");
        jLabel9.setText("<html>Correo <font color='red'>*</font></html>");
    }

    private void estilizarCampo(javax.swing.JTextField campo) {
        campo.setBackground(new java.awt.Color(30, 41, 59));
        campo.setForeground(java.awt.Color.WHITE);
        campo.setCaretColor(java.awt.Color.WHITE);
        campo.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 8, 5, 8));
    }

    private void marcarError(javax.swing.JTextField campo) {
        campo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(220, 38, 38), 2));
    }

    private void limpiarError(javax.swing.JTextField campo) {
        campo.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 8, 5, 8));
    }

    private void estilizarTabla() {

        tablaPersona.setBackground(new java.awt.Color(30, 41, 59));
        tablaPersona.setForeground(java.awt.Color.WHITE);
        tablaPersona.setRowHeight(25);

        tablaPersona.getTableHeader().setBackground(new java.awt.Color(230, 230, 230));
        tablaPersona.getTableHeader().setForeground(new java.awt.Color(33,33,33));
        tablaPersona.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));

        jScrollPane1.getViewport().setBackground(new java.awt.Color(30, 41, 59));
    }

    private void estilizarBotonPrimario(javax.swing.JButton boton) {
        boton.setBackground(new java.awt.Color(59, 130, 246));
        boton.setForeground(java.awt.Color.WHITE);
        boton.setFocusPainted(false);
    }

    private void estilizarBotonSecundario(javax.swing.JButton boton) {
        boton.setBackground(new java.awt.Color(51, 65, 85));
        boton.setForeground(java.awt.Color.WHITE);
        boton.setFocusPainted(false);
    }

    private void estilizarBotonPeligro(javax.swing.JButton boton) {
        boton.setBackground(new java.awt.Color(220, 38, 38));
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
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        Idpersona = new javax.swing.JTextField();
        nom1 = new javax.swing.JTextField();
        nom2 = new javax.swing.JTextField();
        apell1 = new javax.swing.JTextField();
        apell2 = new javax.swing.JTextField();
        direccion = new javax.swing.JTextField();
        tele = new javax.swing.JTextField();
        movil = new javax.swing.JTextField();
        correo = new javax.swing.JTextField();
        fecha_nac = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        estado = new javax.swing.JComboBox<>();
        guardar = new javax.swing.JButton();
        buscar = new javax.swing.JButton();
        modificar = new javax.swing.JButton();
        inhabilitar = new javax.swing.JButton();
        limpiar = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        regresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaPersona = new javax.swing.JTable();
        jLabel14 = new javax.swing.JLabel();
        buscarId = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("ID Persona:");

        jLabel2.setText("Primer Nombre: *");

        jLabel3.setText("Segundo Nombre:");

        jLabel4.setText("Primer Apellido: *");

        jLabel5.setText("Segundo Apellido:");

        jLabel6.setText("Dirección:");

        jLabel7.setText("Teléfono:");

        jLabel8.setText("Móvil: *");

        jLabel9.setText("Correo: *");

        Idpersona.setEditable(false);
        Idpersona.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IdpersonaActionPerformed(evt);
            }
        });

        fecha_nac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fecha_nacActionPerformed(evt);
            }
        });

        jLabel10.setText("Fecha Nacimiento:");

        jLabel11.setText("Formato: yyyy-MM-dd");

        jLabel12.setText("Estado:");

        estado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activo", "Inactivo" }));

        guardar.setText("Guardar");
        guardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                guardarActionPerformed(evt);
            }
        });

        buscar.setText("Consultar");
        buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarActionPerformed(evt);
            }
        });

        modificar.setText("Modificar");
        modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modificarActionPerformed(evt);
            }
        });

        inhabilitar.setText("Inhabilitar");
        inhabilitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                inhabilitarActionPerformed(evt);
            }
        });

        limpiar.setText("Limpiar");
        limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                limpiarActionPerformed(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel13.setText("GESTIÓN PERSONA");

        regresar.setText("Regresar");
        regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                regresarActionPerformed(evt);
            }
        });

        tablaPersona.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID Persona", "Nombre", "Apellido", "Correo", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tablaPersona);

        jLabel14.setText("Buscar por ID:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(regresar)
                        .addGap(126, 126, 126)
                        .addComponent(jLabel13))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addGap(18, 18, 18)
                                        .addComponent(Idpersona, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addGap(18, 18, 18)
                                        .addComponent(nom1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3)
                                            .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel5))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(apell2, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(apell1, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(nom2, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(estado, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel6)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(direccion, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(correo, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(movil)
                                            .addComponent(tele)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel10)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(6, 6, 6)
                                                .addComponent(jLabel11)
                                                .addGap(0, 0, Short.MAX_VALUE))
                                            .addComponent(fecha_nac))))))))
                .addGap(24, 24, 24))
            .addGroup(layout.createSequentialGroup()
                .addGap(126, 126, 126)
                .addComponent(guardar)
                .addGap(18, 18, 18)
                .addComponent(modificar)
                .addGap(18, 18, 18)
                .addComponent(inhabilitar)
                .addGap(18, 18, 18)
                .addComponent(limpiar)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(buscarId, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(buscar)
                .addGap(86, 86, 86))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel13))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(regresar)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(direccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(tele, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(movil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(correo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(fecha_nac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(Idpersona, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nom1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(nom2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(apell1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(apell2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addComponent(jLabel10))))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel11))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(estado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(guardar)
                    .addComponent(modificar)
                    .addComponent(inhabilitar)
                    .addComponent(limpiar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(buscarId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buscar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(52, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void IdpersonaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IdpersonaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IdpersonaActionPerformed

    private void fecha_nacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fecha_nacActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fecha_nacActionPerformed

    private void regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_regresarActionPerformed
        // TODO add your handling code here:
        MenuPrincipal menu = new MenuPrincipal(usuarioLogueado, perfilLogueado);
        menu.setVisible(true);

        this.dispose(); // 🔥 Cierra la gestión
    }//GEN-LAST:event_regresarActionPerformed

    private void guardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_guardarActionPerformed
        // TODO add your handling code here:

        boolean error = false;

        // Limpiar bordes primero
        limpiarError(nom1);
        limpiarError(apell1);
        limpiarError(movil);
        limpiarError(correo);

        // Validaciones
        if (nom1.getText().trim().isEmpty()) {
            marcarError(nom1);
            error = true;
        }

        if (apell1.getText().trim().isEmpty()) {
            marcarError(apell1);
            error = true;
        }

        if (movil.getText().trim().isEmpty()) {
            marcarError(movil);
            error = true;
        }

        if (correo.getText().trim().isEmpty()) {
            marcarError(correo);
            error = true;
        }

        if (error) {
            JOptionPane.showMessageDialog(this,
                    "Complete los campos obligatorios marcados con *");
            return;
        }

        try {

            String nom1Valor = nom1.getText().trim();
            String nom2Valor = nom2.getText().trim();
            String apell1Valor = apell1.getText().trim();
            String apell2Valor = apell2.getText().trim();
            String direccionValor = direccion.getText().trim();
            String teleValor = tele.getText().trim();
            String movilValor = movil.getText().trim();
            String correoValor = correo.getText().trim();

            java.sql.Date fecha;
            try {
                fecha = java.sql.Date.valueOf(fecha_nac.getText().trim());
            } catch (IllegalArgumentException ex) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Formato de fecha inválido. Use yyyy-MM-dd");
                return;
            }

            int estadoValor = estado.getSelectedIndex() == 0 ? 1 : 0;

            dao.PersonaDAO personaDAO = new dao.PersonaDAO();

            boolean resultado = personaDAO.insertar(
                    nom1Valor,
                    nom2Valor,
                    apell1Valor,
                    apell2Valor,
                    direccionValor,
                    teleValor,
                    movilValor,
                    correoValor,
                    fecha,
                    estadoValor
            );

            if (resultado) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Persona registrada correctamente");
                limpiarCampos();
                cargarTabla();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Error al registrar en la base de datos");
            }

        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Error general: " + e.getMessage());
        }
    }//GEN-LAST:event_guardarActionPerformed

    private void buscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buscarActionPerformed
        // TODO add your handling code here:
        if (buscarId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el ID para buscar");
            return;
        }

        try {
            int id = Integer.parseInt(buscarId.getText().trim());

            dao.PersonaDAO dao = new dao.PersonaDAO();
            java.sql.ResultSet rs = dao.buscarPorId(id);

            if (rs.next()) {

                Idpersona.setText(String.valueOf(rs.getInt("idpersona")));
                nom1.setText(rs.getString("nom1"));
                nom2.setText(rs.getString("nom2"));
                apell1.setText(rs.getString("apell1"));
                apell2.setText(rs.getString("apell2"));
                direccion.setText(rs.getString("direccion"));
                tele.setText(rs.getString("tele"));
                movil.setText(rs.getString("movil"));
                correo.setText(rs.getString("correo"));
                //fecha_nac.setText(rs.getDate("fecha_nac").toString());

                java.sql.Date fecha = rs.getDate("fecha_nac");

                if (fecha != null) {
                    fecha_nac.setText(fecha.toString());
                } else {
                    fecha_nac.setText("");
                }

                if (rs.getInt("estado") == 1) {
                    estado.setSelectedIndex(0);
                } else {
                    estado.setSelectedIndex(1);
                }

            } else {
                JOptionPane.showMessageDialog(this, "Persona no encontrada");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_buscarActionPerformed

    private void modificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modificarActionPerformed
        // TODO add your handling code here:
        if (Idpersona.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Primero debe buscar una persona para modificar");
            return;
        }

        try {

            int id = Integer.parseInt(Idpersona.getText().trim());

            java.sql.Date fecha;
            try {
                fecha = java.sql.Date.valueOf(fecha_nac.getText().trim());
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this,
                        "Formato de fecha inválido (yyyy-MM-dd)");
                return;
            }

            int estadoValor = estado.getSelectedIndex() == 0 ? 1 : 0;

            dao.PersonaDAO dao = new dao.PersonaDAO();

            boolean resultado = dao.actualizar(
                    id,
                    nom1.getText().trim(),
                    nom2.getText().trim(),
                    apell1.getText().trim(),
                    apell2.getText().trim(),
                    direccion.getText().trim(),
                    tele.getText().trim(),
                    movil.getText().trim(),
                    correo.getText().trim(),
                    fecha,
                    estadoValor
            );

            if (resultado) {
                JOptionPane.showMessageDialog(this,
                        "Persona actualizada correctamente");
                cargarTabla();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al actualizar");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_modificarActionPerformed

    private void inhabilitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inhabilitarActionPerformed
        // TODO add your handling code here:
        if (Idpersona.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Primero debe buscar una persona");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de inhabilitar esta persona?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int id = Integer.parseInt(Idpersona.getText().trim());

            dao.PersonaDAO dao = new dao.PersonaDAO();
            boolean resultado = dao.inhabilitar(id);

            if (resultado) {
                JOptionPane.showMessageDialog(this,
                        "Persona inhabilitada correctamente");
                cargarTabla();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al inhabilitar");
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_inhabilitarActionPerformed

    private void limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_limpiarActionPerformed
        // TODO add your handling code here:
        limpiarCampos();
    }//GEN-LAST:event_limpiarActionPerformed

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
            java.util.logging.Logger.getLogger(GestionPersona.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GestionPersona.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GestionPersona.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GestionPersona.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GestionPersona().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Idpersona;
    private javax.swing.JTextField apell1;
    private javax.swing.JTextField apell2;
    private javax.swing.JButton buscar;
    private javax.swing.JTextField buscarId;
    private javax.swing.JTextField correo;
    private javax.swing.JTextField direccion;
    private javax.swing.JComboBox<String> estado;
    private javax.swing.JTextField fecha_nac;
    private javax.swing.JButton guardar;
    private javax.swing.JButton inhabilitar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton limpiar;
    private javax.swing.JButton modificar;
    private javax.swing.JTextField movil;
    private javax.swing.JTextField nom1;
    private javax.swing.JTextField nom2;
    private javax.swing.JButton regresar;
    private javax.swing.JTable tablaPersona;
    private javax.swing.JTextField tele;
    // End of variables declaration//GEN-END:variables
}
