package com.juancamilocardona.sistemadiagnostico;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class VentanaAdministracion extends JFrame {
    
    private JTextField txtNombre;
    private JTextArea txtSintomas;
    private JTextArea txtRecomendacion;
    private JTextField txtCategoria;
    private JButton btnAgregar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    
    public VentanaAdministracion() {
        setTitle("Administración de Enfermedades");
        setSize(500, 400);
        setLayout(new BorderLayout());
        
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 10, 10));
        
        panelForm.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);
        
        panelForm.add(new JLabel("Síntomas (separados por coma):"));
        txtSintomas = new JTextArea(3, 20);
        panelForm.add(new JScrollPane(txtSintomas));
        
        panelForm.add(new JLabel("Recomendación:"));
        txtRecomendacion = new JTextArea(3, 20);
        panelForm.add(new JScrollPane(txtRecomendacion));
        
        panelForm.add(new JLabel("Categoría:"));
        txtCategoria = new JTextField();
        panelForm.add(txtCategoria);
        
        add(panelForm, BorderLayout.CENTER);
        
        JPanel panelBotones = new JPanel();
        
        btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarEnfermedad());
        panelBotones.add(btnAgregar);
        
        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> actualizarEnfermedad());
        panelBotones.add(btnActualizar);
        
        btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarEnfermedad());
        panelBotones.add(btnEliminar);
        
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    private void agregarEnfermedad() {
        try {
            Enfermedad e = new Enfermedad(
                txtNombre.getText().trim(),
                txtSintomas.getText().trim(),
                txtRecomendacion.getText().trim(),
                txtCategoria.getText().trim()
            );
            
            EnfermedadDAO dao = new EnfermedadDAO();
            
            if (dao.insertar(e)) {
                JOptionPane.showMessageDialog(this, "Enfermedad agregada exitosamente");
                FactsBuilder.recargarTodo();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar enfermedad");
            }
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void actualizarEnfermedad() {
        try {
            Enfermedad e = new Enfermedad(
                txtNombre.getText().trim(),
                txtSintomas.getText().trim(),
                txtRecomendacion.getText().trim(),
                txtCategoria.getText().trim()
            );
            
            EnfermedadDAO dao = new EnfermedadDAO();
            
            if (dao.actualizar(e)) {
                JOptionPane.showMessageDialog(this, "Enfermedad actualizada exitosamente");
                FactsBuilder.recargarTodo();
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar enfermedad");
            }
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void eliminarEnfermedad() {
        String nombre = txtNombre.getText().trim();
        
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre de la enfermedad a eliminar");
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(
            this, 
            "¿Está seguro de eliminar la enfermedad '" + nombre + "'?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        );
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                EnfermedadDAO dao = new EnfermedadDAO();
                
                if (dao.eliminar(nombre)) {
                    JOptionPane.showMessageDialog(this, "Enfermedad eliminada exitosamente");
                    FactsBuilder.recargarTodo();
                    limpiarFormulario();
                } else {
                    JOptionPane.showMessageDialog(this, "Enfermedad no encontrada");
                }
                
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }
    
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtSintomas.setText("");
        txtRecomendacion.setText("");
        txtCategoria.setText("");
    }
}
