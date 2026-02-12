import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.*;
import java.util.Scanner;

public class FileHandler {
    private static final Gson gson=new GsonBuilder().setPrettyPrinting().create();

    public static void writeFile(String fileName,Object data){

        File file=new File(fileName);
        if(file.exists()){
            System.out.println("File already exist. Do you want to Overwrite this file ? (yes/no)");
            Scanner sc=new Scanner(System.in);
            String choice=sc.nextLine();

            if(!choice.equalsIgnoreCase("yes")){
                System.out.println("File not overwritten.");
                return;
            }
        }

        try(FileWriter writer=new FileWriter(fileName)){
            gson.toJson(data,writer);
            System.out.println("File created "+fileName);
        } catch (IOException e){
            System.out.println("Error while creating file");
        }
    }

    public static DataStore readFile(String fileName){
        try(FileReader reader=new FileReader(fileName)) {
            DataStore data= gson.fromJson(reader,DataStore.class);
            if(data==null){
                System.out.println("File do not exist");
            }
            return data;
        }
        catch (FileNotFoundException e){
            System.out.println("File not Found");
            return null;
        }
        catch (IOException e){
            System.out.println("Error reading file");
            return null;
        }
    }
}

