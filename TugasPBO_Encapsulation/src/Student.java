public class Student extends Person {
    // Private attributes (Encapsulation)
    private int numCourses = 0;
    private String[] courses = {};
    private int[] grades = {};

    // Constructor
    public Student(String name, String address) {
        super(name, address);
        this.courses = new String[10]; // maksimal 10 mata kuliah
        this.grades  = new int[10];
    }

    // Menambahkan mata kuliah beserta nilai
    public void addCourseGrade(String course, int grade) {
        if (numCourses < courses.length) {
            courses[numCourses] = course;
            grades[numCourses]  = grade;
            numCourses++;
            System.out.println("Mata kuliah \"" + course + "\" dengan nilai " + grade + " berhasil ditambahkan.");
        } else {
            System.out.println("Tidak dapat menambahkan mata kuliah, kapasitas penuh.");
        }
    }

    // Menampilkan semua mata kuliah dan nilai
    public void printGrades() {
        if (numCourses == 0) {
            System.out.println("Belum ada mata kuliah yang terdaftar.");
        } else {
            System.out.println("Daftar Nilai " + getName() + ":");
            System.out.println("-----------------------------");
            for (int i = 0; i < numCourses; i++) {
                System.out.println((i + 1) + ". " + courses[i] + " : " + grades[i]);
            }
            System.out.println("-----------------------------");
        }
    }

    // Menghitung rata-rata nilai
    public double getAverageGrade() {
        if (numCourses == 0) return 0.0;
        int total = 0;
        for (int i = 0; i < numCourses; i++) {
            total += grades[i];
        }
        return (double) total / numCourses;
    }

    // toString override
    @Override
    public String toString() {
        return "Student: " + getName() + "(" + getAddress() + ")";
    }
}
