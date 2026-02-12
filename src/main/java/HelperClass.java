import java.util.HashSet;
import java.util.Set;

public class HelperClass {
    public static Set<String> GetAllUserId(DataStore data){
        Set<String> UserId=new HashSet<>();

        for(Program p : data.programs){
            for(Project pr : p.projects){
                for(User u : pr.users){
                    UserId.add(u.user_id);
                }
            }
        }
        return UserId;
    }
    public static Set<String> GetAllProgramName(DataStore data){
        Set<String> ProgramName=new HashSet<>();

        for(Program p: data.programs){
            ProgramName.add(p.program_name);
        }
        return ProgramName;
    }
    public static Set<String> GetAllProjectId(DataStore data){
        Set<String> ProjectId=new HashSet<>();

        for(Program p: data.programs){
            for(Project pr : p.projects){
                ProjectId.add(pr.project_id);
            }
        }
        return ProjectId;
    }

}
