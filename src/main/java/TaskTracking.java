import java.io.FileNotFoundException;
import java.util.*;

public class TaskTracking {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        BuildFile result=FileInput.build(sc);
//
//        FileHandler.writeFile(result.fileName,result.data);

        System.out.println("Enter file name to read: ");
        String fileNameToRead=sc.nextLine();

        if(!fileNameToRead.endsWith(".json")){
            fileNameToRead=fileNameToRead+".json";
        }

        DataStore data=FileHandler.readFile(fileNameToRead);

        DisplayService.handleChoice(data,sc);
        sc.close();


    }
}
