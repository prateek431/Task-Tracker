import java.util.Scanner;
import java.util.Set;

public class DisplayService {
    public static void showMenu(){
        System.out.println("------ MENU ------");
        System.out.println("1. Programs for User");
        System.out.println("2. Projects for User");
        System.out.println("3. Pending Tasks for User");
        System.out.println("4. Pending Tasks for User in Program");
        System.out.println("5. Pending Tasks for Project");
        System.out.println("6. Program for Project");
        System.out.println("0. Exit");
    }

    public static void handleChoice(DataStore data, Scanner sc){
        while(true) {
            showMenu();

            System.out.println("Enter Choice: ");
            int choice=Integer.parseInt(sc.nextLine());

            if (choice == 0) {
                System.out.println("Exit");
                break;
            }

            switch (choice) {
                case 1:
                    Set<String> userId1=HelperClass.GetAllUserId(data);
                    System.out.println("Enter User ID: ");
                    System.out.println(HelperClass.GetAllUserId(data));
                    String user1 = sc.nextLine();
                    if(!userId1.contains(user1)) {
                        System.out.println("Error: User ID not found.");
                        break;
                    }
                    System.out.println(TaskService.getProgramsForUser(data, user1));
                    break;

                case 2:
                    Set<String> userId2=HelperClass.GetAllUserId(data);
                    System.out.println("Enter User ID: ");
                    System.out.println(HelperClass.GetAllUserId(data));
                    String user2 = sc.nextLine();
                    if(!userId2.contains(user2)) {
                        System.out.println("Error: User ID not found.");
                        break;
                    }
                    System.out.println(TaskService.getProjectsForUser(data, user2));
                    break;

                case 3:
                    Set<String> userId3=HelperClass.GetAllUserId(data);
                    System.out.println("Enter User ID: ");
                    System.out.println(HelperClass.GetAllUserId(data));
                    String user3 = sc.nextLine();
                    if(!userId3.contains(user3)) {
                        System.out.println("Error: User ID not found.");
                        break;
                    }
                    System.out.println(TaskService.getPendingTasksForUser(data, user3));
                    break;

                case 4:
                    Set<String> userId4=HelperClass.GetAllUserId(data);
                    Set<String> programName=HelperClass.GetAllProgramName(data);
                    System.out.println("Enter User ID: ");
                    System.out.println(HelperClass.GetAllUserId(data));
                    String user4 = sc.nextLine();
                    if(!userId4.contains(user4)) {
                        System.out.println("Error: User ID not found.");
                        break;
                    }
                    System.out.println("Enter Program Name: ");
                    System.out.println(HelperClass.GetAllProgramName(data));
                    String program = sc.nextLine();
                    if(!programName.contains(program)) {
                        System.out.println("Error: Program not found.");
                        break;
                    }
                    System.out.println(TaskService.getPendingTasksForUserInProgram(data, user4, program));
                    break;

                case 5:
                    Set<String> projectId1=HelperClass.GetAllProjectId(data);
                    System.out.println("Enter Project ID: ");
                    System.out.println(HelperClass.GetAllProjectId(data));
                    String project1 = sc.nextLine();
                    if(!projectId1.contains(project1)) {
                        System.out.println("Error: Project Id not found.");
                        break;
                    }
                    System.out.println(TaskService.getPendingTasksForProject(data, project1));
                    break;

                case 6:
                    Set<String> projectId2=HelperClass.GetAllProjectId(data);
                    System.out.println("Enter Project ID: ");
                    System.out.println(HelperClass.GetAllProjectId(data));
                    String project2 = sc.nextLine();
                    if(!projectId2.contains(project2)) {
                        System.out.println("Error: Project Id not found.");
                        break;
                    }
                    System.out.println(TaskService.getProgramForProject(data, project2));
                    break;

                default:
                    System.out.println("Invalic choice");
            }
        }
    }

}
