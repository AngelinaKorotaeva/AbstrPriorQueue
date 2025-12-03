package spravaOblasti;

import priorQueueZaznam.IPriorQueueZaznam;
import priorQueueZaznam.PriorQueueZaznam;

public class Oblast {
    private int ID;
    private int maxKapacita;
    private int aktKapacita;
    private final PriorQueueZaznam queue;
    private int sortedKapacita;

    public Oblast(int ID, int maxKapacita, int sortedKapacita) {
        this.ID = ID;
        this.maxKapacita = maxKapacita;
        this.sortedKapacita = sortedKapacita;
        this.aktKapacita = 0;
        this.queue = new PriorQueueZaznam(sortedKapacita);
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getMaxKapacita() {
        return maxKapacita;
    }

    public void setMaxKapacita(int maxKapacita) {
        this.maxKapacita = maxKapacita;
    }

    public int getAktKapacita() {
        return queue.getPocetZaznamu();
    }

    public IPriorQueueZaznam getZaznamy() {
        return queue;
    }

    @Override
    public String toString() {
        return "Oblast " + ID + " (" + getAktKapacita() + "/" + 
                maxKapacita + "), sorted kapacita: " + sortedKapacita;
    }
}
