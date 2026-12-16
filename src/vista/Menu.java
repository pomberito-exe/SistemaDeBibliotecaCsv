package vista;

import excepciones.ElementoNoEncontradoException;
import excepciones.PrestamoInvalidoException;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Usuario;
import servicio.Biblioteca;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Menu {

    private static Biblioteca biblioteca = new Biblioteca();

    private static Scanner sc = new Scanner(System.in);
    private static final int CANT_MENU_1 = 3;
    private static final int CANT_MENU_LIBROS = 3;
    private static final int CANT_MENU_USUARIOS = 2;
    private static final int CANT_MENU_PRESTAMOS = 5;
    private static final String DIVISOR = "-";
    private static final int REPETICIONES = 50;

    public static void mostrarMenu(){
        System.out.println("MENU");
        System.out.println("1. Menu libros");
        System.out.println("2. Menu usuarios");
        System.out.println("3. Menu préstamos");


        int cantidadOpcionMenu2 = 0;
        String menu2Elegido = "";

        switch(solicitarInt(1, CANT_MENU_1)){

            case 1:
                System.out.println("MENU LIBROS");
                System.out.println("1. Cargar libro");
                System.out.println("2. Listar libros");
                System.out.println("3. Listar libros disponibles");
                cantidadOpcionMenu2 = CANT_MENU_LIBROS;
                menu2Elegido = "LIBROS";
                break;

            case 2:
                System.out.println("MENU USUARIOS");
                System.out.println("1. Registrar usuarios");
                System.out.println("2. Listar usuarios");
                cantidadOpcionMenu2 = CANT_MENU_USUARIOS;
                menu2Elegido = "USUARIOS";
                break;

            case 3:
                System.out.println("MENU PRESTAMOS");
                System.out.println("1. Solicitar prestamo");
                System.out.println("2. Devolver prestamos");
                System.out.println("3. Listar libros prestados a usuarios");
                System.out.println("4. Listar prestamos vencidos");
                System.out.println("5. Listar prestamos");
                cantidadOpcionMenu2 = CANT_MENU_PRESTAMOS;
                menu2Elegido = "PRESTAMOS";
                break;
        }

        int opcionMenu2 =  solicitarInt(1, cantidadOpcionMenu2);
        limpiarPantalla();

        switch (menu2Elegido){
            case "LIBROS":
                switch (opcionMenu2){
                    case 1:
                        System.out.println("Creando libro...");
                        biblioteca.guardarElemento(solicitarLibro());
                        break;
                    case 2:
                        System.out.println("Listando libros...");
                        biblioteca.mostrarListado(menu2Elegido);
                        break;
                    case 3:
                        System.out.println("Listando libros disponibles...");
                        biblioteca.mostrarLibrosDisponibles();
                        break;
                }
                break;
            case "USUARIOS":
                switch (opcionMenu2) {
                    case 1:
                        System.out.println("Registrando usuario...");
                        biblioteca.guardarElemento(solicitarUsuario());
                        break;

                    case 2:
                        System.out.println("Listando usuarios...");
                        biblioteca.mostrarListado(menu2Elegido);
                        break;
                }
                break;
            case "PRESTAMOS":
                switch (opcionMenu2) {

                    case 1:
                        System.out.println("REGISTRAR PRESTAMO");
                        imprimirLineaDivisoria(DIVISOR, REPETICIONES);
                        try {
                            Object elemento = biblioteca.guardarElemento(solcitarPrestamo());
                            imprimirLineaDivisoria(DIVISOR, REPETICIONES);
                            System.out.println("PRESTAMO REALIZADO CON EXITO");
                            System.out.println(elemento);
                            imprimirLineaDivisoria(DIVISOR, REPETICIONES);
                        }catch(PrestamoInvalidoException | ElementoNoEncontradoException e){
                            imprimirLineaDivisoria(DIVISOR, REPETICIONES);
                            System.out.println("No se pudo registrar el prestamo: " + e.getMessage());
                            imprimirLineaDivisoria(DIVISOR, REPETICIONES);
                        }
                        break;
                    case 2:
                        System.out.println("Listando prestamos...");
                        biblioteca.mostrarListado(menu2Elegido);
                        break;
                    case 3:
                        System.out.println("Listando prestamos...");
                        biblioteca.mostrarListado(menu2Elegido);
                        break;
                    case 4:
                        System.out.println("Listando prestamos...");
                        biblioteca.mostrarListado(menu2Elegido);
                        break;
                    case 5:
                        System.out.println("Listando prestamos...");
                        biblioteca.mostrarListado(menu2Elegido);
                        break;
                }
                break;
            default:
                throw new IllegalArgumentException("Error General del Menu");

        }

    }

    private static Prestamo solcitarPrestamo() {
        System.out.println("Libros disponibles: ");
        imprimirLineaDivisoria(DIVISOR, REPETICIONES);
        biblioteca.mostrarLibrosDisponibles();
        imprimirLineaDivisoria(DIVISOR, REPETICIONES);
        int libroId = solicitarInt(1, Biblioteca.getCapacidadMaximaLibros(), "Ingrese el id del libro a prestar: ");
        imprimirLineaDivisoria(DIVISOR, REPETICIONES);
        System.out.println("Usuarios disponibles: ");
        imprimirLineaDivisoria(DIVISOR, REPETICIONES);
        biblioteca.mostrarListado("USUARIOS");
        imprimirLineaDivisoria(DIVISOR, REPETICIONES);
        int usuarioId = solicitarInt(1, Biblioteca.getCapacidadMaximaUsuarios(), "Ingrese el id del usuario: ");
        imprimirLineaDivisoria(DIVISOR, REPETICIONES);
        LocalDate fechaPrestamo = solicitarFecha(LocalDate.of(2000, 1, 1), LocalDate.of(2030, 1, 1));
        return new Prestamo(String.valueOf(libroId), String.valueOf(usuarioId), fechaPrestamo);
    }

    private static void imprimirLineaDivisoria(String divisor, int repeticiones) {
        System.out.println(divisor.repeat(repeticiones));
    }

    private static LocalDate solicitarFecha(LocalDate fechaMinima, LocalDate fechaMaxima){
        while (true) {
            int dia = solicitarInt(1, 31, "Ingrese el día: ");
            int mes = solicitarInt(1, 12, "Ingrese el mes: ");
            int anio = solicitarInt(2000, 3000, "Ingrese el año: ");

            try {
                LocalDate fecha = LocalDate.of(anio, mes, dia);
                if ((fecha.isAfter(fechaMinima) || fecha.equals(fechaMinima)) && (fecha.isBefore(fechaMaxima) || fecha.equals(fechaMaxima))) {
                    return fecha;
                }
                System.out.println("La fecha debe estar entre " + fechaMinima + " y " + fechaMaxima);
            } catch (java.time.DateTimeException e) {
                System.out.println("La fecha ingresada no existe en el calendario. Intente de nuevo.");
            }
        }

    }

    private static Libro solicitarLibro() {
        String titulo = inputTexto("Titulo: ");
        String autor = inputTexto("Autor: ");
        int anio = solicitarInt(1000, LocalDateTime.now().getYear(), "Anio: ");
        return new Libro(titulo, autor, anio);
    }

    private static Usuario solicitarUsuario() {
        String nombreCompleto = inputTexto("Nombre: ");
        String email = inputTexto("Email: ");
        int tipoUsuario = solicitarInt(1, 2, "Ingresar tipo de usuario (Docente = 1. | Estudiante = 2: ");
        String opcionUsuario = tipoUsuario == 1 ? "DOCENTE" : "ESTUDIANTE";
        return Usuario.crear(opcionUsuario, nombreCompleto, email);
        }

    private static String inputTexto(String s) {

        String input;

        boolean respuestaCorrecta = true;

        do {

            if(respuestaCorrecta == false){
                System.out.println("Datos de texto no pueden ser menores a 2 ni estar en blanco");
            }

            System.out.println(s);
            input = sc.nextLine();

            respuestaCorrecta = !(input.isBlank()) || !(input.length() < 2);


        } while(!respuestaCorrecta);

        return input;

    }


    public static int solicitarInt(int inicio, int fin){
        while(!sc.hasNextInt()){
            sc.next();
            System.out.println("Solo se admiten numeros entre " + inicio + " y " + fin);
        }
        int opcion = sc.nextInt();
        while(opcion < inicio || opcion > fin){
            System.out.println("Opcion fuera de rango. Solo se admiten numeros entre " + inicio + " y " + fin);
            opcion = sc.nextInt();
        }
        sc.nextLine();
        return opcion;
    }


    public static int solicitarInt(int inicio, int fin, String mensaje){

        System.out.println(mensaje);

        while(!sc.hasNextInt()){
            sc.next();
            System.out.println("Solo se admiten numeros");
        }
        int opcion = sc.nextInt();
        while(opcion < inicio || opcion > fin){
            System.out.println("Opcion fuera de rango");
            opcion = sc.nextInt();
        }
        sc.nextLine();
        return opcion;
    }

    private static void limpiarPantalla(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

}
