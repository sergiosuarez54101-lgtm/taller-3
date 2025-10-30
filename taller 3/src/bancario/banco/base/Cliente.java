package bancario.banco.base;

public class Cliente {
    private String cédula;
    private String nombre;

    public Cliente(String cédula, String nombre) {
        this.cédula = cédula;
        this.nombre = nombre;
    }

    public String getCédula() {
        return cédula;
    }

    public String getNombre() {
        return nombre;
    }
}

