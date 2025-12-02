// src/main/java/vallegrade/edu/pe/view/TaskView.java
package vallegrade.edu.pe.view;

import vallegrade.edu.pe.controller.UsuarioController;
import vallegrade.edu.pe.model.Usuario;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class TaskView extends JFrame {
    private UsuarioController ctrl = new UsuarioController();
    private JTextField txtNombre, txtEmail, txtTelefono;
    private JCheckBox chkActivo;
    private JTable tabla;
    private DefaultTableModel modelo;
    private int id = -1;

    public TaskView() {
        setTitle("CRUD");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel();
        p.add(new JLabel("Nombre:")); txtNombre = new JTextField(15); p.add(txtNombre);
        p.add(new JLabel("Email:")); txtEmail = new JTextField(15); p.add(txtEmail);
        p.add(new JLabel("Tel:")); txtTelefono = new JTextField(15); p.add(txtTelefono);
        chkActivo = new JCheckBox("Activo", true); p.add(chkActivo);

        JButton b1 = new JButton("Insertar"); b1.addActionListener(e -> insertar()); p.add(b1);
        JButton b2 = new JButton("Modificar"); b2.addActionListener(e -> modificar()); p.add(b2);
        JButton b3 = new JButton("Desactivar"); b3.addActionListener(e -> desactivar()); p.add(b3);
        JButton b4 = new JButton("Eliminar"); b4.addActionListener(e -> eliminar()); p.add(b4);
        JButton b5 = new JButton("Limpiar"); b5.addActionListener(e -> limpiar()); p.add(b5);

        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Email", "Tel", "Estado"}, 0);
        tabla = new JTable(modelo);
        tabla.getSelectionModel().addListSelectionListener(e -> seleccionar());
        p.add(new JScrollPane(tabla));

        add(p);
        setVisible(true);
        cargar();
    }

    private void insertar() {
        if (txtNombre.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Llena los campos"); return; }
        if (ctrl.crear(txtNombre.getText(), txtEmail.getText(), txtTelefono.getText(), chkActivo.isSelected())) {
            JOptionPane.showMessageDialog(this, "OK");
            limpiar(); cargar();
        }
    }

    private void modificar() {
        if (id == -1) { JOptionPane.showMessageDialog(this, "Selecciona"); return; }
        if (ctrl.editar(id, txtNombre.getText(), txtEmail.getText(), txtTelefono.getText(), chkActivo.isSelected())) {
            JOptionPane.showMessageDialog(this, "OK");
            limpiar(); cargar();
        }
    }

    private void desactivar() {
        if (id == -1) { JOptionPane.showMessageDialog(this, "Selecciona"); return; }
        if (ctrl.borrarLogico(id)) { JOptionPane.showMessageDialog(this, "OK"); limpiar(); cargar(); }
    }

    private void eliminar() {
        if (id == -1) { JOptionPane.showMessageDialog(this, "Selecciona"); return; }
        if (JOptionPane.showConfirmDialog(this, "Seguro?") == 0) {
            if (ctrl.borrarFisico(id)) { JOptionPane.showMessageDialog(this, "OK"); limpiar(); cargar(); }
        }
    }

    private void cargar() {
        modelo.setRowCount(0);
        for (Usuario u : ctrl.obtener()) {
            modelo.addRow(new Object[]{u.id, u.nombre, u.email, u.telefono, u.activo ? "S" : "N"});
        }
    }

    private void seleccionar() {
        int fila = tabla.getSelectedRow();
        if (fila != -1) {
            id = (int) modelo.getValueAt(fila, 0);
            txtNombre.setText((String) modelo.getValueAt(fila, 1));
            txtEmail.setText((String) modelo.getValueAt(fila, 2));
            txtTelefono.setText((String) modelo.getValueAt(fila, 3));
            chkActivo.setSelected(((String) modelo.getValueAt(fila, 4)).equals("S"));
        }
    }

    private void limpiar() {
        txtNombre.setText(""); txtEmail.setText(""); txtTelefono.setText("");
        chkActivo.setSelected(true); id = -1; tabla.clearSelection();
    }
}