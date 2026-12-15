package studysync;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AssignmentTest {

    private Assignment assignment;
    private LocalDate deadline;

    @BeforeEach
    void setUp() {
        deadline = LocalDate.of(2026, 12, 20);
        assignment = new Assignment("DevOps Project", deadline);
    }

    @Test
    void testGetDeadline() {
        assertEquals(deadline, assignment.getDeadline());
    }

    @Test
    void testGetTitle() {
        assertEquals("DevOps Project", assignment.getTitle());
    }

    @Test
    void testIsCompleted() {
        assertFalse(assignment.isCompleted());
    }

    @Test
    void testIsOverdue() {
        assertTrue(assignment.isOverdue(deadline.plusDays(1)));
    }

    @Test
    void testMarkComplete() {
        assignment.markComplete();
        assertTrue(assignment.isCompleted());
    }

    @Test
    void testMarkIncomplete() {
        assignment.markComplete();
        assignment.markIncomplete();
        assertFalse(assignment.isCompleted());
    }
}