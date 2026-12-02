package modelo;

public class Vehiculo {
    private int id;
    private String marca;
    private int anio;

    public Vehiculo(int id, String marca, int anio) {
        this.id = id;
        this.marca = marca;
        this.anio = anio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", anio=" + anio +
                '}';
    }
}