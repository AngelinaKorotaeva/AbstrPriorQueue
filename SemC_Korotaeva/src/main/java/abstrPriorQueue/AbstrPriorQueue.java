package abstrPriorQueue;

import abstrDoubleList.AbstrDoubleList;
import abstrDoubleList.IAbstrDoubleList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class AbstrPriorQueue<T> implements IAbstrPriorQueue<T> {

    private final Comparator<? super T> comparator;
    private final IAbstrDoubleList<T> seznam;
    private final int sortedKapacita;
    private int sortedCount;

    public AbstrPriorQueue(Comparator<? super T> comparator, int sortedKapacita) {
        this.comparator = comparator;
        this.seznam = new AbstrDoubleList<>();
        this.sortedKapacita = sortedKapacita;
        this.sortedCount = 0;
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
            sortedCount++;
            return;
        }

        if (sortedCount < sortedKapacita) {
            seznam.zpristupniPrvni();
            int index = 0;

            while (index < sortedCount) {
                T current = seznam.zpristupniAktualni();

                if (comparator.compare(current, data) < 0) {
                    seznam.vlozPredchudce(data);
                    sortedCount++;
                    return;
                }

                index++;
                if (index < sortedCount) {
                    seznam.zpristupniNaslednika();
                }
            }

            seznam.vlozPosledni(data);
            sortedCount++;
            return;
        }
        seznam.vlozPosledni(data);
    }

    @Override
    public T odeberMax() {
        prazdnySeznam();

        T odebradaData = seznam.odeberPrvni();
        if (sortedCount > 0) {
            sortedCount--;
        }
        return odebradaData;
    }

    @Override
    public T zpristupni() {
        prazdnySeznam();
        return seznam.zpristupniPrvni();
    }

    @Override
    public void preorganizuj() {
        prazdnySeznam();

        seznam.zpristupniPrvni();
        T[] arr = (T[]) new Object[seznam.getPocetPrvku()];
        int ind = 0;
        while (true) {
            arr[ind++] = seznam.zpristupniAktualni();
            System.out.println(seznam.zpristupniAktualni());
            try {
                seznam.zpristupniNaslednika();
            } catch (NullPointerException ex) {
                break;
            }
        }

        java.util.Arrays.sort(arr, comparator.reversed());
        seznam.zrus();
        sortedCount = 0;

        for (int i = 0; i < ind; i++) {
            vloz(arr[i]);
            System.out.println(arr[i]);
        }

//        seznam.zpristupniPrvni();
//        T[] arr = (T[]) new Object[sortedCount];
//        for (int i = 0; i < sortedCount; i++) {
//            arr[i] = seznam.zpristupniAktualni();
//            if (i + 1 < sortedCount) {
//                seznam.zpristupniNaslednika();
//            }
//        }
//
//        java.util.Arrays.sort(arr, comparator.reversed());
//
//        seznam.zpristupniPrvni();
//        for (int i = 0; i < sortedCount; i++) {
//            seznam.odeberAktualni();
//            seznam.vlozPredchudce(arr[i]);
//            if (i + 1 < sortedCount) {
//                seznam.zpristupniNaslednika();
//            }
//        }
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
