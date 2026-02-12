import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TaskService {
    public static List<String> getProgramsForUser(DataStore data,String userId){
        Set<String> result=new HashSet<>();

        for(Program p: data.programs){
            for(Project pr: p.projects){
                for(User u:pr.users){
                    if(u.user_id.equals(userId)){
                        result.add(p.program_name);
                        break;
                    }
                }
            }
        }
        return new ArrayList<>(result);
    }
    public static List<String> getProjectsForUser(DataStore data,String userId){
        Set<String> result=new HashSet<>();

        for(Program p : data.programs){
            for(Project pr : p.projects){
                for(User u : pr.users){
                    if(userId.equals(u.user_id)){
                        result.add(pr.project_name);
                    }
                }
            }
        }
        return  new ArrayList<>(result);
    }
    public static int getPendingTasksForUser(DataStore data,String userId){
        int count=0;

        for(Program p : data.programs){
            for(Project pr : p.projects){
                for(Task t : pr.tasks){
                    if(userId.equals(t.owner_id) && t.task_status.equalsIgnoreCase("pending")){
                        count++;
                    }
                }
            }
        }
        return count;
    }
    public static int getPendingTasksForUserInProgram(DataStore data,String userId,String programName){
        int count=0;

        for(Program p : data.programs){
            if(p.program_name.equals(programName)){
                for(Project pr : p.projects){
                    for(Task t : pr.tasks){
                        if(userId.equals(t.owner_id) && t.task_status.equalsIgnoreCase("pending")){
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
    public static int getPendingTasksForProject(DataStore data,String projectId){
        int count=0;

        for(Program p : data.programs){
            for(Project pr : p.projects){
                if(projectId.equals(pr.project_id)){
                    for(Task t : pr.tasks){
                        if(t.task_status.equalsIgnoreCase("pending")){
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
    public static String getProgramForProject(DataStore data,String projectId){
        for(Program p : data.programs){
            for(Project pr : p.projects){
                if(projectId.equals(pr.project_id)){
                   return p.program_name;
                }
            }
        }
        return "Project not found";
    }
}
