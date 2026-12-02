import dao.VehiculoDAO;
import dao.VehiculoDAOMemoria;
import modelo.Vehiculo;
import java.util.Scanner;
import java.util.List;
import java.util.InputMismatchException;

void main() {

    VehiculoDAO dao = new VehiculoDAOMemoria();
    Scanner lector = new Scanner(System.in);

    int id;
    String marca;
    int anio;

    int opcion = -1;

    do{
        System.out.println("Bienvenido al gestor de vehiculos.");
        System.out.println("----------------------------------");
        System.out.println("1. Registrar un vehiculo.");
        System.out.println("2. Buscar vehiculo por id.");
        System.out.println("3. Listar todos los vehiculos.");
        System.out.println("4. Actualizar vehiculo.");
        System.out.println("5. Eliminar vehiculo por id..");
        System.out.println("0. Salir.");
        System.out.println("----------------------------------");

        try {
            System.out.println("Ingrese una opcion por favor:");
            opcion = lector.nextInt();
            lector.nextLine();
            System.out.println("");

            switch (opcion) {
                case 1:
                        System.out.println("Ingrese el id del vehiculo:");
                        id = lector.nextInt();
                        lector.nextLine();

                        System.out.println("Ingrese la marca del vehiculo:");
                        marca = lector.nextLine();

                        System.out.println("Ingrese el anio del vehiculo:");
                        anio = lector.nextInt();
                        lector.nextLine();

                        dao.guardar(new Vehiculo(id, marca, anio));

                        break;

                case 2:
                    System.out.println("Ingrese el id del vehiculo que desea buscar:");
                    Vehiculo encontrado = dao.buscarPorId(lector.nextInt());
                    lector.nextLine();
                    System.out.println("");

                    if (encontrado != null) {
                        System.out.println("Vehiculo encontrado!!!");
                        System.out.println(encontrado);
                        System.out.println("");
                    } else {
                        System.out.println("No se encontro ningun vehiculo con ese id...");
                        System.out.println("");
                    }

                    break;

                case 3:
                    List<Vehiculo> lista = dao.listarTodos();

                    if (!lista.isEmpty()) {
                        System.out.println("Esta es la lista actualizada de todos los vehiculos:");
                        for (Vehiculo v : lista) {
                            System.out.println(v);
                        }
                    } else {
                        System.out.println("La lista esta vacia...");
                    }
                    System.out.println("");
                    break;

                case 4:
                    System.out.println("Ingrese la id del vehiculo que desea actualizar:");
                    id = lector.nextInt();
                    lector.nextLine();

                    System.out.println("Ingrese el nombre nuevo de la marca:");
                    marca = lector.nextLine();

                    System.out.println("Ingrese el anio nuevo del vehiculo:");
                    anio = lector.nextInt();
                    lector.nextLine();
                    System.out.println("");

                    dao.actualizar(id, marca, anio);

                    break;

                case 5:
                    System.out.println("Ingrese la id del vehiculo que desea eliminar:");
                    id = lector.nextInt();
                    lector.nextLine();
                    System.out.println("");

                    dao.eliminar(id);

                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("La opcion ingresada no es valida...");
                    System.out.println("");
                    break;

            }


        }

        catch(InputMismatchException e){
            System.out.println("");
            System.out.println("Ingrese un numero porfavor.");
            System.out.println("");
            lector.nextLine();
            opcion = -1;
        }


    }

    while(opcion != 0);

    lector.close();
}