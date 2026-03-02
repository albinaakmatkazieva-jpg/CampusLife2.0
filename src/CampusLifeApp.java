import java.util.ArrayList;
public class CampusLifeApp {
    public static void main(String[] args) {
        //Courses
        Course oop = new Course("OOP", "Dr.Lee", 6);
        Course dm = new Course("Discreate Math", "Dr.Kim", 5);
        Course eng = new Course("English", "Ms.Anna", 4);

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(oop);
        courses.add(dm);
        courses.add(eng);

        System.out.println("=== COURSES ===");
        for (Course c : courses)
            System.out.println(c);

        // Plan items
        ArrayList<PlanItem> plans = new ArrayList<>();

        plans.add(new Assignment("Lab 2", oop, 3, 1));
        plans.add(new Assignment("Essay", eng, 4, 4));
        plans.add(new ExamPreparation("Midterm Study", dm, 6, 5));
        plans.add(new ClubEvent("Programming Club", oop, 2, 1));

        System.out.println("\n=== PLAN ITEMS ===");
        for (PlanItem p : plans) {
            System.out.println(p);
            if (p.isUrgent())
                System.out.println("  ⚠ URGENT!");
        }

        // total remaining hours
        int totalHours = 0;
        for (PlanItem p : plans) {
            if (!p.completed)
                totalHours += p.estimatedHours;
        }

        System.out.println("\nTotal remaining hours: " + totalHours);

        // mark completed
        plans.get(0).markCompleted();

        System.out.println("\nUpdated item:");
        System.out.println(plans.get(0));
    }
}