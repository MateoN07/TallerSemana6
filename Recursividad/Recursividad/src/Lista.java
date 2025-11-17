import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Lista {

    private List<Paquete> listadoPaquete;

    public Lista() {
        listadoPaquete = new ArrayList<>();
    }

    public void adicionarElemento(int tracking, double peso, String ciudadReceptor,
                                  String ciudadEntrega, String cedula, String estado) {

        Paquete p = new Paquete(peso, ciudadReceptor, ciudadEntrega, cedula, estado);
        p.setTracking(tracking);
        listadoPaquete.add(p);
    }

    public Paquete busquedaBinariaTracking(int tracking) {

        Collections.sort(listadoPaquete,
                (a, b) -> Integer.compare(a.getTracking(), b.getTracking()));

        int inicio = 0;
        int fin = listadoPaquete.size() - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            Paquete p = listadoPaquete.get(medio);

            if (p.getTracking() == tracking) return p;
            else if (p.getTracking() < tracking) inicio = medio + 1;
            else fin = medio - 1;
        }

        return null;
    }

    public List<Paquete> busquedaSecuencial(String ciudad, String cedula) {
        List<Paquete> resultado = new ArrayList<>();

        for (Paquete p : listadoPaquete) {
            if (p.getCiudadReceptor().equalsIgnoreCase(ciudad) &&
                    p.getCedula().equalsIgnoreCase(cedula)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public int totalPorEstado(String estado) {
        int cont = 0;

        for (Paquete p : listadoPaquete) {
            if (p.getEstado().equalsIgnoreCase(estado)) {
                cont++;
            }
        }

        return cont;
    }

    public double pesoTotalCiudad(String ciudad) {
        return pesoRecursivo(ciudad, 0);
    }

    private double pesoRecursivo(String ciudad, int index) {
        if (index == listadoPaquete.size()) {
            return 0;
        }

        Paquete p = listadoPaquete.get(index);

        double suma = p.getCiudadEntrega().equalsIgnoreCase(ciudad)
                ? p.getPeso()
                : 0;

        return suma + pesoRecursivo(ciudad, index + 1);
    }

    public List<Paquete> buscarCedulaEstado(String cedula, String estado) {

        List<Paquete> listaRes = new ArrayList<>();

        for (Paquete p : listadoPaquete) {
            if (p.getCedula().equalsIgnoreCase(cedula) &&
                    p.getEstado().equalsIgnoreCase(estado)) {

                listaRes.add(p);
            }
        }

        return listaRes;
    }

    public boolean actualizarEstado(int tracking, String nuevoEstado) {

        Paquete p = busquedaBinariaTracking(tracking);

        if (p != null) {
            p.setEstado(nuevoEstado);
            return true;
        }

        return false;
    }

    public void ordenarPorPeso() {
        Collections.sort(listadoPaquete);
    }

    public List<Paquete> getListadoPaquete() {
        return listadoPaquete;
    }
}



