package generator;

import java.util.Random;
import priorQueueZaznam.PriorQueueZaznam;
import priorQueueZaznam.Zaznam;

public class Generator {

    private final Random rnd = new Random();
    private int id_zaznam;

    public Zaznam generateZaznam() {
        id_zaznam = rnd.nextInt(99) + 2;
        Zaznam zaznam = new Zaznam(id_zaznam, "Zaznam" + id_zaznam);
        int priorita = rnd.nextInt(110) + 2;
        zaznam.setPriority(priorita);
        return zaznam;
    }

    public PriorQueueZaznam generateZaznamy(PriorQueueZaznam prior, int sortedKapacita) {
        int kapacita = sortedKapacita + 5;
        prior = new PriorQueueZaznam(sortedKapacita);
        for (int i = 0; i < kapacita; i++) {
            prior.vloz(generateZaznam());
        }
        return prior;
    }

    public void generateZaznamyDoExistujici(PriorQueueZaznam pq, int n) {
        pq.zrus();
        n = n + 5;
        for (int i = 0; i < n; i++) {
            Zaznam z = generateZaznam();
            pq.vloz(z);
        }
    }
}
