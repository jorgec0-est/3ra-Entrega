    import java.util.ArrayList;
    import java.util.Scanner;
    
    public class FuncionalidadesAdmin {
    
        // GESTION DE LIBRO
        public static void gestionLibro(Scanner leer, ArrayList<Libro> libros){
            do {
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
                            int cant = 0;
                            if (leer.hasNextInt()) {
                                cant = leer.nextInt();
                            } else {
                                System.out.println("Cantidad inválida, se usará 0.");
                                leer.nextLine();
                            }
                            System.out.print("Ingrese precio: ");
                            double precio = 0;
                            if (leer.hasNextDouble()) {
                                precio = leer.nextDouble();
                            } else {
                                System.out.println("Precio inválido, se usará 0.");
                                leer.nextLine();
                            }
                            leer.nextLine();
                            libros.add(new Libro(nuevoNombre, nuevoAutor, "Disponible", cant, precio));
                            System.out.println("Libro agregado");
                            double c = precio * cant;
                            System.out.println("Se ha invertido "+c+"$");
                        }
                        case 2 -> verLibro(libros);
                        case 3 -> eliminarLibro(leer, libros);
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
        public static void verLibro(ArrayList<Libro> libros){
            if (libros.isEmpty()) {
                System.out.println("No hay libros registrados.");
                return;
            }
    
            System.out.println("-- Lista de libros --");
            for (int i = 0; i < libros.size(); i++) {
                Libro l = libros.get(i);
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
        public static void eliminarLibro(Scanner leer, ArrayList<Libro> libros){
            if (libros.isEmpty()) {
                System.out.println("No hay libros registrados.");
                return;
            }
    
            for (int i = 0; i < libros.size(); i++) {
                Libro l = libros.get(i);
                System.out.println(i + ". " + l.getNombre() + " - Autor: " + l.getAutor()
                        + " - Estado: " + l.getEstado());
            }
    
            System.out.print("Seleccione el número del libro a eliminar: ");
            if (leer.hasNextInt()) {
                int opc = leer.nextInt();
                leer.nextLine();
    
                if (opc >= 0 && opc < libros.size()) {
                    Libro l = libros.get(opc);
    
                    if (l.getEstado().equals("Prestado")) {
                        System.out.println("No se puede eliminar un libro prestado.");
                        return;
                    }
    
                    System.out.print("¿Está seguro? (si/no): ");
                    String confirmar = leer.nextLine();
    
                    if (confirmar.equalsIgnoreCase("si")) {
                        libros.remove(opc);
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
    
        // GESTION DE USUARIO
        public static void gestionUsuario(Scanner leer, ArrayList<Usuario> user){
            do {
                System.out.println("-- Gestión de usuarios --");
                System.out.println("1. Agregar usuario");
                System.out.println("2. Sancionar usuario y comentarios");
                System.out.println("3. Eliminar usuario");
                System.out.println("4. Ver usuario");
                System.out.println("5. Salir");
                System.out.print("> ");
    
                if (leer.hasNextInt()){
                    int opc = leer.nextInt();
                    leer.nextLine();
                    switch (opc){
                        case 1 -> registrarAlumno(leer, user);
    
                        // SANCIONES Y COMENTARIOS
                        case 2 -> {
                            System.out.println("-- Sancionar usuario y comentarios --");
    
                            if (user.isEmpty()) {
                                System.out.println("No hay usuarios registrados.");
                                return;
                            }
    
                            for (int i = 0; i < user.size(); i++) {
                                System.out.println(i + ".- " + user.get(i).getNombre());
                            }
                            System.out.println("-- Seleccione usuario --");
    
                            if (leer.hasNextInt()) {
                                int sel = leer.nextInt();
                                leer.nextLine();
    
                                if (sel >= 0 && sel < user.size()) {
                                    Usuario u = user.get(sel);
    
                                    System.out.println("Sancion actual: " + u.getSancion());
                                    System.out.print("Ingrese cantidad de sancion a agregar: ");
    
                                    if (leer.hasNextInt()) {
                                        int nuevaSancion = leer.nextInt();
                                        leer.nextLine();
    
                                        System.out.print("Agrega comentario: ");
                                        String c = leer.nextLine();
    
                                        System.out.println("¿Está seguro de que desea aplicar esta sancion y comentario?");
                                        System.out.println("s/n");
                                        String decidir = leer.nextLine();
    
                                        if (decidir.equalsIgnoreCase("s")) {
                                            int total = u.getSancion() + nuevaSancion;
                                            u.setSancion(total);
                                            u.setComentarioUser(c);
                                            System.out.println("Sancion y comentario agregados");
                                        } else if (decidir.equalsIgnoreCase("n")) {
                                            System.out.println("Operación cancelada.");
                                        } else {
                                            System.out.println("Dato inválido.");
                                        }
                                    } else {
                                        System.out.println("Debe ingresar un número.");
                                        leer.nextLine();
                                    }
                                } else {
                                    System.out.println("Usuario inexistente.");
                                }
                            } else {
                                System.out.println("Debe ingresar un número.");
                                leer.nextLine();
                            }
                        }
                        // Eliminación de usuario
                        case 3 -> {
                            System.out.println("-- Eliminar usuario --");
    
                            if (user.isEmpty()) {
                                System.out.println("No hay usuarios registrados.");
                                return;
                            }
    
                            for (int i = 0; i < user.size(); i++) {
                                System.out.println(i + ".- " + user.get(i).getNombre());
                            }
                            System.out.println("-- Seleccione usuario --");
                            if (leer.hasNextInt()) {
                                int sel = leer.nextInt();
                                leer.nextLine();
                                // Verificar
                                if (sel >= 0 && sel < user.size()) {
                                    System.out.println("Se eliminará este usuario de manera permanente, ¿está seguro?");
                                    System.out.println("s/n");
                                    String decidir = leer.nextLine();
    
                                    // Ignore case es para que permita poner S o s (mayuscula o miniscula)
                                    if (decidir.equalsIgnoreCase("s")) {
    
                                        user.remove(sel);
    
                                        System.out.println("Usuario eliminado correctamente.");
                                    } else if (decidir.equalsIgnoreCase("n")) {
                                        System.out.println("Operación cancelada.");
    
                                    } else {
                                        System.out.println("Dato inválido.");
                                    }
                                } else {
                                    System.out.println("Usuario inexistente.");
                                }
                            } else {
                                System.out.println("Debe ingresar un número.");
                                leer.nextLine();
    
                            }
                        }
    // Ver usuario
                        case 4 -> {
                            System.out.println("-----------------------------------------");
                            System.out.println("Cantidad de alumnos: " + user.size());
                            System.out.println("Lista de usuarios:");
                            // for normal
                            for (int i = 0; i < user.size(); i++) {
                                System.out.println(i + ".- " + user.get(i).getNombre());
                            }
                            System.out.println("1. seleccionar usuario");
                            System.out.println("2. salir");
                            if (leer.hasNextInt()) {
                                int opc2 = leer.nextInt();
                                leer.nextLine();
                                switch (opc2) {
                                    case 1 -> {
                                        System.out.print("seleccione: ");
                                        if (leer.hasNextInt()) {
                                            int sel = leer.nextInt();
                                            leer.nextLine();
                                            if (sel >= 0 && sel < user.size()) {
                                                Usuario u = user.get(sel);
                                                System.out.println("-- Datos generales --");
                                                System.out.println("Nombre: " + u.getNombre());
                                                System.out.println("Comentarios: " + u.getComentarioUser());
                                                System.out.println("Sancion: " + u.getSancion());
                                                System.out.println("Libro prestado: " + u.getLibroPrestado());
                                                System.out.println("- - - - - - - - - - -");
                                            } else {
                                                System.out.println("usuario no existente");
                                            }
                                        } else {
                                            System.out.println("Dato invalido");
                                            leer.nextLine();
                                        }
    
                                    }
                                    case 2 -> System.out.println("Volviendo...");
                                    default -> System.out.println("Opción inválida");
                                }
                            } else {
                                System.out.println("Debe ingresar un numero");
                                leer.nextLine();
                            }
    
                        }
    
                        // SALIR
                        case 5 -> {
                            System.out.println("Saliendo de gestión de usuarios...");
                            return;
                        }
                        default -> System.out.println("Opción inválida");
                    }
                } else {
                    System.out.println("Ingrese un número válido");
                    leer.nextLine();
                }
            } while (true);
        }
    
        public static void registrarAlumno(Scanner leer, ArrayList<Usuario> user) {
            System.out.println("Registro nuevo alumno");
            System.out.println("ingrese el nombre de usuario del alumno");
            String nuevoUser = leer.nextLine();
    
            System.out.println("asigne una contraseña para el alumno");
            String nuevaPass = leer.nextLine();
    
            user.add(new Usuario(nuevoUser, nuevaPass, " ", 0, "Ninguno"));
    
            System.out.println("la cuenta ha sido creada con existo");
        }
    
        // GESTION DE PRESTAMOS Y DEVOLUCIONES
        public static void gestionarPrestYDev(Scanner leer, ArrayList<Libro> libros, ArrayList<Usuario> user) {
            do {
                System.out.println("-- Préstamos y devoluciones --");
                System.out.println("1. Registrar préstamo");
                System.out.println("2. Registrar devolución");
                System.out.println("3. Salir");
                System.out.print("> ");
    
                if (leer.hasNextInt()) {
                    int opc = leer.nextInt();
                    leer.nextLine();
                    switch (opc) {
                        case 1 -> {
                            System.out.println("-- Registrando préstamo --");
                            // Hay libros?
                            if (libros.isEmpty()) {
                                System.out.println("No hay libros para prestar.");
                                return;
                            }
                            // Mostrar libros
                            for (int i = 0; i < libros.size(); i++) {
                                System.out.println(i + ".- " + libros.get(i).getNombre());
                            }
    
                            System.out.println("Ingrese el libro que desea prestar");
                            System.out.print("> ");
                            if (leer.hasNextInt()) {
                                int opcLibro = leer.nextInt();
                                leer.nextLine();
                                // Validar libro
                                if (opcLibro >= 0 && opcLibro < libros.size()) {
                                    Libro l = libros.get(opcLibro);
                                    // verifica si el libro ya esta prestado
                                    if (l.getEstado().equals("Prestado")) {
                                        System.out.println("Este libro no esta disponible por el momento");
                                        return;
                                    }
                                    // Mostrar usuarios
                                    for (int i = 0; i < user.size(); i++) {
                                        System.out.println(i + ".- " + user.get(i).getNombre());
                                    }
                                    System.out.println("Ingrese el usuario que recibirá el libro");
                                    System.out.print("> ");
                                    if (leer.hasNextInt()) {
                                        int m = leer.nextInt();
                                        leer.nextLine();
                                        // Validar usuario
                                        if (m >= 0 && m < user.size()) {
                                            Usuario u = user.get(m);
                                            if (!u.getLibroPrestado().equals("Ninguno")) {
                                                System.out.println("Este usuario ya tiene un libro prestado.");
                                            } else {
                                                u.setLibroPrestado(l.getNombre());
                                                l.setEstado("Prestado");
                                                l.incrementarVecesPrestado();
                                                System.out.println("Préstamo registrado correctamente.");
                                            }
                                        } else {
                                            System.out.println("Usuario inexistente.");
                                        }
                                    } else {
                                        System.out.println("Debe ingresar un número.");
                                        leer.nextLine();
                                    }
                                } else {
                                    System.out.println("Libro inexistente.");
                                }
                            } else {
                                System.out.println("Debe ingresar un número.");
                                leer.nextLine();
                            }
                        }
                        case 2 -> {
                            System.out.println("-- Registrando devolución --");
                            for (int i = 0; i < user.size(); i++) {
                                System.out.println(i + ".- " + user.get(i).getNombre());
                            }
                            System.out.println("Ingrese el usuario que devuelve el libro");
                            System.out.print("> ");
                            if (leer.hasNextInt()) {
                                int m = leer.nextInt();
                                leer.nextLine();
                                if (m >= 0 && m < user.size()) {
                                    Usuario u = user.get(m);
                                    if (u.getLibroPrestado().equals("Ninguno")) {
                                        System.out.println("Este usuario no tiene libros prestados.");
                                    } else {
                                        String nombreLibro = u.getLibroPrestado();
                                        for (int i = 0; i < libros.size(); i++) {
                                            if (libros.get(i).getNombre().equals(nombreLibro)) {
                                                libros.get(i).setEstado("Disponible");
                                                break;
                                            }
                                        }
                                        u.setLibroPrestado("Ninguno");
                                        System.out.println("Devolución registrada correctamente.");
                                    }
                                } else {
                                    System.out.println("Usuario inexistente.");
                                }
                            } else {
                                System.out.println("Debe ingresar un número.");
                                leer.nextLine();
                            }
                        }
                        case 3 -> {
                            System.out.println("Saliendo . . .");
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
    
        // Agregar metodo de editar libro? GESTION DE LIBRO
    
    }