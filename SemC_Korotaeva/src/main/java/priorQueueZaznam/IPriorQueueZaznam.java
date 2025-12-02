package priorQueueZaznam;

import abstrPriorQueue.IAbstrPriorQueue;
import java.util.Iterator;

public interface IPriorQueueZaznam<Zaznam> extends IAbstrPriorQueue<Zaznam>{
    void vloz(Zaznam zaznam);
    Zaznam odeber(int priority);
    Zaznam odeberMax();
    Iterator<Zaznam> iterator();
    void zrus();
    void zmenPrioritu(Zaznam zaznam, int priority);
    Zaznam select(int priority);
    int rank(Zaznam zaznam);
}
