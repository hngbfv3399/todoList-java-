import java.util.Scanner;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TodoService todoService = new TodoService();
        int userSelect = 0;

        while (userSelect != 3) {
            System.out.println("==== Todo List ===");
            System.out.println("1. 추가 2. 선택 3.종료");
            displayTodoList(todoService);

            if (!sc.hasNextInt()) {
                System.out.println("숫자를 입력해주세요.");
                sc.nextLine();
                continue;
            }
            
            userSelect = sc.nextInt();
            sc.nextLine();

            switch (userSelect) {
                case 1:
                    System.out.println("입력할 내용을 추가해주세요!");
                    String content = sc.nextLine();
                    todoService.addTodo(content);
                    break;
                case 2:
                    handleSelectTodo(sc, todoService);
                    break;
                case 3:
                    System.out.println("종료합니다.");
                    break;
                default:
                    System.out.println("잘못된 선택입니다.");
                    break;
            }
        }
        sc.close();
    }

    private static void displayTodoList(TodoService todoService) {
        ArrayList<Todo> todoList = todoService.getTodoList();
        
        if (todoList.isEmpty()) {
            System.out.println("오늘 할 일이 없습니다!");
            return;
        }

        System.out.printf("%-5s %-20s %-10s\n", "번호", "내용", "체크");
        System.out.println("----------------------------------------");

        for (int i = 0; i < todoList.size(); i++) {
            Todo todo = todoList.get(i);
            System.out.printf("%-5d %-20s %-10s\n",
                    i + 1,
                    todo.getContent(),
                    todo.isDone() ? "✅" : "❌");
        }
    }

    private static void handleSelectTodo(Scanner sc, TodoService todoService) {
        System.out.print("몇 번째 할 일을 보시겠습니까? : ");
        
        if (!sc.hasNextInt()) {
            System.out.println("숫자를 입력해주세요.");
            sc.nextLine();
            return;
        }

        int selectTodoNumber = sc.nextInt();
        sc.nextLine();

        ArrayList<Todo> todoList = todoService.getTodoList();
        if (selectTodoNumber < 1 || selectTodoNumber > todoList.size()) {
            System.out.println("잘못된 번호입니다.");
            return;
        }

        int index = selectTodoNumber - 1;
        Todo selectedTodo = todoService.findTodo(index);

        System.out.println(selectedTodo.getContent());
        System.out.println("어떤 작업을 원하십니까?");
        System.out.println("1. 삭제 2. 완료처리 3. 수정 4. 전 단계");

        if (!sc.hasNextInt()) {
            System.out.println("숫자를 입력해주세요.");
            sc.nextLine();
            return;
        }

        int selectChoice = sc.nextInt();
        sc.nextLine();

        switch (selectChoice) {
            case 1:
                todoService.deleteTodo(index);
                System.out.println("삭제 완료!");
                break;
            case 2:
                todoService.completeTodo(index);
                System.out.println("완료 처리!");
                break;
            case 3:
                String prevTodoContent = selectedTodo.getContent();
                System.out.println("현재 내용: " + prevTodoContent);
                System.out.print("수정 할 내용을 작성해주세요 : ");
                
                String inputUpdateText = sc.nextLine();
                if (inputUpdateText.isBlank()) {
                    System.out.println("내용은 비울 수 없습니다.");
                    return;
                }
                
                todoService.updateTodo(index, inputUpdateText);
                System.out.println("수정 전 내용 : " + prevTodoContent + " 수정 후 내용 : " + todoService.findTodo(index).getContent());
                break;
            case 4:
                break;
            default:
                System.out.println("잘못된 선택입니다.");
                break;
        }
    }
}
