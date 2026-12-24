import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HashSet<E> implements Set<E> {
    private static final Object PRESENT = new Object();
    private final Map<E, Object> map;

    public HashSet() {
        this.map = new HashMap<>();
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public boolean contains(Object o) {
        return map.containsKey(o);
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }


    @Override
    public boolean add(E e) {
        return map.put(e, PRESENT) == null;
    }

    @Override
    public boolean remove(Object o) {
        return map.remove(o) != null;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object e : c) {
            if (!contains(e)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            if (add(e)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object o : c) {
            if (remove(o)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
        map.clear();
    }



    // -----------------------              -----------------------------------------//

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Set<?>)) return false;

        Set<?> other = (Set<?>) o;
        if (this.size() != other.size()) return false;

        return this.containsAll(other);
    }

    @Override
    public int hashCode() {
        int sum = 0;
        for (E e : this) {
            if (e != null) {
                sum += e.hashCode();
            }
        }
        return sum;
    }

    @Override
    public Object[] toArray() {
        Object[] arr = new Object[this.size()];
        int i = 0;
        for (E e : this) {
            arr[i++] = e;
        }
        return arr;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <T> T[] toArray(T[] a) {
        int size = this.size();
        T[] arr = a.length >= size
                ? a
                : (T[]) Array.newInstance(a.getClass().getComponentType(), size);
        int i = 0;
        for (E e : this) {
            arr[i++] = (T) e;
        }
        if (arr.length > size) {
            arr[size] = null;
        }
        return arr;
    }

    @Override
    public String toString() {
        return map.keySet().toString();
    }

    // ----------------------- ข้อ 2: Shortlex Comparator -----------------------

    public static Comparator<String> shortlexComparator() {
        return new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                if (s1.length() != s2.length()) {
                    return Integer.compare(s1.length(), s2.length());
                }
                return s1.compareToIgnoreCase(s2);
            }
        };
    }



    public static <E> Comparator<Set<E>> setComparator(Comparator<E> cmp) {
        return new Comparator<Set<E>>() {
            @Override
            public int compare(Set<E> s1, Set<E> s2) {
                if (s1.size() != s2.size()) {
                    return Integer.compare(s1.size(), s2.size());
                }

                List<E> list1 = new ArrayList<>(s1);
                List<E> list2 = new ArrayList<>(s2);
                Collections.sort(list1, cmp);
                Collections.sort(list2, cmp);

                for (int i = 0; i < list1.size(); i++) {
                    int diff = cmp.compare(list1.get(i), list2.get(i));
                    if (diff != 0) {
                        return diff;
                    }
                }
                return 0;
            }
        };
    }

}


