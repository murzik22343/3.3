public class Student implements Comparable<Student> {
    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(Student other) {
        int result = name.compareTo(other.name);

        if (result == 0) {
            return Integer.compare(age, other.age);
        }

        return result;
    }

    @Override
    public String toString() {
        return name + " " + age;
    }
}