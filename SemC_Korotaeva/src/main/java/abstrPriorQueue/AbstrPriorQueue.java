package abstrPriorQueue;

import abstrDoubleList.AbstrDoubleList;
import abstrDoubleList.IAbstrDoubleList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class AbstrPriorQueue<T> implements IAbstrPriorQueue<T> {

    private final Comparator<? super T> comparator;
    private final IAbstrDoubleList<T> sortedPart;
    private final IAbstrDoubleList<T> unsortedPart;
    private final int sortedKapacita;
    private int count;

    public AbstrPriorQueue(Comparator<? super T> comparator, int sortedKapacita) {
        this.comparator = comparator;
        this.sortedPart = new AbstrDoubleList<>();
        this.unsortedPart = new AbstrDoubleList<>();
        this.sortedKapacita = sortedKapacita;
        this.count = 0;
    }

    @Override
    public void zrus() {
        sortedPart.zrus();
        unsortedPart.zrus();
        count = 0;
    }

    @Override
    public boolean jePrazdny() {
        return count == 0;
    }

    @Override
    public void vloz(T data) {
        prvekNeniNull(data);

        if (jePrazdny()) {
            sortedPart.vlozPrvni(data);
            count++;
            return;
        }

        if (sortedPart.getPocetPrvku() < sortedKapacita) {
            sortedPart.zpristupniPrvni();
            int index = 0;

            while (index < sortedPart.getPocetPrvku()) {
                T current = sortedPart.zpristupniAktualni();

                if (comparator.compare(data, current) > 0) {
                    sortedPart.vlozPredchudce(data);
                    count++;
                    return;
                }
                try {
                    if (index < count) {
                        sortedPart.zpristupniNaslednika();
                    }
                } catch (NullPointerException ex) {
                    break;
                }
                index++;
            }
            sortedPart.vlozPosledni(data);
            count++;
            return;
        }
        unsortedPart.vlozPosledni(data);
        count++;
    }

    @Override
    public T odeberMax() {
        prazdnySeznam();

        T odebradaData = sortedPart.odeberPrvni();
        if (count > 0) {
            count--;
        }
        if (!unsortedPart.jePrazdny()) {
            T max = najdiMax();
            odeberVUnsorted(max);
            vloz(max);
        }

        return odebradaData;
    }

    private void odeberVUnsorted(T t) {
        Iterator it = unsortedPart.iterator();

        while (it.hasNext()) {
            T item = (T) it.next();
            if (item.equals(t)) {
                it.remove();
                return;
            }
        }
    }

    private T najdiMax() {
        T max = unsortedPart.zpristupniPrvni();

        Iterator it = unsortedPart.iterator();

        while (it.hasNext()) {
            T t = (T) it.next();
            if (comparator.compare(t, max) > 0) {
                max = t;
            }
        }

        return max;
    }

    @Override
    public T zpristupni() {
        prazdnySeznam();
        return sortedPart.zpristupniPrvni();
    }

    @Override
    public void preorganizuj() {
        prazdnySeznam();

        sortedPart.zpristupniPrvni();
        for (int i = 0; i < sortedKapacita && !sortedPart.jePrazdny(); i++) {
            vloz(sortedPart.odeberPrvni());
        }

        if (!unsortedPart.jePrazdny()) {
            while (true) {
                T maxUnsorted = najdiMax();
                T posledniSorted = sortedPart.zpristupniPosledni();

                if (comparator.compare(maxUnsorted, posledniSorted) <= 0) {
                    break;
                }

                odeberVUnsorted(maxUnsorted);

                T sortedLast = sortedPart.odeberPosledni();
                unsortedPart.vlozPosledni(sortedLast);

                vloz(maxUnsorted);
            }
        }
    }

    @Override
    public T select(int k) {
        if (k < 1) {
            throw new IndexOutOfBoundsException("k < 1");
        }
        sortedPart.zpristupniPrvni();
        int index = 1;
        boolean sort = false;

        while (index < k) {
            if (index < sortedKapacita) {
                try {
                    sortedPart.zpristupniNaslednika();
                } catch (Exception ex) {
                    break;
                }
            } else {
                sort = true;
                try {
                    if (index == sortedKapacita) {
                        unsortedPart.zpristupniPrvni();
                    } else {
                        unsortedPart.zpristupniNaslednika();
                    }
                } catch (Exception ex) {
                    break;
                }
            }
            index++;
        }

        if (sort) {
            return unsortedPart.zpristupniAktualni();
        } else {
            return sortedPart.zpristupniAktualni();
        }
    }

    @Override
    public int rank(T data) {
        int pocet = 0;

        Iterator it = sortedPart.iterator();

        while (it.hasNext()) {
            T item = (T) it.next();
            if (comparator.compare(item, data) > 0) {
                pocet++;
            }
        }

        it = unsortedPart.iterator();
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
        return new Iterator<T>() {

            private final Iterator<T> itSorted = sortedPart.iterator();
            private final Iterator<T> itUnsorted = unsortedPart.iterator();

            private Iterator<T> activeIt = itSorted;
            private boolean inSorted = true;

            private T lastReturned = null;

            @Override
            public boolean hasNext() {
                if (activeIt.hasNext()) {
                    return true;
                }
                if (inSorted) {
                    inSorted = false;
                    activeIt = itUnsorted;
                    return activeIt.hasNext();
                }
                return false;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                lastReturned = activeIt.next();
                return lastReturned;
            }

            @Override
            public void remove() {
                if (lastReturned == null) {
                    throw new IllegalStateException();
                }

                odeberKonkretni(lastReturned);
                lastReturned = null;
            }
        };
    }

    private void odeberKonkretni(T item) {
        prvekNeniNull(item);

        try {
            sortedPart.zpristupniPrvni();
            do {
                if (sortedPart.zpristupniAktualni().equals(item)) {
                    sortedPart.odeberAktualni();
                    count--;
                    if (!unsortedPart.jePrazdny()) {
                        T max = najdiMax();
                        odeberVUnsorted(max);
                        vloz(max);
                    }
                    return;
                }
                sortedPart.zpristupniNaslednika();
            } while (true);
        } catch (NullPointerException | NoSuchElementException ex) {
        }

        try {
            unsortedPart.zpristupniPrvni();
            do {
                if (unsortedPart.zpristupniAktualni().equals(item)) {
                    unsortedPart.odeberAktualni();
                    count--;
                    return;
                }
                unsortedPart.zpristupniNaslednika();
            } while (true);
        } catch (NullPointerException | NoSuchElementException ex) {
        }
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
