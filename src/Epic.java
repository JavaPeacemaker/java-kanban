import java.util.ArrayList;
import java.util.List;

public class Epic extends Task {
    private ArrayList<Integer> subtaskId = new ArrayList<>();
    public Epic(String title, String description) {
        super(title, description, null);
        subtaskId = new ArrayList<>();
    }
    public Epic(String title, String description, Status status) {
        super(title, description, status);
    }
    public Epic(int id, String title, String description, Status status) {
        super(id, title, description, status);
        subtaskId = new ArrayList<>();
        this.status = status;
    }
    public List<Integer> getSubtaskId() {
        return subtaskId;
    }
    public void setSubtaskId(int id) {
        subtaskId.add(id);
    }

    @Override
    public String toString() {
        return "Epic{" +
                ", taskID= " + getId() +
                ", title= '" + getTitle() + '\'' +
                ", description= '" + getDescription() + '\'' +
                ", status= " + getStatus() +
                '}' + '\n';
    }
}
