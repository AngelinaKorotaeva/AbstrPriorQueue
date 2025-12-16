package priorQueueZaznam;

import abstrPriorQueue.AbstrPriorQueue;
import abstrPriorQueue.IAbstrPriorQueue;
import java.util.Comparator;
import java.util.Iterator;

public class PriorQueueZaznam implements IPriorQueueZaznam<Zaznam> {

    IAbstrPriorQueue<Zaznam> abstrPriorQueue;
    private int pocetZaznamu;

    public PriorQueueZaznam() {
        Comparator<Zaznam> cmp = (a, b) -> Integer.compare(a.getPriority(), b.getPriority());
        this.abstrPriorQueue = new AbstrPriorQueue(cmp, 5);
        this.pocetZaznamu = 0;
    }

    public PriorQueueZaznam(int sortedKapacita) {
        Comparator<Zaznam> cmp = (a, b) -> Integer.compare(a.getPriority(), b.getPriority());
        this.abstrPriorQueue = new AbstrPriorQueue(cmp, sortedKapacita);
        this.pocetZaznamu = 0;
    }

    @Override
    public void vloz(Zaznam zaznam) {
        abstrPriorQueue.vloz(zaznam);
        pocetZaznamu++;
    }

    @Override
    public Zaznam odeber(int priority) {
        Iterator<Zaznam> it = abstrPriorQueue.iterator();

        while (it.hasNext()) {
            Zaznam z = it.next();
            if (z.getPriority() == priority) {
                it.remove();
                pocetZaznamu--;
                return z;
            }
        }
        preorganizuj();
        return null;
    }

    @Override
    public Zaznam odeberMax() {
        pocetZaznamu--;
        return abstrPriorQueue.odeberMax();
    }

    @Override
    public Iterator<Zaznam> iterator() {
        return abstrPriorQueue.iterator();
    }

    @Override
    public void zrus() {
        pocetZaznamu = 0;
        abstrPriorQueue.zrus();
    }

    @Override
    public void zmenPrioritu(Zaznam zaznam, int priorita) {
        if (zaznam == null) {
            return;
        }
        zaznam.setPriority(priorita);
        abstrPriorQueue.preorganizuj();
    }

    @Override
    public Zaznam select(int priorita) {
        return abstrPriorQueue.select(priorita);
    }

    @Override
    public int rank(Zaznam zaznam) {
        return abstrPriorQueue.rank(zaznam);
    }

    @Override
    public boolean jePrazdny() {
        return abstrPriorQueue.jePrazdny();
    }

    @Override
    public Zaznam zpristupni() {
        return abstrPriorQueue.zpristupni();
    }

    @Override
    public void preorganizuj() {
        abstrPriorQueue.preorganizuj();
    }

    public int getPocetZaznamu() {
        return pocetZaznamu;
    }
}
