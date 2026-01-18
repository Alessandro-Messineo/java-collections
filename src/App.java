import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
       
        ArrayList<String> nomi = new ArrayList<String>();

        nomi.add("Alessandro");
        nomi.add("Francesco");
        nomi.add("Salvo");
        nomi.add("Alessio");
        nomi.add("Enzo");

        Iterator<String> iter = nomi.iterator();

        System.out.println("PRIMO ESERCIZIO\n");

        System.out.println("lista di nomi completi:");
        while(iter.hasNext()){
            System.out.println(iter.next());
        }

        System.out.println("--------------------");

        System.out.println("solo i nomi che iniziamo con la A:");
        Iterator<String> it = nomi.iterator();
        while (it.hasNext()) {
            String nome = it.next();
            if (nome.startsWith("A")) {
                System.out.println(nome);
            }
        }

        System.out.println("--------------------\n");

        System.out.println("SECONDO ESERCIZIO\n");

        ArrayList<Integer> num = new ArrayList<Integer>();

        num.add(7);
        num.add(17);
        num.add(27);
        num.add(7);
        num.add(27);

        System.out.println("lista di numeri:");
        for (Integer e : num) {
            System.out.println(e);
        }

        System.out.println("--------------------");

        Set<Integer> setNum = new HashSet<>(num);
        
        // Set<Integer> setNum = new HashSet<>();
        // setNum.addAll(num);

        System.out.println("lista di numeri senza duplicati:");
        for (Integer n : setNum) {
            System.out.println(n);
        }

    }
}
