package abstrPriorQueue;

import abstrDoubleList.AbstrDoubleList;
import abstrDoubleList.IAbstrDoubleList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class AbstrPriorQueue<T> implements IAbstrPriorQueue<T> {

    private final Comparator<? super T> comparator;
    private final IAbstrDoubleList<T> seznam;
    private final int sortedKapacita;
    private int count;

    public AbstrPriorQueue(Comparator<? super T> comparator, int sortedKapacita) {
        this.comparator = comparator;
        this.seznam = new AbstrDoubleList<>();
        this.sortedKapacita = sortedKapacita;
        this.count = 0;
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
            count++;
            return;
        }

        if (count < sortedKapacita) {
            seznam.zpristupniPrvni();
            int index = 0;

            while (index < count) {
                T current = seznam.zpristupniAktualni();

                if (comparator.compare(current, data) < 0) {
                    seznam.vlozPredchudce(data);
                    count++;
                    return;
                }
                index++;
                if (index < count) {
                    seznam.zpristupniNaslednika();
                }
            }

            seznam.vlozPosledni(data);
            count++;
            return;
        }
        count++;
        seznam.vlozPosledni(data);
    }

    @Override
    public T odeberMax() {
        prazdnySeznam();

        T odebradaData = seznam.odeberPrvni();
        if (count > 0) {
            count--;
        }
        return odebradaData;
    }

    @Override
    public T zpristupni() {
        prazdnySeznam();
        return seznam.zpristupniPrvni();
    }

    private void vlozData(T data) {
        if (count == 0) {
            seznam.vlozPrvni(data);
            count++;
            return;
        }

        seznam.zpristupniPrvni();

        int index = 0;

        while (index < sortedKapacita) {

            T current = seznam.zpristupniAktualni();

            if (comparator.compare(data, current) > 0) {
                seznam.vlozPredchudce(data);
                count++;
                return;
            }

            try {
                seznam.zpristupniNaslednika();
            } catch (Exception e) {
                break;
            }

            index++;
        }

        seznam.vlozPosledni(data);
        count++;
    }

    @Override
    public void preorganizuj() {
        prazdnySeznam();

        if (count <= sortedKapacita) {
            while (!jePrazdny()) {
                vlozData(seznam.odeberPrvni());
            }
            return;
        }
        
        IAbstrDoubleList<T> sortedPart = new AbstrDoubleList<>();
        seznam.zpristupniPrvni();
        for (int i = 0; i < sortedKapacita; i++) {
            sortedPart.vlozPosledni(seznam.zpristupniAktualni());
            if (i < sortedKapacita - 1) {
                try {
                    seznam.zpristupniNaslednika();
                } catch (Exception e) {
                    break;
                }
            }
        }

        IAbstrDoubleList<T> unsortedPart = new AbstrDoubleList<>();
        while (true) {
            try {
                T next = seznam.zpristupniNaslednika();
                unsortedPart.vlozPosledni(next);
            } catch (Exception e) {
                break;
            }
        }

        seznam.zrus();
        count = 0;

        Iterator it = sortedPart.iterator();
        while (it.hasNext()) {
            vlozData((T) it.next());
        }

        it = unsortedPart.iterator();
        while (it.hasNext()) {
            vlozData((T) it.next());
        }
    }

    @Override
    public T select(int k) {
        if (k < 1) {
            throw new IndexOutOfBoundsException("k < 1");
        }
        seznam.zpristupniPrvni();
        int index = 1;

        while (index < k) {
            try {
                seznam.zpristupniNaslednika();
            } catch (Exception ex) {
                break;
            }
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
            if (comparator.compare(item, data) > 0) {
                pocet++;
            }
        }
        return pocet;
    }

    @Override
    public Iterator<T> iterator() {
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
