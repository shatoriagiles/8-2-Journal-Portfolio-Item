import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {

    @Test
    public void testAddTask() {
        TaskService service = new TaskService();
        Task task = new Task("1", "TaskName", "Description");
        service.addTask(task);
    }

    @Test
    public void testAddDuplicateTask() {
        TaskService service = new TaskService();
        Task task = new Task("1", "TaskName", "Description");
        service.addTask(task);
        assertThrows(IllegalArgumentException.class, () -> {
            service.addTask(task);
        });
    }

    @Test
    public void testDeleteTask() {
        TaskService service = new TaskService();
        Task task = new Task("1", "TaskName", "Description");
        service.addTask(task);
        service.deleteTask("1");
    }

    @Test
    public void testDeleteInvalidTask() {
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteTask("1");
        });
    }

    @Test
    public void testUpdateTask() {
        TaskService service = new TaskService();
        Task task = new Task("1", "TaskName", "Description");
        service.addTask(task);

        service.updateName("1", "NewName");
        service.updateDescription("1", "NewDescription");

        assertEquals("NewName", task.getName());
        assertEquals("NewDescription", task.getDescription());
    }
}