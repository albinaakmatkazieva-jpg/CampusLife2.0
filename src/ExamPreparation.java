public class ExamPreparation extends PlanItem {

    public ExamPreparation(String title, Course course,
                           int estimatedHours, int daysUntil) {
        super(title, course, estimatedHours, daysUntil);
    }

    @Override
    public boolean isUrgent() {
        return daysUntil <= 5 && !completed;
    }

    @Override
    public String getCategory() {
        return "Exam Prep";
    }
}
