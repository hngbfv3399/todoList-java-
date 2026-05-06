import java.util.ArrayList;
import java.util.Scanner;

public class TodoList {
    ArrayList<Todo> todoList = new ArrayList<>();
    Scanner sc;

    public TodoList(Scanner sc) {
        this.sc = sc;
    }

    public void addTodo() {
        String userInputMemo;
        System.out.println("입력할 내용을 추가해주세요!");

        userInputMemo = sc.nextLine();
        todoList.add(new Todo(userInputMemo));

    }

    public void viewTodo() {
        int selectTodoNumber = 0;
        int selectChoice = 0;

        System.out.print("몇 번째 할 일을 보시겠습니까? : ");

        if (!sc.hasNextInt()) {
            System.out.println("숫자를 입력해주세요.");
            sc.nextLine();
            return;
        }

        selectTodoNumber = sc.nextInt();
        sc.nextLine();

        if (selectTodoNumber < 1 || selectTodoNumber > todoList.size()) {
            System.out.println("잘못된 번호입니다.");
            return;
        }

        Todo selectedTodo = todoList.get(selectTodoNumber - 1);

        System.out.println(selectedTodo.content);
        System.out.println("어떤 작업을 원하십니까?");
        System.out.println("1. 삭제 2. 완료처리");

        if (!sc.hasNextInt()) {
            System.out.println("숫자를 입력해주세요.");
            sc.nextLine();
            return;
        }

        selectChoice = sc.nextInt();
        sc.nextLine();
        switch (selectChoice) {
            case 1:
                todoList.remove(selectTodoNumber - 1);
                System.out.println("삭제 완료!");
                break;
            case 2:
                selectedTodo.isDone = true;
                System.out.println("완료 처리!");
                break;
            default:
                System.out.println("잘못된 선택입니다.");
                break;
        }
    }

    @Override
    public String toString() {
        if (todoList.isEmpty()) {
            return "오늘 할 일이 없습니다!";
        }

        StringBuilder sb = new StringBuilder();

        sb.append(String.format("%-5s %-20s %-10s\n", "번호", "내용", "체크"));
        sb.append("----------------------------------------\n");

        for (int i = 0; i < todoList.size(); i++) {
            sb.append(String.format("%-5d %-20s %-10s\n",
                    i + 1,
                    todoList.get(i).content,
                    todoList.get(i).isDone ? "✅" : "❌"));
        }

        return sb.toString();
    }
}
