
import java.util.*;
import java.time.LocalDate;


class Learner {

    private final String id;
    private final String name;

    Learner(String id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Learner other) {
            return id.equals(other.id);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}


class Course {

    private final String courseId;

    Course(String courseId) {
        this.courseId = courseId;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Course other) {
            return courseId.equals(other.courseId);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return courseId.hashCode();
    }
}


record AttendanceRecord(
        String id,
        String name,
        LocalDate date,
        String status
) {}

public class Main {

    public static void main(String[] args)
            throws InterruptedException {



        Map<Learner, String> learners = new HashMap<>();

        learners.put(new Learner("L101", "Asha"), "Asha");
        learners.put(new Learner("L102", "Ravi"), "Ravi");

        System.out.println("Learner: " +
                learners.get(new Learner("L101", "Asha")));

        Map<Course, String> courses = new HashMap<>();

        courses.put(new Course("C101"), "Java");

        System.out.println("Course: " +
                courses.get(new Course("C101")));

        // Sample attendance data

        String[] lines = {
                "L101|Asha|2024-03-01|P",
                "L101|Asha|2024-03-02|A",
                "L102|Ravi|2024-03-01|P",
                "L102|Ravi|2024-03-02|P",
                "Invalid Line"
        };


        Map<String, int[]> attendance = new LinkedHashMap<>();



        for (String line : lines) {

            String[] parts = line.strip().split("\\|", -1);

            try {

                if (parts.length != 4 ||
                        parts[0].isBlank() ||
                        parts[1].isBlank() ||
                        !(parts[3].equals("P") ||
                                parts[3].equals("A"))) {

                    throw new IllegalArgumentException();
                }

                AttendanceRecord record =
                        new AttendanceRecord(
                                parts[0],
                                parts[1],
                                LocalDate.parse(parts[2]),
                                parts[3]
                        );

                int[] count = attendance.computeIfAbsent(
                        record.name(), k -> new int[2]
                );

                count[0]++; // Total days

                if (record.status().equals("P")) {
                    count[1]++; // Present days
                }



            } catch (RuntimeException e) {
                System.out.println("Malformed line: " + line);
            }
        }



        String title = String.join(" ", "Attendance", "Report");

        System.out.println("\n" + title);
        System.out.println("-".repeat(48));

        System.out.println(String.format(
                "%-12s %-8s %-10s %-10s",
                "Name", "Total", "Present", "Percentage"
        ));

        System.out.println("-".repeat(48));

        for (String name : attendance.keySet()) {

            int[] count = attendance.get(name);

            double percentage = count[1] * 100.0 / count[0];

            String shortName = name.substring(
                    0, Math.min(name.length(), 12)
            );

            System.out.println(String.format(
                    "%-12s %-8d %-10d %.2f%%",
                    shortName, count[0], count[1], percentage
            ));
        }

        System.out.println("-".repeat(48));



        String str = "Java";
        str.concat(" Training");

        System.out.println("\nString: " + str);



        StringBuilder builder = new StringBuilder("Java");
        builder.append(" Training");

        System.out.println("StringBuilder: " + builder);

        

        StringBuffer buffer = new StringBuffer();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                buffer.append("A");
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("StringBuffer length: "
                + buffer.length());
    }
}
