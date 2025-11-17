import javax.swing.*;
import java.util.List;

public class Interfaz {
    private JLabel lblNumTracking;
    private JLabel lblPeso;
    private JLabel lblCiudadRecepcion;
    private JLabel lblCiudadEntrega;
    private JPanel lblEstado;
    private JLabel lblEstados;
    private JTextField txtTracking;
    private JComboBox boxEntrega;
    private JComboBox boxEstados;
    private JTextField txtPeso;
    private JComboBox boxRecepcion;
    private JButton btnIngresar;
    private JTextArea textArea1;
    private JTextArea textArea2;
    private JButton btnBuscarTracking;
    private JButton btnBuscarCiudadyReceptor;
    private JTextArea textArea3;

    private Lista lista = new Lista();

    public Interfaz() {

        btnIngresar.addActionListener(e -> ingresarPaquete());

        btnBuscarTracking.addActionListener(e -> {
            String opc = JOptionPane.showInputDialog(
                    "Seleccione una opción:\n" +
                            "1. Búsqueda Binaria (Tracking)\n" +
                            "2. Total por Estado\n" +
                            "3. Ordenar por Peso\n" +
                            "4. Cambiar Estado por Tracking"
            );

            if (opc == null) return;

            switch (opc) {
                case "1": buscarTracking(); break;
                case "2": totalEstado(); break;
                case "3": ordenarPeso(); break;
                case "4": actualizarEstadoTracking(); break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        });

        btnBuscarCiudadyReceptor.addActionListener(e -> {
            String opc = JOptionPane.showInputDialog(
                    "Seleccione una opción:\n" +
                            "1. Buscar por Ciudad / Cédula / Ambos\n" +
                            "2. Peso Total Recursivo (Ciudad Entrega)\n" +
                            "3. Buscar por Cédula + Estado"
            );

            if (opc == null) return;

            switch (opc) {
                case "1": buscarCiudadOCedulaOFusion(); break;
                case "2": pesoRecursivo(); break;
                case "3": buscarCedulaEstado(); break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        });
    }

    private void ingresarPaquete() {
        try {
            String t = JOptionPane.showInputDialog("Ingrese el número de tracking:");
            if (t == null || t.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un tracking.");
                return;
            }
            int tracking = Integer.parseInt(t);

            double peso = Double.parseDouble(txtPeso.getText());
            String ciudadR = (String) boxRecepcion.getSelectedItem();
            String ciudadE = (String) boxEntrega.getSelectedItem();
            String estado = (String) boxEstados.getSelectedItem();

            String cedula = JOptionPane.showInputDialog("Ingrese la cédula del receptor:");
            if (cedula == null || cedula.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Debe ingresar la cédula.");
                return;
            }

            lista.adicionarElemento(tracking, peso, ciudadR, ciudadE, cedula, estado);

            textArea1.setText("PAQUETE INGRESADO:\n");
            textArea1.append("Tracking: " + tracking + "\n");
            textArea1.append("Cédula: " + cedula + "\n");
            textArea1.append("Peso: " + peso + " kg\n");
            textArea1.append("Ciudad R: " + ciudadR + "\n");
            textArea1.append("Ciudad E: " + ciudadE + "\n");
            textArea1.append("Estado: " + estado + "\n");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Datos inválidos.");
        }
    }

    private void buscarTracking() {
        try {
            String input = JOptionPane.showInputDialog("Ingrese el número de tracking:");
            if (input == null) return;

            int tracking = Integer.parseInt(input);

            Paquete p = lista.busquedaBinariaTracking(tracking);

            if (p != null) {
                textArea2.setText("RESULTADO:\n\n" + p.toString());
            } else {
                textArea2.setText("NO EXISTE ESE TRACKING.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Tracking inválido.");
        }
    }

    private void buscarCiudadOCedulaOFusion() {

        String ciudad = JOptionPane.showInputDialog("Ingrese la ciudad (o deje vacío):");
        String cedula = JOptionPane.showInputDialog("Ingrese la cédula (o deje vacío):");

        if ((ciudad == null || ciudad.isEmpty()) &&
                (cedula == null || cedula.isEmpty())) {
            JOptionPane.showMessageDialog(null, "Debe ingresar al menos un dato.");
            return;
        }

        textArea3.setText("RESULTADOS:\n\n");

        List<Paquete> paquetes = lista.getListadoPaquete();
        boolean encontrado = false;

        for (Paquete p : paquetes) {

            boolean coincideCiudad = !ciudad.isEmpty() &&
                    p.getCiudadReceptor().equalsIgnoreCase(ciudad);

            boolean coincideCedula = !cedula.isEmpty() &&
                    p.getCedula().equalsIgnoreCase(cedula);

            if (!ciudad.isEmpty() && cedula.isEmpty() && coincideCiudad) {
                textArea3.append(p.toString() + "\n\n");
                encontrado = true;
            }

            else if (ciudad.isEmpty() && !cedula.isEmpty() && coincideCedula) {
                textArea3.append(p.toString() + "\n\n");
                encontrado = true;
            }

            else if (!ciudad.isEmpty() && !cedula.isEmpty() &&
                    coincideCiudad && coincideCedula) {
                textArea3.append(p.toString() + "\n\n");
                encontrado = true;
            }
        }

        if (!encontrado) {
            textArea3.append("No se encontraron paquetes.");
        }
    }

    private void totalEstado() {
        String estado = (String) boxEstados.getSelectedItem();
        int total = lista.totalPorEstado(estado);

        textArea3.setText("TOTAL DE PAQUETES EN ESTADO '" + estado + "': " + total);
    }

    private void pesoRecursivo() {
        String ciudad = (String) boxEntrega.getSelectedItem();
        double peso = lista.pesoTotalCiudad(ciudad);

        textArea3.setText("PESO TOTAL HACIA '" + ciudad + "': " + peso + " kg");
    }

    private void buscarCedulaEstado() {

        String cedula = JOptionPane.showInputDialog("Ingrese la cédula (o deje vacío):");

        String[] estados = {"", "Receptado", "Enviado", "Entregado"};
        String estado = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el estado (o deje vacío):",
                "Buscar por Estado",
                JOptionPane.QUESTION_MESSAGE,
                null,
                estados,
                estados[0]
        );

        if ((cedula == null || cedula.isEmpty()) &&
                (estado == null || estado.isEmpty())) {
            JOptionPane.showMessageDialog(null, "Debe ingresar algún dato.");
            return;
        }

        textArea3.setText("RESULTADOS CÉDULA + ESTADO:\n\n");

        List<Paquete> paquetes = lista.getListadoPaquete();
        boolean encontrado = false;

        for (Paquete p : paquetes) {

            boolean coincideCedula = !cedula.isEmpty() &&
                    p.getCedula().equalsIgnoreCase(cedula);

            boolean coincideEstado = !estado.isEmpty() &&
                    p.getEstado().equalsIgnoreCase(estado);

            if (!cedula.isEmpty() && estado.isEmpty() && coincideCedula) {
                textArea3.append(p.toString() + "\n\n");
                encontrado = true;
            }

            else if (cedula.isEmpty() && !estado.isEmpty() && coincideEstado) {
                textArea3.append(p.toString() + "\n\n");
                encontrado = true;
            }

            else if (!cedula.isEmpty() && !estado.isEmpty() &&
                    coincideCedula && coincideEstado) {
                textArea3.append(p.toString() + "\n\n");
                encontrado = true;
            }
        }

        if (!encontrado) {
            textArea3.append("No se encontraron paquetes.");
        }
    }

    private void actualizarEstadoTracking() {
        try {
            String input = JOptionPane.showInputDialog("Ingrese el tracking a actualizar:");
            if (input == null || input.isEmpty()) return;

            int tracking = Integer.parseInt(input);

            String[] estados = {"Receptado", "Enviado", "Entregado"};
            String nuevoEstado = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione el nuevo estado:",
                    "Cambiar Estado",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    estados,
                    estados[0]
            );

            if (nuevoEstado == null) return;

            boolean ok = lista.actualizarEstado(tracking, nuevoEstado);

            if (ok) {
                textArea3.setText("Estado actualizado exitosamente.\nNuevo estado: " + nuevoEstado);
            } else {
                textArea3.setText("No existe ese tracking.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Tracking inválido.");
        }
    }

    private void ordenarPeso() {
        lista.ordenarPorPeso();

        textArea3.setText("LISTA ORDENADA POR PESO:\n\n");

        for (Paquete p : lista.getListadoPaquete()) {
            textArea3.append(p.toString() + "\n\n");
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sistema de Paquetes");
        frame.setContentPane(new Interfaz().lblEstado);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

