import java.util.Objects;

public class Task {
    protected String description;
    protected String title;
    protected int id;
    protected Status status;

    public Task(int taskID, String title, String description, Status status) {
        this.title = title;
        this.description = description;
        this.id = taskID;
        this.status = status;
    }
    public Task(String title, String description, Status status) {
        this.title = title;
        this.description = description;
        this.status = status;
    }
    protected String getDescription() {
        return description;
    }
    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    public Status getStatus() {
        return status;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || obj.getClass() != getClass())
            return false;

        Task task = (Task) obj;

        return Objects.equals(description, task.description) &&
                Objects.equals(title, task.title) &&
                Objects.equals(id, task.id) &&
                Objects.equals(status, task.status);
    }
    @Override
    public int hashCode() {
        return Objects.hash(description, title, id, status);
    }
    @Override
    public String toString() {
        return "Task{" +
                "description='" + description + '\'' +
                ", taskID=" + id +
                ", title='" + title + '\'' +
                ", status=" + status +
                '}';
    }
}
