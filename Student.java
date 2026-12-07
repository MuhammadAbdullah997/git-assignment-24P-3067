public class Student {
    String name;
    String rollNo;
    int[] marks;

    public Student(String name, String rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public double average() {
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.length;
    }
    // Returns the letter grade on its own line
        public String grade() {
        double avg = average();

        if (avg >= 90) return "A";

        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else return "F";
    }
}