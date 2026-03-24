package Examen;

import java.util.*;

public class Estadistica implements Informes {

    static private HashMap<String,Integer> estadisticas;
    static HashSet<Famoso> listaEpstein ;

    public Estadistica(Collection<Famoso> famosos) {
        estadisticas = new HashMap<>();

        listaEpstein = new HashSet<>(famosos);

        int contador = 1;

        for (Famoso famoso : famosos){

            if (estadisticas.containsKey(famoso.getNombre())){

                contador++;

            }

            estadisticas.put(famoso.getNombre(),contador);


            contador = 1;

        }


    }

    public HashMap<String, Integer> getEstadisticas() {
        return estadisticas;
    }

    public void setEstadisticas(HashMap<String, Integer> estadisticas) {
        this.estadisticas = estadisticas;
    }

    public static HashSet<Famoso> getListaEpstein() {
        return listaEpstein;
    }

    public static void setListaEpstein(HashSet<Famoso> listaEpstein) {
        Estadistica.listaEpstein = listaEpstein;
    }

    public static void verPoliticos(){

        System.out.println("Identificando a la clase política...");

        for (Famoso famoso : listaEpstein ){

            if (famoso.getProfesion().equals("Político")){

                System.out.println("--" + famoso.getNombre() + " represntando a " + famoso.getPais());

            }

        }

    }

    public static void informeJuzgado(){



    }

    static void verRanking(){

        System.out.println("Ranking famosos con mas de una visita");

        for (Map.Entry<String,Integer>  famoso: estadisticas.entrySet()){



        }

    }

    @Override
    public String toString() {
        return "Estadistica{" +
                "estadisticas=" + estadisticas +
                '}';
    }
}
