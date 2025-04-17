package diseno;

import logica.LibroLogica;
import modelo.Libro;
import repositorio.LibroRepositorio;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class Consultalibros extends javax.swing.JFrame {
    private LibroLogica libroLogica;

    public Consultalibros() {
        initComponents();
        setLocationRelativeTo(null);
        libroLogica = new LibroLogica();
        inicializarFiltro();
        cargarLibros();
    }

    private void inicializarFiltro() {
        Filtro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[]{
            "Nombre (A-Z)", "Autor (A-Z)", "Género (A-Z)", "Disponibilidad"
        }));
    }

    private void cargarLibros() {
        List<Libro> libros = LibroRepositorio.obtenerLibros(); // Obtener libros desde el archivo
        actualizarTabla(libros);
    }

    private void buscarLibro() {
        String nombre = Nombre_Libro.getText();
        List<Libro> librosFiltrados = libroLogica.buscarPorNombre(nombre);
        actualizarTabla(librosFiltrados);
    }

    private void actualizarTabla(List<Libro> libros) {
        DefaultTableModel modelo = (DefaultTableModel) Tabla_Libros.getModel();
        modelo.setRowCount(0);

        for (Libro libro : libros) {
            modelo.addRow(new Object[]{
                libro.getNombre(),
                libro.getGenero(),
                libro.getEditorial(),
                libro.getAutor(),
                libro.isPrestado() ? "Prestado" : "Disponible"
            });
        }
    }
    
    

   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btn_Salir = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Nombre_Libro = new javax.swing.JTextField();
        Filtro = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla_Libros = new javax.swing.JTable();
        btn_VolverMenu = new javax.swing.JButton();
        btn_Buscar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        jLabel4.setText("jLabel4");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("COSULTA LIBROS");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 30, -1, 50));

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
        jPanel1.add(btn_Salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 10, -1, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/1642522 (1).png"))); // NOI18N
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 20, 80, 70));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 710, 110));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Nombre del libro:");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 138, -1));

        Nombre_Libro.setBackground(new java.awt.Color(255, 255, 255));
        Nombre_Libro.setBorder(null);
        Nombre_Libro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Nombre_LibroActionPerformed(evt);
            }
        });
        jPanel2.add(Nombre_Libro, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 70, 191, 23));

        Filtro.setBackground(new java.awt.Color(255, 255, 255));
        Filtro.setForeground(new java.awt.Color(255, 255, 255));
        Filtro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Filtro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FiltroActionPerformed(evt);
            }
        });
        jPanel2.add(Filtro, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 80, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Filtrar");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 50, 51, -1));

        Tabla_Libros.setBackground(new java.awt.Color(0, 0, 0));
        Tabla_Libros.setForeground(new java.awt.Color(255, 255, 255));
        Tabla_Libros.setModel(new javax.swing.table.DefaultTableModel(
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
        Tabla_Libros.setGridColor(new java.awt.Color(0, 0, 0));
        jScrollPane1.setViewportView(Tabla_Libros);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(146, 146, -1, 168));

        btn_VolverMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (8) (1).png"))); // NOI18N
        btn_VolverMenu.setBorder(null);
        btn_VolverMenu.setBorderPainted(false);
        btn_VolverMenu.setContentAreaFilled(false);
        btn_VolverMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_VolverMenuActionPerformed(evt);
            }
        });
        jPanel2.add(btn_VolverMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 360, -1, -1));

        btn_Buscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/descargar (7) (1).png"))); // NOI18N
        btn_Buscar.setBorder(null);
        btn_Buscar.setBorderPainted(false);
        btn_Buscar.setContentAreaFilled(false);
        btn_Buscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_BuscarActionPerformed(evt);
            }
        });
        jPanel2.add(btn_Buscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 70, -1, -1));

        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("_____________________________");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 90, -1, 15));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 710, 440));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btn_SalirActionPerformed

    private void btn_BuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_BuscarActionPerformed
        buscarLibro();
    }//GEN-LAST:event_btn_BuscarActionPerformed

    private void btn_VolverMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_VolverMenuActionPerformed
        new Menu().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_VolverMenuActionPerformed

    private void FiltroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FiltroActionPerformed
        String opcion = (String) Filtro.getSelectedItem();
        List<Libro> librosFiltrados;

        switch (opcion) {
            case "Nombre (A-Z)":
            librosFiltrados = libroLogica.ordenarPorNombre();
            break;
            case "Autor (A-Z)":
            librosFiltrados = libroLogica.ordenarPorAutor();
            break;
            case "Género (A-Z)":
            librosFiltrados = libroLogica.ordenarPorGenero();
            break;
            case "Disponibilidad":
            librosFiltrados = libroLogica.filtrarPorDisponibilidad();
            break;
            default:
            return;
        }

        actualizarTabla(librosFiltrados);
    }//GEN-LAST:event_FiltroActionPerformed

    private void Nombre_LibroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Nombre_LibroActionPerformed
        buscarLibro();
    }//GEN-LAST:event_Nombre_LibroActionPerformed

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
            java.util.logging.Logger.getLogger(Consultalibros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Consultalibros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Consultalibros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Consultalibros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Consultalibros().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> Filtro;
    private javax.swing.JTextField Nombre_Libro;
    private javax.swing.JTable Tabla_Libros;
    private javax.swing.JButton btn_Buscar;
    private javax.swing.JButton btn_Salir;
    private javax.swing.JButton btn_VolverMenu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
