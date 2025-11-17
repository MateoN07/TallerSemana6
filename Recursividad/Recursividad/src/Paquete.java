public class Paquete implements Comparable <Paquete>{

    public static int totalPaquetes;
    private int tracking;
    private double peso;
    private String ciudadReceptor;
    private String ciudadEntrega;
    private String cedula;
    private String estado;


    public Paquete(double peso, String ciudadReceptor, String ciudadEntrega, String cedula, String estado) {
        this.peso = peso;
        this.ciudadReceptor = ciudadReceptor;
        this.ciudadEntrega = ciudadEntrega;
        this.cedula = cedula;
        this.estado = estado;
    }
    public void setTracking(int tracking) {
        this.tracking = tracking;
    }


    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setCiudadReceptor(String ciudadReceptor) {
        this.ciudadReceptor = ciudadReceptor;
    }

    public void setCiudadEntrega(String ciudadEntrega) {
        this.ciudadEntrega = ciudadEntrega;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public static int getTotalPaquetes() {
        return totalPaquetes;
    }

    public int getTracking() {
        return tracking;
    }

    public double getPeso() {
        return peso;
    }

    public String getCiudadReceptor() {
        return ciudadReceptor;
    }

    public String getCiudadEntrega() {
        return ciudadEntrega;
    }

    public String getCedula() {
        return cedula;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "Paquete" +
                "\nTracking=" + tracking +
                "\nPeso=" + peso +
                "\nCiudadReceptor=" + ciudadReceptor+
                "\nCiudadEntrega=" + ciudadEntrega +
                "\nCedula='" + cedula +
                "\nEstado='" + estado;
    }

    @Override
    public int compareTo(Paquete o) {
        return Double.compare(peso, o.peso);
    }

}
