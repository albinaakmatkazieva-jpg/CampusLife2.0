public class Assignment extends PlanItem {

    public Assignment(String title, Course course,
    int estimatedHours, int daysUntil) {
        super(title, course, estimatedHours, daysUntil);
    }

    @Override
    public String getCategory() {
        return "Assignment";
    }
}
