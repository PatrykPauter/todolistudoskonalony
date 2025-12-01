import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TodoModel model = new TodoModel();
            TodoView view = new TodoView();
            TodoController controller = new TodoController(model, view);

            view.setVisible(true);
        });
    }
}
