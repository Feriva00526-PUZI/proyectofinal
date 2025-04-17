/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package diseno;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import logica.PrestamoLogica;
import modelo.Alumno;
import modelo.Prestamo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ConsultaPrestamo extends javax.swing.JFrame {
    private PrestamoLogica prestamoLogica;

    public ConsultaPrestamo() {
        initComponents();
        setLocationRelativeTo(null);
        prestamoLogica = new PrestamoLogica();
        cargarPrestamos();
    }

    private void cargarPrestamos() {
        Alumno usuarioActual = Alumno.obtenerUsuarioEnSesion();
        if (usuarioActual == null) {
            JOptionPane.showMessageDialog(this, "Error: No hay usuario en sesión.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Prestamo> prestamos = prestamoLogica.obtenerPrestamosPorAlumno(usuarioActual.getNombre());
        DefaultTableModel modelo = (DefaultTableModel) Tabla_Prestamos.getModel();
        modelo.setRowCount(0);

        for (Prestamo prestamo : prestamos) {
            modelo.addRow(new Object[]{
                prestamo.getLibro().getNombre(),
                prestamo.getLibro().getGenero(),
                prestamo.getLibro().getEditorial(),
                prestamo.getLibro().getAutor(),
                prestamo.getFechaFin().toString()
            });
        }
    }

    private void realizarDevolucion() {
        int filaSeleccionada = Tabla_Prestamos.getSelectedRow();
        if (filaSeleccionada != -1) {
            String nombreLibro = (String) Tabla_Prestamos.getValueAt(filaSeleccionada, 0);

            if (prestamoLogica.devolverLibro(nombreLibro)) {
                JOptionPane.showMessageDialog(this, "Libro devuelto con éxito. Ahora puedes solicitar otro préstamo.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarPrestamos(); // Recargar la tabla
            } else {
                JOptionPane.showMessageDialog(this, "Error al devolver el libro.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un préstamo de la tabla.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void presentarProblema() {
    Alumno usuarioActual = Alumno.obtenerUsuarioEnSesion();
    if (usuarioActual == null) {
        JOptionPane.showMessageDialog(this, "Error: No hay usuario en sesión.", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    int filaSeleccionada = Tabla_Prestamos.getSelectedRow();
    if (filaSeleccionada != -1) {
        String problema = JOptionPane.showInputDialog("Describe el problema con el préstamo:");
        if (problema != null && !problema.trim().isEmpty()) {
            // Guardar problema en el archivo
            guardarProblema(usuarioActual, problema);

            String mensaje = "Tu problema ha sido reportado.\n" +
                             "El personal administrativo del TEC se pondrá en contacto contigo.\n\n" +
                             "📞 Teléfono: " + usuarioActual.getTelefono() + "\n" +
                             "📧 Correo: " + usuarioActual.getCorreo();
            JOptionPane.showMessageDialog(this, mensaje, "Reporte de Problema", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Debe ingresar una descripción válida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    } else {
        JOptionPane.showMessageDialog(this, "Debe seleccionar un préstamo para reportar un problema.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private void guardarProblema(Alumno alumno, String problema) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("problemas.txt", true))) {
        writer.write("Alumno: " + alumno.getNombre() + " (" + alumno.getNumeroControl() + ")\n");
        writer.write("Carrera: " + alumno.getCarrera() + " | Semestre: " + alumno.getSemestre() + "\n");
        writer.write("Correo: " + alumno.getCorreo() + " | Teléfono: " + alumno.getTelefono() + "\n");
        writer.write("Problema: " + problema + "\n");
        writer.write("--------------------------------------\n");
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error al guardar el problema en el archivo.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        btn_Salir = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btn_Salir1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_Prestamos = new javax.swing.JTable();
        btn_VolverMenu = new javax.swing.JButton();
        btn_Devolucion = new javax.swing.JButton();
        btn_PresentarProblema = new javax.swing.JButton();

        jLabel4.setText("jLabel4");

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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("COSULTA PRESTAMO");

        btn_Salir1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        btn_Salir1.setForeground(new java.awt.Color(255, 255, 255));
        btn_Salir1.setText("X");
        btn_Salir1.setBorder(null);
        btn_Salir1.setContentAreaFilled(false);
        btn_Salir1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Salir1ActionPerformed(evt);
            }
        });

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/pngtree-question-mark-icon-human-head-vector-png-image_10354471 (1).png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(224, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(344, 344, 344)
                        .addComponent(btn_Salir1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1)))
                .addGap(14, 14, 14))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btn_Salir1)
                        .addGap(1, 1, 1)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 670, 110));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        Tabla_Prestamos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "NOMBRE", "GENERO", "Editorial", "AUTOR", "STATUS"
            }
        ));
        jScrollPane1.setViewportView(Tabla_Prestamos);

        btn_VolverMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (8) (1).png"))); // NOI18N
        btn_VolverMenu.setBorder(null);
        btn_VolverMenu.setBorderPainted(false);
        btn_VolverMenu.setContentAreaFilled(false);
        btn_VolverMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_VolverMenuActionPerformed(evt);
            }
        });

        btn_Devolucion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (12) (2).png"))); // NOI18N
        btn_Devolucion.setBorder(null);
        btn_Devolucion.setBorderPainted(false);
        btn_Devolucion.setContentAreaFilled(false);
        btn_Devolucion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_DevolucionActionPerformed(evt);
            }
        });

        btn_PresentarProblema.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (13) (1).png"))); // NOI18N
        btn_PresentarProblema.setBorder(null);
        btn_PresentarProblema.setBorderPainted(false);
        btn_PresentarProblema.setContentAreaFilled(false);
        btn_PresentarProblema.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_PresentarProblemaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btn_VolverMenu)
                        .addGap(54, 54, 54)
                        .addComponent(btn_PresentarProblema)
                        .addGap(42, 42, 42)
                        .addComponent(btn_Devolucion))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(112, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(btn_VolverMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(btn_Devolucion))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_PresentarProblema)))
                .addContainerGap(182, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 670, 440));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_VolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_VolverMenuActionPerformed
      new Menu().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_VolverMenuActionPerformed

    private void btn_DevolucionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_DevolucionActionPerformed
      realizarDevolucion();
    }//GEN-LAST:event_btn_DevolucionActionPerformed

    private void btn_PresentarProblemaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_PresentarProblemaActionPerformed
       presentarProblema();
    }//GEN-LAST:event_btn_PresentarProblemaActionPerformed

    private void btn_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btn_SalirActionPerformed

    private void btn_Salir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Salir1ActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btn_Salir1ActionPerformed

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
            java.util.logging.Logger.getLogger(ConsultaPrestamo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ConsultaPrestamo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ConsultaPrestamo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ConsultaPrestamo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
                new ConsultaPrestamo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Tabla_Prestamos;
    private javax.swing.JButton btn_Devolucion;
    private javax.swing.JButton btn_PresentarProblema;
    private javax.swing.JButton btn_Salir;
    private javax.swing.JButton btn_Salir1;
    private javax.swing.JButton btn_VolverMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
