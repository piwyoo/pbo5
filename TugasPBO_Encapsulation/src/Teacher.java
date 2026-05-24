public class Teacher extends Person {
    // Private attributes (Encapsulation)
    private int numCourses = 0;
    private String[] courses = {};

    // Constructor
    public Teacher(String name, String address) {
        super(name, address);
        this.courses = new String[10]; // maksimal 10 mata kuliah
    }

    // Menambahkan mata kuliah yang diampu
    // Return false jika mata kuliah sudah ada (already existed)
    public boolean addCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                System.out.println("Mata kuliah \"" + course + "\" sudah ada. Gagal ditambahkan.");
                return false;
            }
        }
        if (numCourses < courses.length) {
            courses[numCourses] = course;
            numCourses++;
            System.out.println("Mata kuliah \"" + course + "\" berhasil ditambahkan ke daftar pengampu.");
            return true;
        } else {
            System.out.println("Kapasitas mata kuliah penuh.");
            return false;
        }
    }

    // Menghapus mata kuliah yang diampu
    // Return false jika mata kuliah tidak ditemukan (does not exist)
    public boolean removeCourse(String course) {
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                // Geser elemen ke kiri
                for (int j = i; j < numCourses - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[numCourses - 1] = null;
                numCourses--;
                System.out.println("Mata kuliah \"" + course + "\" berhasil dihapus.");
                return true;
            }
        }
        System.out.println("Mata kuliah \"" + course + "\" tidak ditemukan. Gagal dihapus.");
        return false;
    }

    // toString singkat (tp = teacher person)
    public String tpString() {
        return "Teacher: " + getName() + "(" + getAddress() + ")";
    }

    // toString override
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Teacher: ").append(getName()).append("(").append(getAddress()).append(")\n");
        sb.append("Mata Kuliah yang Diampu:\n");
        if (numCourses == 0) {
            sb.append("  (belum ada mata kuliah)");
        } else {
            for (int i = 0; i < numCourses; i++) {
                sb.append("  ").append(i + 1).append(". ").append(courses[i]).append("\n");
            }
        }
        return sb.toString().trim();
    }
}
