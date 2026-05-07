import java.util.ArrayList;

public class TodoService {
    private ArrayList<Todo> todoList = new ArrayList<>();

    public void addTodo(String content) {
        todoList.add(new Todo(content));
    }

    public Todo findTodo(int index) {
        if (index < 0 || index >= todoList.size()) {
            return null;
        }
        return todoList.get(index);
    }

    public void deleteTodo(int index) {
        if (index >= 0 && index < todoList.size()) {
            todoList.remove(index);
        }
    }

    public void completeTodo(int index) {
        Todo todo = findTodo(index);
        if (todo != null) {
            todo.setDone(true);
        }
    }

    public void updateTodo(int index, String newContent) {
        Todo todo = findTodo(index);
        if (todo != null) {
            todo.setContent(newContent);
        }
    }

    public ArrayList<Todo> getTodoList() {
        return todoList;
    }
}
