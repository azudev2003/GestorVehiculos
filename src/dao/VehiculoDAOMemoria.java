package dao;

import modelo.Vehiculo;

import java.util.ArrayList;
import java.util.List;

public class VehiculoDAOMemoria implements VehiculoDAO{

    private final List<Vehiculo> listaVehiculos = new ArrayList<>();

    @Override
    public void guardar(Vehiculo vehiculo) {
        if (buscarPorId(vehiculo.getId()) == null){
            listaVehiculos.add(vehiculo);
            System.out.println("Se guardo correctamente el vehiculo " + vehiculo.getMarca() + "!!!");
            System.out.println("");
            return;
        }
        else{
            System.out.println("No se pudo guardar porque ya existia un vehiculo con id " + vehiculo.getId() + "...");
            System.out.println("");
        }

    }

    @Override
    public Vehiculo buscarPorId(int id) {
        for (Vehiculo v : listaVehiculos){
            if(v.getId() == id){
                return v;
            }
        }
        return null;
    }

    @Override
    public List<Vehiculo> listarTodos() {
        return new ArrayList<>(listaVehiculos);
    }

    @Override
    public void actualizar(int id, String marca, int anio) {
        Vehiculo encontradoActualizar = buscarPorId(id);
        if (encontradoActualizar != null){
            encontradoActualizar.setMarca(marca);
            encontradoActualizar.setAnio(anio);
            System.out.println("El vehiculo con id " + id + " ha sido actualizado exitosamente!!!");
            System.out.println("");



        }
        else {
            System.out.println("No se pudo actualizar porque no se encontró un vehiculo con id " + id + "...");
            System.out.println("");
        }
    }

    @Override
    public void eliminar(int id) {
        Vehiculo encotradoEliminar = buscarPorId(id);
        if (encotradoEliminar != null) {
                    listaVehiculos.remove(encotradoEliminar);
                    System.out.println("El vehiculo con id " + id + " ha sido eliminado correctamente!!!");
                    System.out.println("");
                    return;
        }
        System.out.println("No se encontro algun vehiculo con id " + id + " asi que no se pudo eliminar...");
        System.out.println("");

    }
}