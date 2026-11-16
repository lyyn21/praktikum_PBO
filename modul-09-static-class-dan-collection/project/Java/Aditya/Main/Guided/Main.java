import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> Listbuah = new ArrayList<>();

        Listbuah.add("Apel");
        Listbuah.add("mangga");
        Listbuah.add("Jeruk");
        Listbuah.add("Pisang");

        System.out.println("total elemen: " + Listbuah.size());

        System.out.println("apakah ada 'mangga'? " + Listbuah.contains("Mangga"));

        Listbuah.remove("Pisang");

        System.out.println("\n---1. normal for loop (index)---");

        for (int i = 0; i < Listbuah.size(); i++) {
            System.out.println("index" + i + ": " + Listbuah.get(i));
        }

        //for each loop
        System.out.println("\n---2. for each loop---");
        for (String buah : Listbuah) {
            System.out.println(buah);
        }

        //teknik 3: iterator
        System.out.println("\n---3. menggunakan iterator---");
        Iterator<String> itr = Listbuah.iterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        //teknik 4: lambda expression
        System.out.println("\n---4. lambda expression---");
        Listbuah.forEach(System.out::println);

        //teknik 5: method reference
        System.out.println("\n---5. method reference---");
        Listbuah.forEach(System.out::println);
    }
}
