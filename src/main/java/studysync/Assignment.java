
package studysync;

import java.time.LocalDate;

/**
 * Represents an academic assignment within StudySync.
 */
public class Assignment {

    private String title;
    private LocalDate deadline;
    private boolean completed;

    /**
     * Creates a new incomplete assignment.
     *
     * @param title the assignment title
     * @param deadline the assignment deadline
     */
    public Assignment(String title, LocalDate deadline) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                "Assignment title cannot be empty."
            );
        }

        if (deadline == null) {
            throw new IllegalArgumentException(
                "Deadline cannot be null."
            );
        }

        this.title = title;
        this.deadline = deadline;
        this.completed = false;
    }

    /** @return the assignment title */
    public String getTitle() {
        return title;
    }

    /** @return the assignment deadline */
    public LocalDate getDeadline() {
        return deadline;
    }

    /** @return whether the assignment is completed */
    public boolean isCompleted() {
        return completed;
    }

    /** Marks the assignment as completed. */
    public void markComplete() {
        completed = true;
    }

    /** Marks the assignment as incomplete. */
    public void markIncomplete() {
        completed = false;
    }

    /**
     * Determines whether an incomplete assignment is overdue.
     *
     * @param currentDate the date to compare against
     * @return true if the assignment is overdue
     */
    public boolean isOverdue(LocalDate currentDate) {
        return !completed && currentDate.isAfter(deadline); // isAfter returns true if the current date is after the deadline(LocalDate)
    }
}
