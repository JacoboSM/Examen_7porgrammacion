package Examen;

import java.util.*;

public class EpsteinApp {

    static Scanner read = new Scanner(System.in);

    private static Collection<Famoso> listaEpstein = new ArrayList<>();

    static void main(String[] args) {

        procesarDatos();
        nuevoFamoso();
        System.out.println(listaEpstein);
        buscarFamoso();
        eliminarMenores();
        generarEstadisitcas();
        Estadistica.verPoliticos();

    }

    public static void procesarDatos(){

        EntradaDatos.generarDatos();
        Queue<Famoso> listaPrevia = EntradaDatos.getDatosActuales();

        System.out.println("Porcesando datos desde EntradaDatos...");

        while (!listaPrevia.isEmpty()){

            Famoso meter = listaPrevia.poll();

            listaEpstein.add(meter);

            System.out.println("--Grabando Famoso " + meter);


        }

        System.out.println("Procesado de datos finalizado");

    }

    public static void nuevoFamoso(){

        System.out.println("Insertando famoso....");

        listaEpstein.add(new Famoso(pedirNombre(),pedirPais(),pedirProfesion(),pedirEdad()));

        System.out.println("Famoso insertado.");

    }

    public static void buscarFamoso(){

        read.nextLine();

        System.out.println("Buscando famoso...");

        Famoso buscar = new Famoso(pedirNombre(),pedirPais(),pedirProfesion(),pedirEdad());

        for (Famoso famoso : listaEpstein){

            if (famoso.getNombre().equals(buscar.getNombre()) && famoso.getPais().equals(buscar.getPais())
                && famoso.getProfesion().equals(buscar.getProfesion()) && famoso.getEdad() == buscar.getEdad()){

                System.out.println("El famoso ha acudido a la isla");
                return;

            }

        }

        System.out.println("El famoso no esta en la lista Epstein. No ha acudido a la isla...");

    }

    public static void eliminarMenores (){

        Iterator<Famoso> it = listaEpstein.iterator();

        System.out.println("Eliminando menores de edad...");

        while (it.hasNext()){

            Famoso famoso = it.next();

            if (famoso.getEdad() < 18){

                System.out.println("-- " + famoso.getNombre() + " fulminado");

            }

        }

    }

    public static void generarEstadisitcas(){

        Estadistica hola = new Estadistica(listaEpstein);

        System.out.println(hola);

    }

    public static String pedirNombre (){


        System.out.println("Nombre:");
        return read.nextLine();

    }

    public static String pedirPais (){

        System.out.println("Pais:");

        return read.nextLine();

    }

    public static String pedirProfesion (){

        System.out.println("Profesión");
        return read.nextLine();

    }

    public static int pedirEdad (){

        System.out.println("Edad");
        return read.nextInt();

    }


}
