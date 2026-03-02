public class PlanItem {protected String title;
    protected Course course;
    protected int estimatedHours;
    protected int daysUntil;
    protected boolean completed;

    public PlanItem(String title, Course course,
                    int estimatedHours, int daysUntil) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntil = daysUntil;
        this.completed = false;
    }

    public void markCompleted() {
        completed = true;
    }

    public boolean isUrgent() {
        return daysUntil <= 2 && !completed;
    }

    public String getCategory() {
        return "General Plan";
    }

    @Override
    public String toString() {
        return getCategory() +
                "{title='" + title +
                "', course='" + course.getName() +
                "', hours=" + estimatedHours +
                ", dueIn=" + daysUntil +
                ", completed=" + completed + "}";
    }
}
