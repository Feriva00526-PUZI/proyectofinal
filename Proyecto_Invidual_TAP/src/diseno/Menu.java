package diseno;

import javax.swing.JOptionPane;
import modelo.Alumno;
import repositorio.DatosRepositorio;
import repositorio.PrestamoRepositorio;

public class Menu extends javax.swing.JFrame {

    public Menu() {
        initComponents();
        Alumno usuarioActual = Alumno.obtenerUsuarioEnSesion();
        if (usuarioActual != null) {
            Nombre_Alumno.setText(usuarioActual.getNombre());
        }
        cargarDatos();
        setLocationRelativeTo(null);
    }

    private void cargarDatos() {
        PrestamoRepositorio.obtenerPrestamos(); // Asegura que los datos estén cargados
    }
    @SuppressWarnings("unchecked")

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btn_Salir = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btn_ConsultaDeLibros = new javax.swing.JToggleButton();
        btn_RealizarPrestamo = new javax.swing.JToggleButton();
        btn_ConsultarMisPrestamos = new javax.swing.JToggleButton();
        Nombre_Alumno = new javax.swing.JLabel();
        btn_CerrarSesion = new javax.swing.JButton();
        btn_Ayuda = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        jLabel4.setText("jLabel4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(640, 570));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("MENU");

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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(336, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(240, 240, 240)
                .addComponent(btn_Salir)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btn_Salir))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 670, 90));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("BIENVENIDO ");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("¿QUE DESEAS HACER HOY?");

        btn_ConsultaDeLibros.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (1) (1).png"))); // NOI18N
        btn_ConsultaDeLibros.setBorder(null);
        btn_ConsultaDeLibros.setBorderPainted(false);
        btn_ConsultaDeLibros.setContentAreaFilled(false);
        btn_ConsultaDeLibros.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ConsultaDeLibrosActionPerformed(evt);
            }
        });

        btn_RealizarPrestamo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (2) (1).png"))); // NOI18N
        btn_RealizarPrestamo.setBorder(null);
        btn_RealizarPrestamo.setBorderPainted(false);
        btn_RealizarPrestamo.setContentAreaFilled(false);
        btn_RealizarPrestamo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_RealizarPrestamoActionPerformed(evt);
            }
        });

        btn_ConsultarMisPrestamos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (3) (1).png"))); // NOI18N
        btn_ConsultarMisPrestamos.setBorder(null);
        btn_ConsultarMisPrestamos.setBorderPainted(false);
        btn_ConsultarMisPrestamos.setContentAreaFilled(false);
        btn_ConsultarMisPrestamos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ConsultarMisPrestamosActionPerformed(evt);
            }
        });

        Nombre_Alumno.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Nombre_Alumno.setForeground(new java.awt.Color(0, 0, 0));
        Nombre_Alumno.setText("(Nombre del Alumno)");

        btn_CerrarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (5) (1).png"))); // NOI18N
        btn_CerrarSesion.setBorder(null);
        btn_CerrarSesion.setBorderPainted(false);
        btn_CerrarSesion.setContentAreaFilled(false);
        btn_CerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_CerrarSesionActionPerformed(evt);
            }
        });

        btn_Ayuda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (6) (1).png"))); // NOI18N
        btn_Ayuda.setBorder(null);
        btn_Ayuda.setBorderPainted(false);
        btn_Ayuda.setContentAreaFilled(false);
        btn_Ayuda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_AyudaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(btn_ConsultaDeLibros, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(btn_RealizarPrestamo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_ConsultarMisPrestamos)
                .addGap(55, 55, 55))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(232, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Nombre_Alumno, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(115, 115, 115))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(231, 231, 231))))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(159, 159, 159)
                .addComponent(btn_CerrarSesion)
                .addGap(91, 91, 91)
                .addComponent(btn_Ayuda)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(Nombre_Alumno))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_ConsultarMisPrestamos)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btn_ConsultaDeLibros)
                        .addComponent(btn_RealizarPrestamo)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn_Ayuda))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(btn_CerrarSesion)))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 670, 410));

        jPanel3.setBackground(new java.awt.Color(0, 0, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/tecnm (2) (1)_1.png"))); // NOI18N
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 10, -1, 73));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/LOGO-TEC-2-circulo (1).png"))); // NOI18N
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 10, -1, -1));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 500, 670, 100));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_RealizarPrestamoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_RealizarPrestamoActionPerformed
     RealizarPrestamo realizarPrestamo = new RealizarPrestamo();
        realizarPrestamo.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_RealizarPrestamoActionPerformed

    private void btn_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalirActionPerformed
       System.exit(0);
    }//GEN-LAST:event_btn_SalirActionPerformed

    private void btn_ConsultaDeLibrosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ConsultaDeLibrosActionPerformed
     Consultalibros consultaLibros = new Consultalibros();
        consultaLibros.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_ConsultaDeLibrosActionPerformed

    private void btn_ConsultarMisPrestamosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ConsultarMisPrestamosActionPerformed
      ConsultaPrestamo consultaPrestamo = new ConsultaPrestamo();
        consultaPrestamo.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_ConsultarMisPrestamosActionPerformed

    private void btn_CerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CerrarSesionActionPerformed
       new ingreso().setVisible(true); // Abrir la ventana de ingreso
    this.dispose(); // Cerrar la ventana actual (Menu)
    }//GEN-LAST:event_btn_CerrarSesionActionPerformed

    private void btn_AyudaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_AyudaActionPerformed
      String mensaje = "📚 Bienvenido al Sistema de Gestión de Biblioteca 📚\n\n" +
                     "🔹 **Consultar Libros**: Puedes ver todos los libros disponibles en la biblioteca, filtrarlos por nombre, género, autor o disponibilidad.\n\n" +
                     "📖 **Realizar Préstamo**: Selecciona un libro disponible y realiza el préstamo si cumples con los requisitos.\n\n" +
                     "📑 **Consultar Préstamos**: Revisa los libros que has tomado prestados, la fecha de devolución y si es necesario, reporta un problema con el préstamo.\n\n" +
                     "Si necesitas más ayuda, contacta al personal administrativo del TEC.";
    
    JOptionPane.showMessageDialog(this, mensaje, "Ayuda del Sistema", JOptionPane.INFORMATION_MESSAGE);

    }//GEN-LAST:event_btn_AyudaActionPerformed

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
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Nombre_Alumno;
    private javax.swing.JButton btn_Ayuda;
    private javax.swing.JButton btn_CerrarSesion;
    private javax.swing.JToggleButton btn_ConsultaDeLibros;
    private javax.swing.JToggleButton btn_ConsultarMisPrestamos;
    private javax.swing.JToggleButton btn_RealizarPrestamo;
    private javax.swing.JButton btn_Salir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
