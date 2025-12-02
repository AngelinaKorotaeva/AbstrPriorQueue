package abstrPriorQueue;

import java.util.Iterator;

public interface IAbstrPriorQueue<T> extends Iterable<T>{
    /**
     * Zruší všechny vložené datové objekty.
     */
    void zrus();
    
    /**
     *  Zjistí, zda PF je prázdná.
     * @return true pokud je prázdná, jinák vratí false.
     */
    boolean jePrazdny();
    
    /**
     * Vloží referenci na datový objekt do PF.
     * @param data 
     */
    void vloz(T data);
    
    /**
     * Odebraní datového objektu s maximální prioritou z PF.
     * @return reference datového objektu.
     */
    T odeberMax();
    
    /**
     * Zpřístupnění datového objektu v PF.
     * @return datový object s maximální prioritou.
     */
    T zpristupni();
    
    /**
     * Provede přeorganizování fronty podle hodnot priorit datových objektů.
     */
    void preorganizuj();
    
    /**
     * Vrátí záznam s k-tou nejvyšší prioritou.
     * @param k
     * @return rátí k-tý nejdůležitější.
     */
    T select(int k);
    
    /**
     * Reprezentující, kolik prvků má vyšší prioritu než vstupní prvek.
     * @param data
     * @return celé číslo.
     */
    int rank(T data);
    
    /**
     * Vytvoří iterátor PF.
     * @return vytvoreny iterator.
     */
    @Override
    Iterator<T> iterator();
}
