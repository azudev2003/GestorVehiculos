package dao;

import modelo.Vehiculo;

import java.util.List;

public interface VehiculoDAO {
    void guardar(Vehiculo vehiculo);
    Vehiculo buscarPorId(int id);
    List<Vehiculo> listarTodos();
    void actualizar(int id, String marca, int anio);
    void eliminar(int id);
}