import java.util.*;

public class FileInput {

    public static BuildFile build(Scanner sc){

        List<Program> programs=new ArrayList<>();

        System.out.println("Enter the number of Programs");

        int progCount=Integer.parseInt(sc.nextLine());

        for(int i=0;i<progCount;i++){
            Program program=new Program();

            System.out.println("Enter the Program id: ");
            program.program_id=sc.nextLine();

            System.out.println("Enter the Program Name: ");
            program.program_name=sc.nextLine();

            program.projects=new ArrayList<>();
            System.out.println("Enter the number of Projects: ");

            int projectCount=Integer.parseInt(sc.nextLine());

            for(int j=0;j<projectCount;j++){
                Project project=new Project();
                project.users=new ArrayList<>();
                project.tasks=new ArrayList<>();

                System.out.println("Enter Project id: ");
                project.project_id=sc.nextLine();

                System.out.println("Enter the Project Name: ");
                project.project_name=sc.nextLine();

                System.out.println("Enter the Number of Users: ");
                int userCount=Integer.parseInt(sc.nextLine());

                for(int k=0;k<userCount;k++){
                    User user=new User();

                    System.out.println("Enter User id: ");
                    user.user_id=sc.nextLine();

                    System.out.println("Enter User Name: ");
                    user.user_name=sc.nextLine();

                    project.users.add(user);
                }

                System.out.println("Enter the number of Tasks: ");
                int taskCount=Integer.parseInt(sc.nextLine());

                for(int l=0;l<taskCount;l++)
                {
                    Task task=new Task();
                    System.out.println("Enter Task id: ");
                    task.task_id=sc.nextLine();

                    System.out.println("Enter the Task name: ");
                    task.task_name=sc.nextLine();

                    System.out.println("Enter the Owner id: ");
                    task.owner_id=sc.nextLine();

                    System.out.println("Enetr the Status(pending/completed): ");
                    task.task_status=sc.nextLine();

                    project.tasks.add(task);
                }
                program.projects.add(project);
            }
            programs.add(program);
        }

        DataStore sampleData=new DataStore();
        sampleData.programs=programs;

        System.out.println("Enter File name: ");
        String fileName=sc.nextLine();
        if(!fileName.endsWith(".json")){
            fileName=fileName+".json";
        }

        return new BuildFile(fileName,sampleData);

    }
}
