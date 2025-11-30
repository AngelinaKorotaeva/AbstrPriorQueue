package abstrPriorQueue;

import abstrDoubleList.AbstrDoubleList;
import abstrDoubleList.IAbstrDoubleList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class AbstrPriorQueue<T> implements IAbstrPriorQueue<T>, Iterable<T>{
    
    private final Comparator<? super T> comparator;
    private final IAbstrDoubleList<T> seznam;
    
    public AbstrPriorQueue(Comparator<? super T> comparator) {
        this.comparator = comparator;
        this.seznam = new AbstrDoubleList<>();
    }

    @Override
    public void zrus() {
        seznam.zrus();
    }

    @Override
    public boolean jePrazdny() {
        return seznam.jePrazdny();
    }

    @Override
    public void vloz(T data) {
        prvekNeniNull(data);
        
        if (jePrazdny()) {
            seznam.vlozPrvni(data);
            return;
        }
        
        seznam.zpristupniPrvni();
        while (true) {
            T current = seznam.zpristupniAktualni();
            if (comparator.compare(data, current) > 0) {
                seznam.vlozPredchudce(data);
                return;
            }
            try {
                seznam.zpristupniNaslednika();
            } catch (NoSuchElementException e) {
                seznam.vlozPosledni(data);
                return;
            }
        }
    }

    @Override
    public T odeberMax() {
        prazdnySeznam();
        return seznam.odeberPrvni();
    }

    @Override
    public T zpristupni() {
        prazdnySeznam();
        return seznam.zpristupniPrvni();
    }

    @Override
    public void preorganizuj() {
        prazdnySeznam();
        
        AbstrDoubleList<T> newList = new AbstrDoubleList<>();
    }

    @Override
    public T select(int k) {
        if (k < 1) {
            throw new IndexOutOfBoundsException("k < 1");
        }
        seznam.zpristupniPrvni();
        int index = 1;
        
        while (index < k) {
            seznam.zpristupniNaslednika();
            index++;
        }
        
        return seznam.zpristupniAktualni();
    }

    @Override
    public int rank(T data) {
        int pocet = 0;
        
        Iterator it = seznam.iterator();
        
        while (it.hasNext()) {
            T item = (T) it.next();
            if (comparator.compare(item, data) > 0) pocet++;
        }
        return pocet;
    }

    @Override
    public Iterator iterator() {
        return seznam.iterator();
    }
    
    private void prazdnySeznam() {
        if (jePrazdny()) {
            throw new NoSuchElementException();
        }
    }

    private void prvekNeniNull(T data) {
        if (data == null) {
            throw new NullPointerException();
        }
    }
    
}
