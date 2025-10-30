import java.util.List;

import javax.swing.JOptionPane;
import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {
    public static void main(String[] args) {

        BicicletaRepository bicicletaRepository = new BicicletaRepository(); 
        int opcion = 0; 

        
        while (opcion != 6) {

            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                "Selecciona una opción del inventario:\n" +
                "1. Añadir Bicicleta.\n" +
                "2. Listar Inventario.\n" +
                "3. Actualizar Bicicleta.\n" +
                "4. Eliminar Bicicleta.\n" +
                "5. Comprar Bicicleta.\n" +
                "6. Salir."
            ));

            switch (opcion) {
                case 1:
                    JOptionPane.showMessageDialog(null, "Bienvenido al apartado de añadir bicicleta");

                    String name = JOptionPane.showInputDialog("Ingrese el nombre de la bicicleta");
                    String type = JOptionPane.showInputDialog("Tipo:");
                    String brand = JOptionPane.showInputDialog("Marca:");
                    String color = JOptionPane.showInputDialog("Color:");
                    String model = JOptionPane.showInputDialog("Modelo:");
                    long price = Long.parseLong(JOptionPane.showInputDialog("Precio:"));
                    long stock = Long.parseLong(JOptionPane.showInputDialog("Stock:"));

                    Bicicleta bicicleta = new Bicicleta(name, type, brand, color, model, price, stock);
                    bicicletaRepository.insertBicicleta(bicicleta);
                    break;

                case 2:
                       List<Bicicleta> bicicletas = bicicletaRepository.mostrarBicicletas();

                   if (bicicletas.isEmpty()) {
                   JOptionPane.showMessageDialog(null, "No hay bicicletas registradas en el inventario.");
                  break;
    }
                    StringBuilder lista = new StringBuilder("Lista de bicicletas:\n\n");
                    for (Bicicleta b : bicicletas) {
                        lista.append("ID: ").append(b.getId_bicicleta())
                             .append(" | Nombre: ").append(b.getName())
                             .append(" | Tipo: ").append(b.getType())
                             .append(" | Marca: ").append(b.getBrand())
                             .append(" | Color: ").append(b.getColor())
                             .append(" | Modelo: ").append(b.getModel())
                             .append(" | Precio: ").append(b.getPrice())
                             .append(" | Stock: ").append(b.getStock())
                             .append("\n");
                    }
                    JOptionPane.showMessageDialog(null, lista.toString());
                    break;

                case 3:
                    List<Bicicleta> bicicletasActualizar = bicicletaRepository.mostrarBicicletas();
                    if (bicicletasActualizar.isEmpty()) {   
                        JOptionPane.showMessageDialog(null, "No hay bicicletas disponibes");
                        break;
                    }

            
                    StringBuilder listaActualizar = new StringBuilder("Lista de bicicletas:\n\n");
                    for (Bicicleta b : bicicletaRepository.mostrarBicicletas()) {
                        listaActualizar.append("ID: ").append(b.getId_bicicleta())
                             .append(" | Nombre: ").append(b.getName())
                             .append(" | Tipo: ").append(b.getType())
                             .append(" | Marca: ").append(b.getBrand())
                             .append(" | Color: ").append(b.getColor())
                             .append(" | Modelo: ").append(b.getModel())
                             .append(" | Precio: ").append(b.getPrice())
                             .append(" | Stock: ").append(b.getStock())
                             .append("\n");
                    }
                    JOptionPane.showMessageDialog(null, listaActualizar.toString());

                    long idNew = Long.parseLong(JOptionPane.showInputDialog("Ingrese el ID de la bicicleta que desea actualizar"));
                    String nameNew = JOptionPane.showInputDialog("Ingrese el nuevo nombre");
                    String typeNew = JOptionPane.showInputDialog("Ingrese el nuevo tipo de bicicleta");
                    String brandNew = JOptionPane.showInputDialog("Ingrese la nueva marca");
                    String colorNew = JOptionPane.showInputDialog("Ingrese el nuevo color");
                    String modelNew = JOptionPane.showInputDialog("Ingrese el nuevo modelo de la bicicleta");
                    long priceNew = Long.parseLong(JOptionPane.showInputDialog("Ingrese el nuevo precio"));
                    long stockNew = Long.parseLong(JOptionPane.showInputDialog("Ingrese el nuevo stock"));

                    Bicicleta newBicicleta = new Bicicleta(idNew, nameNew, typeNew, brandNew, colorNew, modelNew, priceNew, stockNew);
                    bicicletaRepository.actualizarBicicleta(newBicicleta);
                    break;

                case 4:
                    List<Bicicleta> bicicletasEliminar= bicicletaRepository.mostrarBicicletas();
                    if (bicicletasEliminar.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay bicicletas disponibes");
                        break;
                    }
                    StringBuilder listaEliminar = new StringBuilder("Lista de bicicletas:\n\n");
                    for (Bicicleta b : bicicletasEliminar) {
                        listaEliminar.append("ID: ").append(b.getId_bicicleta())
                             .append(" | Nombre: ").append(b.getName())
                             .append(" | Tipo: ").append(b.getType())
                             .append(" | Marca: ").append(b.getBrand())
                             .append(" | Color: ").append(b.getColor())
                             .append(" | Modelo: ").append(b.getModel())
                             .append(" | Precio: ").append(b.getPrice())
                             .append(" | Stock: ").append(b.getStock())
                             .append("\n");
                    }
                    JOptionPane.showMessageDialog(null, listaEliminar.toString());

                    long idDelete = Long.parseLong(JOptionPane.showInputDialog("Ingresa el id de la bicicleta que deseas eliminar"));
                    bicicletaRepository.eliminarBicicleta(idDelete);
                    break;

                case 5:
                    List<Bicicleta> bicicletasDisponibles= bicicletaRepository.mostrarBicicletas();
                    if (bicicletasDisponibles.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay bicicletas disponibles");
                        break;
                    }
                    StringBuilder listaComprar = new StringBuilder("Bienvenido!!\nEstas son las bicicletas disponibles:\n");
                    for (Bicicleta b : bicicletasDisponibles) {
                        listaComprar.append("ID: ").append(b.getId_bicicleta())
                             .append(" | Nombre: ").append(b.getName())
                             .append(" | Tipo: ").append(b.getType())
                             .append(" | Marca: ").append(b.getBrand())
                             .append(" | Color: ").append(b.getColor())
                             .append(" | Modelo: ").append(b.getModel())
                             .append(" | Precio: ").append(b.getPrice())
                             .append(" | Stock: ").append(b.getStock())
                             .append("\n");
                    }
                    JOptionPane.showMessageDialog(null, listaComprar.toString());
 
                    Long idComprar = Long.parseLong(JOptionPane.showInputDialog("Ingresa el id de la bicicleta que deseas comprar"));
                    Long cantidad = Long.parseLong(JOptionPane.showInputDialog("Ingresa la cantidad"));
                    BicicletaRepository bicicletaRepositoryComprar = new BicicletaRepository();
                    bicicletaRepositoryComprar.comprarBicicleta(idComprar, cantidad);
                    break;

                case 6:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida");
                    break;
            }
        }
    }
}
