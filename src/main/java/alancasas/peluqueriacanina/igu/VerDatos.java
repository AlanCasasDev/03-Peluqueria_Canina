
package alancasas.peluqueriacanina.igu;

import alancasas.peluqueriacanina.logica.ControladoraLogica;
import alancasas.peluqueriacanina.logica.entidades.Mascota;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class VerDatos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VerDatos.class.getName());

    ControladoraLogica control = null;
    
    public VerDatos() {
        initComponents();
        control = new ControladoraLogica(); //En cargar datos se hizo de otra forma, ambas son validas
        this.setResizable(false); //Hace que no sea reescalable (evita romper le diseño)
        this.setFocusable(true); //Evita que ponga directamente el focus del teclado(el usuario debe hacer click en los campos)
        this.requestFocusInWindow();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_base_ver_datos = new javax.swing.JPanel();
        titulo_label = new javax.swing.JLabel();
        panel_tabla = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_mascotas = new javax.swing.JTable();
        titulo_formulario = new javax.swing.JLabel();
        btn_eliminar = new javax.swing.JButton();
        btn_editar = new javax.swing.JButton();
        btn_volver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        titulo_label.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        titulo_label.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titulo_label.setText("Ver Datos");

        panel_tabla.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        tabla_mascotas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tabla_mascotas);

        titulo_formulario.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        titulo_formulario.setText("Datos de mascotas");

        btn_eliminar.setText("Eliminar");
        btn_eliminar.addActionListener(this::btn_eliminarActionPerformed);

        btn_editar.setText("Editar");
        btn_editar.addActionListener(this::btn_editarActionPerformed);

        btn_volver.setText("Volver");
        btn_volver.addActionListener(this::btn_volverActionPerformed);

        javax.swing.GroupLayout panel_tablaLayout = new javax.swing.GroupLayout(panel_tabla);
        panel_tabla.setLayout(panel_tablaLayout);
        panel_tablaLayout.setHorizontalGroup(
            panel_tablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_tablaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titulo_formulario, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panel_tablaLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jScrollPane1)
                .addGap(18, 18, 18)
                .addGroup(panel_tablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_editar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_volver, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );
        panel_tablaLayout.setVerticalGroup(
            panel_tablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_tablaLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titulo_formulario, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                .addGroup(panel_tablaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_tablaLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panel_tablaLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(btn_eliminar)
                        .addGap(18, 18, 18)
                        .addComponent(btn_editar)
                        .addGap(18, 18, 18)
                        .addComponent(btn_volver)))
                .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout panel_base_ver_datosLayout = new javax.swing.GroupLayout(panel_base_ver_datos);
        panel_base_ver_datos.setLayout(panel_base_ver_datosLayout);
        panel_base_ver_datosLayout.setHorizontalGroup(
            panel_base_ver_datosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_base_ver_datosLayout.createSequentialGroup()
                .addGap(490, 490, 490)
                .addComponent(titulo_label, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(493, Short.MAX_VALUE))
            .addGroup(panel_base_ver_datosLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panel_tabla, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panel_base_ver_datosLayout.setVerticalGroup(
            panel_base_ver_datosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_base_ver_datosLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(titulo_label)
                .addGap(18, 18, 18)
                .addComponent(panel_tabla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panel_base_ver_datos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panel_base_ver_datos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_volverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_volverActionPerformed
        Principal principal = new Principal(); //Creo instancia de la ventana principal
        principal.setVisible(true); //Hago la ventana principal visible
        principal.setLocationRelativeTo(null); //Que aparezca en el medio
        this.dispose();//Cierro la ventana actual y libero recursos
    }//GEN-LAST:event_btn_volverActionPerformed

    // Evento de JFrame para que cuando se abra cargue la tabla con la base de datos TODO
    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        cargarTabla();
    }//GEN-LAST:event_formWindowOpened

    private void btn_eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminarActionPerformed

        
        if(tabla_mascotas.getRowCount() >0){        //Que haya registros
            
            if(tabla_mascotas.getSelectedRow() != -1){      //Que este seleccionado un registro
                //obtengo la id
                int id = Integer.parseInt(String.valueOf(tabla_mascotas.getValueAt(tabla_mascotas.getSelectedRow(),0)));
                
                /*Aviso de confiamacion*/
                if (!confirmarAccion("¿Desea borrar el registro con id: "+id+"?"
                        + "\nNombre Mascota: " +tabla_mascotas.getValueAt(tabla_mascotas.getSelectedRow(),1)
                        + "\nRaza: " +tabla_mascotas.getValueAt(tabla_mascotas.getSelectedRow(),2)
                        + "\nDueño: "+tabla_mascotas.getValueAt(tabla_mascotas.getSelectedRow(),6)
                        , "Confirmación")) {
                    return;
                }
                
                control.borrarMascota(id); //borra la mascota TODO pero deja el dueño
                cargarTabla(); //Se vuelve a cargar la tabla para actualizar los cambios  
                mostrarMensaje("Se borro un registro", "info", "Borrado de mascota"); //JOpane
                              
            } else {
                mostrarMensaje("No se selecciono ninguna mascota", "error", "Error al eliminar");
            }
            
        } else {
            mostrarMensaje("No hay nada que eliminar en la tabla", "error", "Error al eliminar");
        }
        
    }//GEN-LAST:event_btn_eliminarActionPerformed

    private void btn_editarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_editarActionPerformed
        
        //Control que haya registros
        if(tabla_mascotas.getRowCount() >0){        
            //Control que haya un registro seleccionado
            if(tabla_mascotas.getSelectedRow() != -1){      //Que este seleccionado un registro
                //obtengo la id
                int id = Integer.parseInt(String.valueOf(tabla_mascotas.getValueAt(tabla_mascotas.getSelectedRow(),0)));
                
                EditarDatos pantEditar = new EditarDatos(id);
                pantEditar.setVisible(true);
                pantEditar.setLocationRelativeTo(null); //Que aparezca en el medio
                this.setVisible(false);
                //control.editarMascota(id);
                //mostrarMensaje("Se modifico un registro correctamente", "info", "Edicion de mascota"); //JOpane
                              
            } else {
                mostrarMensaje("No se selecciono ninguna mascota", "error", "Error al editar");
            }
            
        } else {
            mostrarMensaje("No hay nada que editar en la tabla", "error", "Error al editar");
        }
    }//GEN-LAST:event_btn_editarActionPerformed




    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_editar;
    private javax.swing.JButton btn_eliminar;
    private javax.swing.JButton btn_volver;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panel_base_ver_datos;
    private javax.swing.JPanel panel_tabla;
    private javax.swing.JTable tabla_mascotas;
    private javax.swing.JLabel titulo_formulario;
    private javax.swing.JLabel titulo_label;
    // End of variables declaration//GEN-END:variables

    private void cargarTabla() {        
        //definir el modelo que queremos para la tabla
        DefaultTableModel model_tabla = new DefaultTableModel() {
            
            @Override
            public boolean isCellEditable(int fila, int colum){
                return false; //La tabla NO ES MODIFICABLE
            }
        };
        //Nombre de los titulos de las columnas
        String titulos[] = {"ID","Nombre","Raza","Color","Alergico","Aten.Esp.","Dueño","Tel.Dueño"};
        model_tabla.setColumnIdentifiers(titulos); //Crea las columnas con los nombres del array
        
        //Seteamos el modelo al elemento tabla. (Configuramos como sera la tabla)
        tabla_mascotas.setModel(model_tabla);
        
        
        //Carga de los datos desde la BD a la tabla
        //Trae desde la BD a una lista
        List<Mascota> listaMascotas = control.traerMascotas();
        //Si la lista no esta vacia, pasa cada mascota a un objeto
        if(listaMascotas!=null){
            for(Mascota masco: listaMascotas){
                Object[] objeto = {
                    masco.getNum_cliente(), 
                    masco.getNombre_masc(),masco.getRaza(), 
                    masco.getColor(), 
                    masco.getAlergico(),
                    masco.getAtenc_esp(),
                    masco.getDueno().getNombre_dueno(),
                    masco.getDueno().getCel_dueno()
                };
                //agrega el objeto a la fila de la tabla en el mismo orden de atributos que se fijo arriba
                model_tabla.addRow(objeto);
            }
        }       
    }
    private void mostrarMensaje(String mensaje, String tipo, String titulo){
        JOptionPane optionPane = new JOptionPane(mensaje);
        if(tipo.equals("info")){
        optionPane.setMessageType(JOptionPane.INFORMATION_MESSAGE);
        } else if (tipo.equals("error")){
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
}
