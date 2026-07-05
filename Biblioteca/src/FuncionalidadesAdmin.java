import java.util.Scanner;

public class FuncionalidadesAdmin {

    // GESTION DE LIBRO
    public static void gestionLibro(){
        do {
            Scanner leer = new Scanner(System.in);
            System.out.println("Gestión de libros");
            System.out.println("1. Agregar libro");
            System.out.println("2. Ver libros");
            System.out.println("3. Eliminar libro");
            System.out.println("4. Salir");
            System.out.print("> ");

            if (leer.hasNextInt()){
                int opc = leer.nextInt();
                leer.nextLine();
                switch (opc){
                    case 1 -> {
                        System.out.println("Agregar libro");
                        System.out.print("Nombre del libro: ");
                        String nuevoNombre = leer.nextLine();
                        System.out.print("Autor del libro: ");
                        String nuevoAutor = leer.nextLine();
                        System.out.print("Cantidad de libros: ");
                        int cant = leer.nextInt();
                        System.out.print("Ingrese precio: ");
                        double precio = leer.nextDouble();
                        Main.libros.add(new Libro(nuevoNombre, nuevoAutor, "Disponible", cant, precio));
                        System.out.println("Libro agregado");
                        double c = precio * cant;
                        System.out.println("Se ha invertido "+c+"$");
                    }
                    case 2 -> verLibro();
                    case 3 -> eliminarLibro();
                    case 4 -> {
                        System.out.println("Saliendo de gestión de libros");
                        return;
                    }
                    default -> System.out.println("Opción inválida");
                }
            } else {
                System.out.println("Debe ingresar un número.");
                leer.nextLine();
            }
        } while (true);
    }

    // LISTA DE LIBROS
    public static void verLibro(){
        if (Main.libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        System.out.println("-- Lista de libros --");
        for (int i = 0; i < Main.libros.size(); i++) {
            Libro l = Main.libros.get(i);
            System.out.println(i + ". " + l.getNombre());
            System.out.println("Autor: " + l.getAutor());
            System.out.println("Estado: " + l.getEstado());
            if (!l.getComentario().isEmpty()) {
                System.out.println("Comentario: " + l.getComentario());
            }
            System.out.println("--------------------");
        }
    }

    // ELIMINAR LIBROS
    public static void eliminarLibro(){
        Scanner leer = new Scanner(System.in);
        if (Main.libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        for (int i = 0; i < Main.libros.size(); i++) {
            Libro l = Main.libros.get(i);
            System.out.println(i + ". " + l.getNombre() + " - Autor: " + l.getAutor()
                    + " - Estado: " + l.getEstado());
        }

        System.out.print("Seleccione el número del libro a eliminar: ");
        if (leer.hasNextInt()) {
            int opc = leer.nextInt();
            leer.nextLine();

            if (opc >= 0 && opc < Main.libros.size()) {
                Libro l = Main.libros.get(opc);

                if (l.getEstado().equals("Prestado")) {
                    System.out.println("No se puede eliminar un libro prestado.");
                    return;
                }

                System.out.print("¿Está seguro? (si/no): ");
                String confirmar = leer.nextLine();

                if (confirmar.equalsIgnoreCase("si")) {
                    Main.libros.remove(opc);
                    System.out.println("Libro eliminado correctamente.");
                } else {
                    System.out.println("Operación cancelada.");
                }
            } else {
                System.out.println("Libro inexistente.");
            }
        } else {
            System.out.println("Debe ingresar un número.");
            leer.nextLine();
        }
    }

    // Agregar metodo de editar libro? GESTION DE LIBRO

}