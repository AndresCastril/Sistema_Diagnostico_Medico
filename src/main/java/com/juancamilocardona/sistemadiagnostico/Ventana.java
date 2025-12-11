package com.juancamilocardona.sistemadiagnostico;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Ventana extends JFrame {

    JTextField txtDocumento = new JTextField();
    JTextField txtUsuario = new JTextField();
    JTextField txtEdad = new JTextField();

    private List<JCheckBox> checkboxesSintomas = new ArrayList<>();
    DiagnosticoDAO dao = new DiagnosticoDAO();

    public Ventana() {
        setTitle("Sistema Experto Médico");
        setSize(400, 600);
        setLayout(new GridLayout(0, 2));

        add(new JLabel("Documento:"));
        add(txtDocumento);

        add(new JLabel("Nombre:"));
        add(txtUsuario);

        add(new JLabel("Edad:"));
        add(txtEdad);

        cargarSintomasEnUI();

        JButton btn = new JButton("Diagnosticar");
        JButton ver = new JButton("Ver Historial");
        JButton btnResumen = new JButton("Ver resumen");
        JButton btnExportar = new JButton("Exportar CSV");
        JButton btnAdministrar = new JButton("Administrar Enfermedades");

        add(btn);
        add(ver);
        add(btnResumen);
        add(btnExportar);
        add(btnAdministrar);

        btn.addActionListener(e -> {
            guardarUsuarioSiNoExiste();
            diagnosticar();
        });
        
        
        ver.addActionListener(e -> verHistorial());
        btnResumen.addActionListener(e -> verResumen());
        btnExportar.addActionListener(e -> exportarCSV());
        
       
        btnAdministrar.addActionListener(e -> {
                VentanaAdministracion ventana = new VentanaAdministracion();
                ventana.setVisible(true);});
        
        


        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void cargarSintomasEnUI() {
        try {
            SintomaDAO dao = new SintomaDAO();
            List<Sintoma> lista = dao.obtenerTodos();

            for (Sintoma s : lista) {
                JCheckBox cb = new JCheckBox(s.getDescripcion());
                cb.putClientProperty("codigo", s.getCodigo());
                checkboxesSintomas.add(cb);
                add(cb);
            }
            revalidate();
            repaint();

        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Error cargando síntomas desde la base de datos");
        }
    }

    private void diagnosticar() {
        String sintomasSeleccionados = obtenerSintomasSeleccionados();
        System.out.println("Síntomas enviados a Prolog: " + sintomasSeleccionados);

        String respuesta = PrologQueryExecutor.diagnosticar(sintomasSeleccionados);

        if (respuesta == null) {
            mostrarAlerta("No se encontró diagnóstico.");
        } else {
            String[] partes = respuesta.split("\\|");
            mostrarAlerta("Enfermedad: " + partes[0] + "\nRecomendación: " + partes[1]);
            dao.guardar(txtDocumento.getText(), partes[0], sintomasSeleccionados);
        }
    }

    private String obtenerSintomasSeleccionados() {
        StringBuilder sb = new StringBuilder("[");
        for (JCheckBox cb : checkboxesSintomas) {
            if (cb.isSelected()) {
                String codigo = (String) cb.getClientProperty("codigo");
                sb.append(codigo).append(",");
            }
        }
        if (sb.length() > 1 && sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        sb.append("]");
        return sb.toString();
    }

    // AHORA CONSULTA A PROLOG
    private void verHistorial() {
        String documento = txtDocumento.getText().trim().toUpperCase();
        if (documento.isEmpty()) {
            mostrarAlerta("Ingrese un documento");
            return;
        }

        List<String[]> historial = PrologQueryExecutor.obtenerHistorial(documento);

        if (historial.isEmpty()) {
            mostrarAlerta("No hay historial para este usuario");
            return;
        }

        StringBuilder sb = new StringBuilder("Historial de " + documento + ":\n\n");
        for (String[] registro : historial) {
            sb.append("Enfermedad: ").append(registro[0])
              .append("\nSíntomas: ").append(registro[1])
              .append("\n------------------------\n");
        }
        mostrarAlerta(sb.toString());
    }

    private void verResumen() {
        String documento = txtDocumento.getText().trim().toUpperCase();
        if (documento.isEmpty()) {
            mostrarAlerta("Ingrese un documento");
            return;
        }

        List<String[]> resumen = PrologQueryExecutor.obtenerResumen(documento);

        if (resumen.isEmpty()) {
            mostrarAlerta("No hay diagnósticos para este usuario");
            return;
        }

        StringBuilder sb = new StringBuilder("Resumen de " + documento + ":\n\n");
        for (String[] r : resumen) {
            sb.append("Enfermedad: ").append(r[0]).append("\n")
              .append("Categoría: ").append(r[1]).append("\n")
              .append("Recomendación: ").append(r[2]).append("\n")
              .append("Veces diagnosticada: ").append(r[3]).append("\n")
              .append("---------------------------------\n");
        }
        mostrarAlerta(sb.toString());
    }

    private void exportarCSV() {
        String documento = txtDocumento.getText().trim().toUpperCase();
        if (documento.isEmpty()) {
            mostrarAlerta("Ingrese un documento");
            return;
        }

        String ruta = "historial_" + documento + ".csv";
        dao.exportarHistorialCSV(documento, ruta);
        mostrarAlerta("CSV generado en:\n" + new java.io.File(ruta).getAbsolutePath());
    }

    private void guardarUsuarioSiNoExiste() {
        String documento = txtDocumento.getText().trim();
        String nombre = txtUsuario.getText().trim();
        String edadTexto = txtEdad.getText().trim();

        if (documento.isEmpty()) {
            mostrarAlerta("Por favor ingresa el documento del usuario.");
            return;
        }
        if (nombre.isEmpty()) {
            mostrarAlerta("Por favor ingresa el nombre del usuario.");
            return;
        }

        Integer edad = null;
        if (!edadTexto.isEmpty()) {
            try {
                edad = Integer.parseInt(edadTexto);
            } catch (NumberFormatException e) {
                mostrarAlerta("La edad debe ser un número entero.");
                return;
            }
        }

        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            Usuario existente = usuarioDAO.obtenerPorDocumento(documento);
            if (existente == null) {
                Usuario nuevo = new Usuario(documento, nombre, edad);
                usuarioDAO.insertar(nuevo);
            }
        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta("Error al guardar el usuario: " + e.getMessage());
        }
    }

    private void mostrarAlerta(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}