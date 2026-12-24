import java.util.*;

public class Lab08 {
    public static void main(String[] args) {
        Set<String> s1 = new HashSet<>();
        s1.addAll(List.of("cat", "a"));

        Set<String> javaSet = new java.util.HashSet<>(List.of("a", "cat"));
        System.out.println("equals: " + s1.equals(javaSet) + ", " + javaSet.equals(s1));
        System.out.println("hash: " + s1.hashCode() + " / " + javaSet.hashCode());
        System.out.println("toArray: " + Arrays.toString(s1.toArray()));

        Set<String> s2 = new HashSet<>();
        s2.addAll(List.of("dog", "B"));

        Set<String> s3 = new HashSet<>();
        s3.addAll(List.of("zebra"));

        List<Set<String>> list = new ArrayList<>(List.of(s1, s2, s3));

        Collections.sort(list, HashSet.setComparator(HashSet.shortlexComparator()));
        System.out.println("shortlex: " + list);

        Collections.sort(list, HashSet.setComparator(String::compareTo));

        System.out.println("natural: " + list);
    }
}
