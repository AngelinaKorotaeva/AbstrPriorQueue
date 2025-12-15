package abstrPriorQueue;

import abstrDoubleList.AbstrDoubleList;
import abstrDoubleList.IAbstrDoubleList;
import java.util.ArrayList;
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
                Iterator<T> it = unsortedPart.iterator();
                if (!it.hasNext()) {
                    break;
                }

                T max = it.next();
                while (it.hasNext()) {
                    T next = it.next();
                    if (comparator.compare(next, max) > 0) {
                        max = next;
                    }
                }

                T maxUnsorted = max;

                T posledniSorted = sortedPart.zpristupniPosledni();
                if (comparator.compare(maxUnsorted, posledniSorted) <= 0) {
                    break;
                }

                it = unsortedPart.iterator();
                while (it.hasNext()) {
                    if (it.next().equals(maxUnsorted)) {
                        it.remove();
                        break;
                    }
                }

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
        ArrayList<T> data = new ArrayList<>();

        for (Object t : sortedPart) {
            data.add((T) t);
        }
        for (Object t : unsortedPart) {
            data.add((T) t);
        }

        return new Iterator<T>() {
            private int index = 0;
            private T lastReturned = null;

            @Override
            public boolean hasNext() {
                return index < data.size();
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                lastReturned = data.get(index++);
                return lastReturned;
            }

            @Override
            public void remove() {
                if (lastReturned == null) {
                    throw new IllegalStateException();
                }
                
                odeberKonkretní(lastReturned);

                data.remove(--index);
                lastReturned = null;
            }
        };
    }

    private void odeberKonkretní(T item) {
        prvekNeniNull(item);

        if (!sortedPart.jePrazdny()) {
            sortedPart.zpristupniPrvni();
            while (true) {
                T current = sortedPart.zpristupniAktualni();
                if (current.equals(item)) {
                    sortedPart.odeberAktualni();
                    count--;
                    return;
                }
                try {
                    sortedPart.zpristupniNaslednika();
                } catch (NullPointerException ex) {
                    break;
                }
            }
        }

        if (!unsortedPart.jePrazdny()) {
            unsortedPart.zpristupniPrvni();
            while (true) {
                T current = unsortedPart.zpristupniAktualni();
                if (current.equals(item)) {
                    unsortedPart.odeberAktualni();
                    count--;
                    return;
                }
                try {
                    unsortedPart.zpristupniNaslednika();
                } catch (NullPointerException ex) {
                    break;
                }
            }
        }

        throw new NoSuchElementException();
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
