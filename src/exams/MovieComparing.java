package exams;
//Doplnte atributy pro Film
//
//Jsou jimi:
//Název filmu,
//Rok vydani,
//rating (4.5, 7.8... vyssi = lepsi)
//doba trvani ve vterinach
//
//Vypis do konzole:
//Vypsano serazene dle data vydani od nejstarsich
//Vypsano serazeno dle jmena
//TOP 10 filmu dle ratingu

import fileworks.DataImport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

//Link na odevzdani GIST:
//https://forms.cloud.microsoft/Pages/ResponsePage.aspx?id=f_BDFfkwekCetYp67EGP_1pSNPXTVBFPg7PGychWGEdUM040WFhKVFpJQ1RBUVZYVUU2MUYxS0hETCQlQCNjPTEu
public class MovieComparing {

    static ArrayList<Movies> loadData(String path) {
        ArrayList<Movies> movies = new ArrayList<>();
        DataImport di = new DataImport(path);
        String line;
        String[] tokens;

        while (di.hasNext()) {
            line = di.readLine();
            tokens = line.split(";");

            movies.add(new Movies(
                    tokens[0],
                    Integer.parseInt(tokens[1]),
                    Double.parseDouble(tokens[2]),
                    Integer.parseInt(tokens[3])
            ));
        }
        di.finishImport();

        return movies;


    }

    static void printList(ArrayList<Movies> movies) {
        System.out.println("Movies:");
        for (Movies m : movies) {
            System.out.println(m);
        }
        System.out.println();
        System.out.println("------");
        System.out.println();
    }
    static void nejlepeHodnocene(ArrayList<Movies> movies) {
        System.out.println("Movies:");
        Movies highestRating = movies.get(0);
        for (Movies m : movies) {
            if (m.rating > highestRating.rating) {
                System.out.println(m);
            }
        }
        System.out.println();
        System.out.println("------");
        System.out.println();
    }
    public static void main(String[] args) {
        ArrayList<Movies> movies = loadData("data/movies.txt");

        Collections.shuffle(movies);
        printList(movies);

        movies.sort(Movies.BY_YEAR);
        printList(movies);

        Collections.sort(movies);
        printList(movies);

        nejlepeHodnocene(movies);





    }

    static class Movies implements Comparable<Movies> {
        String name;
        Integer year;
        Double rating;
        Integer duration;

        public Movies(String name, Integer year, Double rating, Integer duration) {
            this.name = name;
            this.year = year;
            this.rating = rating;
            this.duration = duration;
        }

        public static final Comparator<Movies> BY_YEAR = new Comparator<Movies>() {
            @Override
            public int compare(Movies o1, Movies o2) {
                return Integer.compare(o1.year, o2.year);
            }
        };

        @Override
        public String toString() {
            return "Movies{" +
                    "name='" + name + '\'' +
                    ", year=" + year +
                    ", rating=" + rating +
                    ", duration=" + duration +
                    '}';
        }

        @Override
        public int compareTo(Movies o) {
            return this.name.toLowerCase().compareTo(o.name.toLowerCase());
        }
    }

}