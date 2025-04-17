package diseno;

import java.time.DateTimeException;
import logica.LibroLogica;
import logica.PrestamoLogica;
import modelo.Alumno;
import modelo.Libro;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.List;

public class RealizarPrestamo extends javax.swing.JFrame {
    private LibroLogica libroLogica;
    private PrestamoLogica prestamoLogica;

    public RealizarPrestamo() {
        initComponents();
        setLocationRelativeTo(null);
        libroLogica = new LibroLogica();
        prestamoLogica = new PrestamoLogica();
    }

    private void buscarLibro() {
        String nombre = NombreLibro.getText();
        List<Libro> libros = libroLogica.buscarPorNombre(nombre);
        
        DefaultTableModel modelo = (DefaultTableModel) Tabla_Realizacion_de_Prestamo.getModel();
        modelo.setRowCount(0);

        for (Libro libro : libros) {
            if (!libro.isPrestado()) {
                modelo.addRow(new Object[]{
                    libro.getNombre(),
                    libro.getGenero(),
                    libro.getEditorial(),
                    libro.getAutor()
                });
            } else {
                JOptionPane.showMessageDialog(this, "Este libro ya está prestado y no puede ser solicitado.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void realizarPrestamo() {
    if (!Responsabilidad.isSelected() || !Terminos_y_Condiciones.isSelected()) {
        JOptionPane.showMessageDialog(this, "Debe aceptar los términos y condiciones.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    Alumno usuarioActual = Alumno.obtenerUsuarioEnSesion();
    if (usuarioActual == null) {
        JOptionPane.showMessageDialog(this, "Error: No hay usuario en sesión.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    int filaSeleccionada = Tabla_Realizacion_de_Prestamo.getSelectedRow();
    if (filaSeleccionada == -1) {
        JOptionPane.showMessageDialog(this, "Debe seleccionar un libro de la tabla.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String nombreLibro = (String) Tabla_Realizacion_de_Prestamo.getValueAt(filaSeleccionada, 0);
    Libro libro = libroLogica.obtenerLibro(nombreLibro);

    if (libro == null) {
        JOptionPane.showMessageDialog(this, "Libro no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    if (libro.isPrestado()) {
        JOptionPane.showMessageDialog(this, "Este libro ya está prestado por otro usuario.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        // Validar y obtener fechas
        LocalDate fechaInicio = obtenerFechaDesdeCampos(Dia_Inicio, Mes_Inicio, Year_Inicio);
        LocalDate fechaFin = obtenerFechaDesdeCampos(Dia_Final, Mes_Final, Year_Final);
        
        // Validar que la fecha final no sea mayor a 30 días después de la fecha de inicio
        LocalDate fechaMaximaPermitida = fechaInicio.plusDays(30);
        
        if (fechaFin.isAfter(fechaMaximaPermitida)) {
            JOptionPane.showMessageDialog(this, 
                "El período de préstamo no puede exceder los 30 días.\n" +
                "Fecha máxima permitida: " + fechaMaximaPermitida, 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (fechaFin.isBefore(fechaInicio)) {
            JOptionPane.showMessageDialog(this, 
                "La fecha final no puede ser anterior a la fecha de inicio.", 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (prestamoLogica.realizarPrestamo(usuarioActual.getNombre(), libro, fechaInicio, fechaFin)) {
            JOptionPane.showMessageDialog(this, "Préstamo realizado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo realizar el préstamo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } catch (DateTimeException | NumberFormatException e) {
        JOptionPane.showMessageDialog(this, 
            "Fecha inválida. Por favor ingrese una fecha válida.", 
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}

// Método auxiliar para obtener LocalDate desde los campos de texto
private LocalDate obtenerFechaDesdeCampos(JTextField dia, JTextField mes, JTextField año) {
    int d = Integer.parseInt(dia.getText());
    int m = Integer.parseInt(mes.getText());
    int a = Integer.parseInt(año.getText());
    
    // Validar valores básicos
    if (d < 1 || d > 31 || m < 1 || m > 12 || a < LocalDate.now().getYear()) {
        throw new DateTimeException("Fecha inválida");
    }
    
    return LocalDate.of(a, m, d);
}

    private void Clausula_TyCActionPerformed(java.awt.event.ActionEvent evt) {                                             
        JOptionPane.showMessageDialog(this, 
            "Términos y condiciones de la biblioteca:\n\n" +
            "- El préstamo máximo es de 30 días.\n" +
            "- No se puede solicitar otro libro si ya tiene un préstamo en curso.\n" +
            "- Debe aceptar la responsabilidad de devolución.", 
            "Términos y Condiciones", JOptionPane.INFORMATION_MESSAGE);
    }

   
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btn_Salir = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        NombreLibro = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_Realizacion_de_Prestamo = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        Dia_Inicio = new javax.swing.JTextField();
        Dia_Final = new javax.swing.JTextField();
        btn_Realizar_Prestamo = new javax.swing.JButton();
        btn_VolverMenu = new javax.swing.JToggleButton();
        Mes_Final = new javax.swing.JTextField();
        Year_Final = new javax.swing.JTextField();
        Mes_Inicio = new javax.swing.JTextField();
        Year_Inicio = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        Responsabilidad = new javax.swing.JCheckBox();
        Terminos_y_Condiciones = new javax.swing.JCheckBox();
        btn_BuscarLibro = new javax.swing.JButton();
        btn_TerminosCondiciones = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        jLabel4.setText("jLabel4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("REALIZAR PRESTAMO");

        btn_Salir.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btn_Salir.setForeground(new java.awt.Color(255, 255, 255));
        btn_Salir.setText("X");
        btn_Salir.setBorder(null);
        btn_Salir.setContentAreaFilled(false);
        btn_Salir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SalirActionPerformed(evt);
            }
        });

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/11208132 (1).png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(218, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addGap(161, 161, 161)
                .addComponent(btn_Salir)
                .addGap(18, 18, 18))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btn_Salir)))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 680, -1));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Ingresa la fecha de inicio:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 230, -1, -1));

        NombreLibro.setBackground(new java.awt.Color(255, 255, 255));
        NombreLibro.setBorder(null);
        NombreLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NombreLibroActionPerformed(evt);
            }
        });
        jPanel2.add(NombreLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 60, 310, -1));

        Tabla_Realizacion_de_Prestamo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "NOMBRE", "GENERO", "Editorial", "AUTOR"
            }
        ));
        jScrollPane1.setViewportView(Tabla_Realizacion_de_Prestamo);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 130, -1, 66));

        jButton1.setText("Volver a menu");
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(204, 549, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Nombre del libro:");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 40, 233, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Ingresa la fecha de salida:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 230, -1, -1));

        Dia_Inicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Dia_InicioActionPerformed(evt);
            }
        });
        jPanel2.add(Dia_Inicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 260, 27, -1));

        Dia_Final.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Dia_FinalActionPerformed(evt);
            }
        });
        jPanel2.add(Dia_Final, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 250, 26, -1));

        btn_Realizar_Prestamo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (11) (1).png"))); // NOI18N
        btn_Realizar_Prestamo.setBorder(null);
        btn_Realizar_Prestamo.setBorderPainted(false);
        btn_Realizar_Prestamo.setContentAreaFilled(false);
        btn_Realizar_Prestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Realizar_PrestamoActionPerformed(evt);
            }
        });
        jPanel2.add(btn_Realizar_Prestamo, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 400, -1, -1));

        btn_VolverMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (10) (1).png"))); // NOI18N
        btn_VolverMenu.setBorder(null);
        btn_VolverMenu.setBorderPainted(false);
        btn_VolverMenu.setContentAreaFilled(false);
        btn_VolverMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_VolverMenuActionPerformed(evt);
            }
        });
        jPanel2.add(btn_VolverMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 400, 60, -1));

        Mes_Final.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mes_FinalActionPerformed(evt);
            }
        });
        jPanel2.add(Mes_Final, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 250, 26, -1));

        Year_Final.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Year_FinalActionPerformed(evt);
            }
        });
        jPanel2.add(Year_Final, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 250, 26, -1));

        Mes_Inicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Mes_InicioActionPerformed(evt);
            }
        });
        jPanel2.add(Mes_Inicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 260, 27, -1));

        Year_Inicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Year_InicioActionPerformed(evt);
            }
        });
        jPanel2.add(Year_Inicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 260, 27, -1));

        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("DD/MM/YY");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 290, 82, -1));

        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("DD/MM/YY");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 290, 82, -1));

        Responsabilidad.setForeground(new java.awt.Color(0, 0, 0));
        Responsabilidad.setText("Acepto responsabilidades");
        Responsabilidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ResponsabilidadActionPerformed(evt);
            }
        });
        jPanel2.add(Responsabilidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 320, -1, -1));

        Terminos_y_Condiciones.setForeground(new java.awt.Color(0, 0, 0));
        Terminos_y_Condiciones.setText("He leido terminos y condiciones");
        Terminos_y_Condiciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Terminos_y_CondicionesActionPerformed(evt);
            }
        });
        jPanel2.add(Terminos_y_Condiciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 350, 224, -1));

        btn_BuscarLibro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (7) (1).png"))); // NOI18N
        btn_BuscarLibro.setBorder(null);
        btn_BuscarLibro.setBorderPainted(false);
        btn_BuscarLibro.setContentAreaFilled(false);
        btn_BuscarLibro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_BuscarLibroActionPerformed(evt);
            }
        });
        jPanel2.add(btn_BuscarLibro, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 60, 140, -1));

        btn_TerminosCondiciones.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (9) (1).png"))); // NOI18N
        btn_TerminosCondiciones.setBorder(null);
        btn_TerminosCondiciones.setBorderPainted(false);
        btn_TerminosCondiciones.setContentAreaFilled(false);
        btn_TerminosCondiciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_TerminosCondicionesActionPerformed(evt);
            }
        });
        jPanel2.add(btn_TerminosCondiciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 400, -1, -1));

        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("________________________________________________");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 320, 15));

        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("__");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 270, -1, -1));

        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("__");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 270, -1, -1));

        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("__");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 270, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 680, 460));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NombreLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NombreLibroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NombreLibroActionPerformed

    private void btn_VolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_VolverMenuActionPerformed
         new Menu().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_VolverMenuActionPerformed

    private void Dia_InicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Dia_InicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Dia_InicioActionPerformed

    private void Mes_InicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mes_InicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Mes_InicioActionPerformed

    private void Year_InicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Year_InicioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Year_InicioActionPerformed

    private void ResponsabilidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResponsabilidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ResponsabilidadActionPerformed

    private void Terminos_y_CondicionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Terminos_y_CondicionesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Terminos_y_CondicionesActionPerformed

    private void Dia_FinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Dia_FinalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Dia_FinalActionPerformed

    private void Mes_FinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Mes_FinalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Mes_FinalActionPerformed

    private void Year_FinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Year_FinalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Year_FinalActionPerformed

    private void btn_BuscarLibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_BuscarLibroActionPerformed
       buscarLibro();
    }//GEN-LAST:event_btn_BuscarLibroActionPerformed

    private void btn_Realizar_PrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Realizar_PrestamoActionPerformed
 realizarPrestamo();
    }//GEN-LAST:event_btn_Realizar_PrestamoActionPerformed

    private void btn_TerminosCondicionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_TerminosCondicionesActionPerformed
        JOptionPane.showMessageDialog(this, 
        "Términos y condiciones de la biblioteca:\n\n" +
        "- El préstamo máximo es de 30 días.\n" +
        "- No se puede solicitar otro libro si ya tiene un préstamo en curso.\n" +
        "- Debe aceptar la responsabilidad de devolución.", 
        "Términos y Condiciones", JOptionPane.INFORMATION_MESSAGE);
  
    }//GEN-LAST:event_btn_TerminosCondicionesActionPerformed

    private void btn_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btn_SalirActionPerformed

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
            java.util.logging.Logger.getLogger(RealizarPrestamo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RealizarPrestamo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RealizarPrestamo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RealizarPrestamo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
                new RealizarPrestamo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Dia_Final;
    private javax.swing.JTextField Dia_Inicio;
    private javax.swing.JTextField Mes_Final;
    private javax.swing.JTextField Mes_Inicio;
    private javax.swing.JTextField NombreLibro;
    private javax.swing.JCheckBox Responsabilidad;
    private javax.swing.JTable Tabla_Realizacion_de_Prestamo;
    private javax.swing.JCheckBox Terminos_y_Condiciones;
    private javax.swing.JTextField Year_Final;
    private javax.swing.JTextField Year_Inicio;
    private javax.swing.JButton btn_BuscarLibro;
    private javax.swing.JButton btn_Realizar_Prestamo;
    private javax.swing.JButton btn_Salir;
    private javax.swing.JButton btn_TerminosCondiciones;
    private javax.swing.JToggleButton btn_VolverMenu;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
