import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TodoList todoList = new TodoList(sc);
        int userSelect = 0;
        while (userSelect != 3) {
            System.out.println("==== Todo List ===");
            System.out.println("1. 추가 2. 선택 3.종료");
            System.out.println(todoList);
            userSelect = sc.nextInt();
            sc.nextLine();
            switch (userSelect) {
                case 1:
                    todoList.addTodo();
                    break;
                case 2:
                    todoList.viewTodo();
                    break;
                case 3:
                    break;
                default:
                    break;
            }
        }

    }
}
