package main;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class EmpleadoDAO {

    // INSERTAR
    public void insertarEmpleado(Empleado emp) {

        Conexion objetoConexion = new Conexion();

        String consulta = "INSERT INTO empleados (Nombre, Correo) VALUES (?, ?)";

        try {

            PreparedStatement ps = objetoConexion.establecerConexion().prepareStatement(consulta);

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getCorreo());

            ps.execute();

            JOptionPane.showMessageDialog(null, "Se guardó correctamente");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error: " + e.toString());
        }
    }

    // MOSTRAR
    public void mostrarEmpleados(JTable tabla) {

        Conexion objetoConexion = new Conexion();

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Correo");

        tabla.setModel(modelo);

        String sql = "SELECT * FROM empleados";

        String[] datos = new String[3];

        try {

            Statement st = objetoConexion.establecerConexion().createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);
                datos[2] = rs.getString(3);

                modelo.addRow(datos);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error: " + e.toString());
        }
    }

    // ACTUALIZAR
    public void actualizarEmpleado(Empleado emp) {

        Conexion objetoConexion = new Conexion();

        String consulta = "UPDATE empleados SET Nombre=?, Correo=? WHERE ID=?";

        try {

            PreparedStatement ps = objetoConexion.establecerConexion().prepareStatement(consulta);

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getCorreo());
            ps.setInt(3, emp.getId());

            ps.execute();

            JOptionPane.showMessageDialog(null, "Actualizado correctamente");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error: " + e.toString());
        }
    }

    // ELIMINAR
    public void eliminarEmpleado(int id) {

        Conexion objetoConexion = new Conexion();

        String consulta = "DELETE FROM empleados WHERE ID=?";

        try {

            PreparedStatement ps = objetoConexion.establecerConexion().prepareStatement(consulta);

            ps.setInt(1, id);

            ps.execute();

            JOptionPane.showMessageDialog(null, "Eliminado correctamente");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null, "Error: " + e.toString());
        }
        
       
    }
}