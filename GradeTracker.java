public class GradeTracker {
    public static void main(String[] args) {
        Student[] s = {
            new Student("Ali", "001", new int[]{80, 90, 70}),
            new Student("Sara", "002", new int[]{95, 85, 90}),
            new Student("Abdullah", "24P-3067", new int[]{60, 75, 88})
        };
        for (Student st : s)
            System.out.println(st.name + ": " + st.average());
    }
}