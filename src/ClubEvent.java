public class ClubEvent extends PlanItem {

    public ClubEvent(String title, Course course,
                     int estimatedHours, int daysUntil) {
        super(title, course, estimatedHours, daysUntil);
    }

    @Override
    public boolean isUrgent() {
        return daysUntil <= 1 && !completed;
    }

    @Override
    public String getCategory() {
        return "Club Event";
    }
}