package priorQueueZaznam;

import abstrPriorQueue.IAbstrPriorQueue;
import java.util.Iterator;

public interface IPriorQueueZaznam<Zaznam> extends IAbstrPriorQueue<Zaznam>{
    /**
     * Vloží záznam rozšířený o hodnotu priority do prioritní fronty.
     * @param zaznam 
     */
    @Override
    void vloz(Zaznam zaznam);
    
    /**
     * Odebere záznam z fronty podle priority.
     * @param priority
     * @return odebraný záznam.
     */
    Zaznam odeber(int priority);
    
    /**
     * Odebere záznam z fronty z nejvyšší prioritou.
     * @return 
     */
    @Override
    Zaznam odeberMax();
    
    /**
     * Dodá instanci iterátoru.
     * @return 
     */
    @Override
    Iterator<Zaznam> iterator();
    
    /**
     * Zruší obsah prioritní fronty.
     */
    @Override
    void zrus();
    
    /**
     * Vyhledá podle priority záznam a nastaví u něj novou prioritu.
     * @param zaznam
     * @param priority 
     */
    void zmenPrioritu(Zaznam zaznam, int priority);
    
    /**
     * Vrátí záznam s k-tou nejvyšší prioritou.
     * @param priority
     * @return záznam s k-tou nejvyšší prioritou.
     */
    @Override
    Zaznam select(int priority);
    
    /**
     * Dodá počet záznamů, které mají vyšší prioritu než záznam v parametru metody.
     * @param zaznam
     * @return počet záznamů.
     */
    @Override
    int rank(Zaznam zaznam);
}
