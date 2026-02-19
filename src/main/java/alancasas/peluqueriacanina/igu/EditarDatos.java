package alancasas.peluqueriacanina.igu;

import alancasas.peluqueriacanina.logica.ControladoraLogica;
import alancasas.peluqueriacanina.logica.entidades.Dueno;
import alancasas.peluqueriacanina.logica.entidades.Mascota;
import java.awt.Color;
import javax.swing.JDialog;
import javax.swing.JOptionPane;

public class EditarDatos extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EditarDatos.class.getName());

    ControladoraLogica control = new ControladoraLogica();
    int id;

    public EditarDatos(int id) {
        this.id = id;
        //control = new ControladoraLogica(); //Si se hace asi, la variable de arriba debe ser solo ControladoraLogica controladora;
        initComponents();
        cargarDatosAlForm(id); //carga el registro al formulario de Editar
        this.setResizable(false); //Hace que no sea reescalable (evita romper le diseño)
        this.setFocusable(true); //Evita que ponga directamente el focus del teclado(el usuario debe hacer click en los campos)
        this.requestFocusInWindow();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_base_cargar_datos = new javax.swing.JPanel();
        titulo_label = new javax.swing.JLabel();
        img_cargar_datos = new javax.swing.JLabel();
        panel_formulario = new javax.swing.JPanel();
        label_nombre = new javax.swing.JLabel();
        label_raza = new javax.swing.JLabel();
        label_color = new javax.swing.JLabel();
        label_alergico = new javax.swing.JLabel();
        labe_atencion = new javax.swing.JLabel();
        label_nombre_dueno = new javax.swing.JLabel();
        label_tel_dueno = new javax.swing.JLabel();
        label_observaciones = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        txt_raza = new javax.swing.JTextField();
        txt_color = new javax.swing.JTextField();
        combo_alergico = new javax.swing.JComboBox<>();
        combo_atencion_esp = new javax.swing.JComboBox<>();
        txt_nombre_dueno = new javax.swing.JTextField();
        txt_tel_dueno = new javax.swing.JTextField();
        area_observaciones = new javax.swing.JScrollPane();
        area_txt_observ = new javax.swing.JTextArea();
        panel_btns = new javax.swing.JPanel();
        btn_guardar = new javax.swing.JButton();
        btn_limpiar = new javax.swing.JButton();
        btn_volver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panel_base_cargar_datos.setBackground(new java.awt.Color(255, 255, 255));
        panel_base_cargar_datos.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        titulo_label.setFont(new java.awt.Font("Segoe UI", 0, 48)); // NOI18N
        titulo_label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo_label.setText("Editar Datos");

        img_cargar_datos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        img_cargar_datos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/dog5.png"))); // NOI18N

        panel_formulario.setBackground(new java.awt.Color(255, 255, 255));

        label_nombre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        label_nombre.setText("Nombre");

        label_raza.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        label_raza.setText("Raza");

        label_color.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        label_color.setText("Color");

        label_alergico.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        label_alergico.setText("Alergico");

        labe_atencion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labe_atencion.setText("Atencion especial");

        label_nombre_dueno.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        label_nombre_dueno.setText("Nombre dueño");

        label_tel_dueno.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        label_tel_dueno.setText("Tel. dueño");

        label_observaciones.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        label_observaciones.setText("Observaciones");

        txt_nombre.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_nombre.setForeground(new java.awt.Color(51, 102, 255));
        txt_nombre.setText("Inserte el nombre de la mascota");
        txt_nombre.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_nombreFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_nombreFocusLost(evt);
            }
        });

        txt_raza.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_raza.setForeground(new java.awt.Color(51, 102, 255));
        txt_raza.setText("Inserte la raza");
        txt_raza.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_razaFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_razaFocusLost(evt);
            }
        });

        txt_color.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_color.setForeground(new java.awt.Color(51, 102, 255));
        txt_color.setText("Inserte el color");
        txt_color.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_colorFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_colorFocusLost(evt);
            }
        });

        combo_alergico.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        combo_alergico.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "Si", "No" }));

        combo_atencion_esp.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        combo_atencion_esp.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "Si", "No" }));

        txt_nombre_dueno.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_nombre_dueno.setForeground(new java.awt.Color(51, 102, 255));
        txt_nombre_dueno.setText("Inserte el nombre del dueño");
        txt_nombre_dueno.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_nombre_duenoFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_nombre_duenoFocusLost(evt);
            }
        });

        txt_tel_dueno.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_tel_dueno.setForeground(new java.awt.Color(51, 102, 255));
        txt_tel_dueno.setText("Inserte el telefono del dueño");
        txt_tel_dueno.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txt_tel_duenoFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_tel_duenoFocusLost(evt);
            }
        });

        area_txt_observ.setColumns(20);
        area_txt_observ.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        area_txt_observ.setLineWrap(true);
        area_txt_observ.setRows(5);
        area_txt_observ.setWrapStyleWord(true);
        area_observaciones.setViewportView(area_txt_observ);

        javax.swing.GroupLayout panel_formularioLayout = new javax.swing.GroupLayout(panel_formulario);
        panel_formulario.setLayout(panel_formularioLayout);
        panel_formularioLayout.setHorizontalGroup(
            panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_formularioLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_formularioLayout.createSequentialGroup()
                        .addComponent(label_observaciones, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(area_observaciones, javax.swing.GroupLayout.DEFAULT_SIZE, 426, Short.MAX_VALUE))
                    .addGroup(panel_formularioLayout.createSequentialGroup()
                        .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel_formularioLayout.createSequentialGroup()
                                .addComponent(label_tel_dueno, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txt_tel_dueno, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_formularioLayout.createSequentialGroup()
                                .addComponent(label_nombre_dueno, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txt_nombre_dueno, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_formularioLayout.createSequentialGroup()
                                .addComponent(label_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_formularioLayout.createSequentialGroup()
                                .addComponent(label_raza, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txt_raza, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_formularioLayout.createSequentialGroup()
                                .addComponent(label_color, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txt_color, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_formularioLayout.createSequentialGroup()
                                .addComponent(labe_atencion, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(combo_atencion_esp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_formularioLayout.createSequentialGroup()
                                .addComponent(label_alergico, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(combo_alergico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panel_formularioLayout.setVerticalGroup(
            panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_formularioLayout.createSequentialGroup()
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(label_nombre)
                    .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(label_raza)
                    .addComponent(txt_raza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(label_color)
                    .addComponent(txt_color, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(label_alergico)
                    .addComponent(combo_alergico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labe_atencion)
                    .addComponent(combo_atencion_esp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(label_nombre_dueno)
                    .addComponent(txt_nombre_dueno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(label_tel_dueno)
                    .addComponent(txt_tel_dueno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panel_formularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_formularioLayout.createSequentialGroup()
                        .addComponent(label_observaciones)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panel_formularioLayout.createSequentialGroup()
                        .addComponent(area_observaciones, javax.swing.GroupLayout.DEFAULT_SIZE, 121, Short.MAX_VALUE)
                        .addContainerGap())))
        );

        btn_guardar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btn_guardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/save1.jpg"))); // NOI18N
        btn_guardar.setText(" Guardar");
        btn_guardar.addActionListener(this::btn_guardarActionPerformed);

        btn_limpiar.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btn_limpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/clean01.png"))); // NOI18N
        btn_limpiar.setText(" Limpiar");
        btn_limpiar.addActionListener(this::btn_limpiarActionPerformed);

        btn_volver.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btn_volver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/back1.png"))); // NOI18N
        btn_volver.setText(" Volver");
        btn_volver.addActionListener(this::btn_volverActionPerformed);

        javax.swing.GroupLayout panel_btnsLayout = new javax.swing.GroupLayout(panel_btns);
        panel_btns.setLayout(panel_btnsLayout);
        panel_btnsLayout.setHorizontalGroup(
            panel_btnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_btnsLayout.createSequentialGroup()
                .addContainerGap(105, Short.MAX_VALUE)
                .addComponent(btn_volver, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(97, 97, 97)
                .addComponent(btn_limpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(95, 95, 95)
                .addComponent(btn_guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(103, 103, 103))
        );
        panel_btnsLayout.setVerticalGroup(
            panel_btnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_btnsLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(panel_btnsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_limpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_volver, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout panel_base_cargar_datosLayout = new javax.swing.GroupLayout(panel_base_cargar_datos);
        panel_base_cargar_datos.setLayout(panel_base_cargar_datosLayout);
        panel_base_cargar_datosLayout.setHorizontalGroup(
            panel_base_cargar_datosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_base_cargar_datosLayout.createSequentialGroup()
                .addGap(212, 212, 212)
                .addComponent(titulo_label, javax.swing.GroupLayout.PREFERRED_SIZE, 480, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panel_base_cargar_datosLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel_base_cargar_datosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panel_base_cargar_datosLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(panel_btns, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(panel_base_cargar_datosLayout.createSequentialGroup()
                        .addComponent(panel_formulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(img_cargar_datos, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panel_base_cargar_datosLayout.setVerticalGroup(
            panel_base_cargar_datosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_base_cargar_datosLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(titulo_label)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panel_base_cargar_datosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panel_formulario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(img_cargar_datos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panel_btns, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel_base_cargar_datos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel_base_cargar_datos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_volverActionPerformed
        VerDatos verDatos = new VerDatos(); //Creo instancia de la ventana ver datos
        verDatos.setVisible(true); //Hago la ventana principal visible
        verDatos.setLocationRelativeTo(null); //Que aparezca en el medio
        this.dispose();//Cierro la ventana actual y libero recursos
    }//GEN-LAST:event_btn_volverActionPerformed

    private void btn_guardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_guardarActionPerformed

        String nombreMasco = txt_nombre.getText();
        String raza = txt_raza.getText();
        String color = txt_color.getText();
        String alergico = (String) combo_alergico.getSelectedItem();
        String atenEsp = (String) combo_atencion_esp.getSelectedItem();
        String nombreDueno = txt_nombre_dueno.getText();
        String telDueno = txt_tel_dueno.getText();
        String observaciones = area_txt_observ.getText();

        if (validarFormulario()) {

            if (!confirmarAccion("¿Desea guardar los cambios?", "Confirmación")) {
                return;
            }

            /*Traer mascota*/
            Mascota masco = control.buscarMascota(id);

            /*Traer dueño*/
            Dueno dueno = masco.getDueno();

            /*Seteo al dueño*/
            dueno.setNombre_dueno(nombreDueno);
            dueno.setCel_dueno(telDueno);
            //Observacion: no cambiamos el id

            /*Actualizo dueño en la bd*/
            control.editarDueno(dueno);

            /*Seteo a la mascota*/
            masco.setNombre_masc(nombreMasco);
            masco.setRaza(raza);
            masco.setColor(color);
            masco.setAlergico(alergico);
            masco.setAtenc_esp(atenEsp);
            masco.setDueno(dueno);
            masco.setObservaciones(observaciones);

            /*Actualizo mascota en la bd*/
            control.editarMascota(masco);

            this.btn_limpiarActionPerformed(evt); //borra le formulario luego del guardado

            mostrarMensaje("Se edito correctamente", "info", "Titulo"); //mensaje de confirmacion

            this.btn_volverActionPerformed(evt); //regreso a la pantalla de ver registros
        } else {
            mostrarMensaje("Debe completar todos los campos para validar la edicion del registro", "info", "Titulo");
        }

        //this.dispose(); cierra la ventana pero no lo necesitamos aca

    }//GEN-LAST:event_btn_guardarActionPerformed

    //EVENTO FOCUS (MEJOR QUE EL DE CLICK DE MOUSE)
    private void txt_nombreFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_nombreFocusGained
        if (String.valueOf(txt_nombre.getText()).equals("Inserte el nombre de la mascota")) {
            txt_nombre.setText(""); //Si dejas un espacio sigue siendo un caracter
            txt_nombre.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_nombreFocusGained

    private void txt_nombreFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_nombreFocusLost
        if ((txt_nombre.getText()).isEmpty()) {
            txt_nombre.setText("Inserte el nombre de la mascota");
            txt_nombre.setForeground(new Color(51, 102, 255));
        }
    }//GEN-LAST:event_txt_nombreFocusLost

    private void txt_razaFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_razaFocusGained
        if (String.valueOf(txt_raza.getText()).equals("Inserte la raza")) {
            txt_raza.setText(""); //Si dejas un espacio sigue siendo un caracter
            txt_raza.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_razaFocusGained

    private void txt_razaFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_razaFocusLost
        if ((txt_raza.getText()).isEmpty()) {
            txt_raza.setText("Inserte la raza");
            txt_raza.setForeground(new Color(51, 102, 255));
        }
    }//GEN-LAST:event_txt_razaFocusLost

    private void txt_colorFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_colorFocusGained
        if (String.valueOf(txt_color.getText()).equals("Inserte el color")) {
            txt_color.setText(""); //Si dejas un espacio sigue siendo un caracter
            txt_color.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_colorFocusGained

    private void txt_colorFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_colorFocusLost
        if ((txt_color.getText()).isEmpty()) {
            txt_color.setText("Inserte el color");
            txt_color.setForeground(new Color(51, 102, 255));
        }
    }//GEN-LAST:event_txt_colorFocusLost

    private void txt_nombre_duenoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_nombre_duenoFocusGained
        if (String.valueOf(txt_nombre_dueno.getText()).equals("Inserte el nombre del dueño")) {
            txt_nombre_dueno.setText(""); //Si dejas un espacio sigue siendo un caracter
            txt_nombre_dueno.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_nombre_duenoFocusGained

    private void txt_nombre_duenoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_nombre_duenoFocusLost
        if ((txt_nombre_dueno.getText()).isEmpty()) {
            txt_nombre_dueno.setText("Inserte el nombre del dueño");
            txt_nombre_dueno.setForeground(new Color(51, 102, 255));
        }
    }//GEN-LAST:event_txt_nombre_duenoFocusLost

    private void txt_tel_duenoFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_tel_duenoFocusGained
        if (String.valueOf(txt_tel_dueno.getText()).equals("Inserte el telefono del dueño")) {
            txt_tel_dueno.setText(""); //Si dejas un espacio sigue siendo un caracter
            txt_tel_dueno.setForeground(Color.black);
        }
    }//GEN-LAST:event_txt_tel_duenoFocusGained

    private void txt_tel_duenoFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_tel_duenoFocusLost
        if ((txt_tel_dueno.getText()).isEmpty()) {
            txt_tel_dueno.setText("Inserte el telefono del dueño");
            txt_tel_dueno.setForeground(new Color(51, 102, 255));
        }
    }//GEN-LAST:event_txt_tel_duenoFocusLost

    private void btn_limpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limpiarActionPerformed
        txt_nombre.setForeground(new Color(51, 102, 255));
        txt_raza.setForeground(new Color(51, 102, 255));
        txt_color.setForeground(new Color(51, 102, 255));
        txt_nombre_dueno.setForeground(new Color(51, 102, 255));
        txt_tel_dueno.setForeground(new Color(51, 102, 255));

        txt_nombre.setText("Inserte el nombre de la mascota");
        txt_raza.setText("Inserte la raza");
        txt_color.setText("Inserte el color");
        combo_alergico.setSelectedIndex(0);
        combo_atencion_esp.setSelectedIndex(0);
        txt_nombre_dueno.setText("Inserte el nombre del dueño");
        txt_tel_dueno.setText("Inserte el telefono del dueño");
        area_txt_observ.setText("");
    }//GEN-LAST:event_btn_limpiarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane area_observaciones;
    private javax.swing.JTextArea area_txt_observ;
    private javax.swing.JButton btn_guardar;
    private javax.swing.JButton btn_limpiar;
    private javax.swing.JButton btn_volver;
    private javax.swing.JComboBox<String> combo_alergico;
    private javax.swing.JComboBox<String> combo_atencion_esp;
    private javax.swing.JLabel img_cargar_datos;
    private javax.swing.JLabel labe_atencion;
    private javax.swing.JLabel label_alergico;
    private javax.swing.JLabel label_color;
    private javax.swing.JLabel label_nombre;
    private javax.swing.JLabel label_nombre_dueno;
    private javax.swing.JLabel label_observaciones;
    private javax.swing.JLabel label_raza;
    private javax.swing.JLabel label_tel_dueno;
    private javax.swing.JPanel panel_base_cargar_datos;
    private javax.swing.JPanel panel_btns;
    private javax.swing.JPanel panel_formulario;
    private javax.swing.JLabel titulo_label;
    private javax.swing.JTextField txt_color;
    private javax.swing.JTextField txt_nombre;
    private javax.swing.JTextField txt_nombre_dueno;
    private javax.swing.JTextField txt_raza;
    private javax.swing.JTextField txt_tel_dueno;
    // End of variables declaration//GEN-END:variables

    private void cargarDatosAlForm(int id) {
        Mascota masco = control.buscarMascota(id);
        /*Setear el formulario con los datos de la mascota*/
        txt_nombre.setText(masco.getNombre_masc());
        txt_raza.setText(masco.getRaza());
        txt_color.setText(masco.getColor());

        if (masco.getAlergico().equals("Si")) {
            combo_alergico.setSelectedIndex(1);
        } else if (masco.getAlergico().equals("No")) {
            combo_alergico.setSelectedIndex(2);
        } else {
            combo_alergico.setSelectedIndex(0);
        }

        if (masco.getAtenc_esp().equals("Si")) {
            combo_atencion_esp.setSelectedIndex(1);
        } else if (masco.getAlergico().equals("No")) {
            combo_atencion_esp.setSelectedIndex(2);
        } else {
            combo_atencion_esp.setSelectedIndex(0);
        }

        txt_nombre_dueno.setText(masco.getDueno().getNombre_dueno());
        txt_tel_dueno.setText(masco.getDueno().getCel_dueno());
        area_txt_observ.setText(masco.getObservaciones());
    }

    private void mostrarMensaje(String mensaje, String tipo, String titulo) {
        JOptionPane optionPane = new JOptionPane(mensaje);
        if (tipo.equals("info")) {
            optionPane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
        } else if (tipo.equals("error")) {
            optionPane.setMessageType(JOptionPane.ERROR_MESSAGE);
        }

        JDialog dialog = optionPane.createDialog(titulo);
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);
    }

    /*AVISO DE CONFIRMACION (usando en boton guardar -modificar-)*/
    private boolean confirmarAccion(String mensaje, String titulo) {
        int opcion = JOptionPane.showConfirmDialog(
                this,
                mensaje,
                titulo,
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        return opcion == JOptionPane.YES_OPTION;
    }

    private boolean validarFormulario() {

        if (txt_nombre.getText().equalsIgnoreCase("Inserte el nombre de la mascota") || txt_nombre.getText().isBlank()) {
            return false;
        } else if (txt_raza.getText().equalsIgnoreCase("Inserte la raza") || txt_raza.getText().isBlank()) {
            return false;
        } else if (txt_color.getText().equalsIgnoreCase("Inserte el color") || txt_color.getText().isBlank()) {
            return false;
        } else if (combo_alergico.getSelectedItem().equals("-")) {
            return false;
        } else if (combo_atencion_esp.getSelectedItem().equals("-")) {
            return false;
        } else if (txt_nombre_dueno.getText().equalsIgnoreCase("Inserte el nombre del dueño") || txt_nombre_dueno.getText().isBlank()) {
            return false;
        } else if (txt_tel_dueno.getText().equalsIgnoreCase("Inserte el telefono del dueño") || txt_tel_dueno.getText().isBlank()) {
            return false;
        } else {
            return true;
        }
    }

}
