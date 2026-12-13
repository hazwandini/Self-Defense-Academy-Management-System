package system.structure;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import system.util.CRUD;
import system.util.FileMenu;

public class UserLoad extends User {

    public UserLoad(String userID, String password, String name,String email,String phone, LocalDate dob,String gender, LocalDate dateJoined ){
        super(userID, password, name, email, phone, dob, gender, dateJoined);
    }
    public UserLoad(){};

    @Override 
    public String[] toFileRow(){
        return new String[]{getId(), getPassword(),getRole(), getName(), getEmail(), getPhone(), getDob().toString(), getGender(), getDateJoined().toString()};
    }
    @Override 
    public String getRole() {
        return null;
    }
    public static List<AdminAccount> loadAdmin() throws IllegalArgumentException{
        
        File file = new File("data",FileMenu.ADMIN); 
        List<String[]> read = CRUD.readFile(file); 
        List<AdminAccount> vals = new ArrayList<>(); 
        try{
            for (int x = 1; x < read.size(); x++){
                String[] row = read.get(x);
                // check the row, if it has N/A or not correct length, it will skip to next row, instead of break
                if (row.length < 9 || row[1].equalsIgnoreCase(FileMenu.EMPTY_DOMAIN)) {
                    continue;
                }try{
                      vals.add(AdminAccount.fromRow(row));
                    } catch(DateTimeParseException e){
                        System.out.println("Invalid administrator row: " + row[0]);
                    }
            }       
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, administrator");
        } catch (NullPointerException e){
            System.out.println("There is Null value, administrator");
        }
        
        return vals;
    }

    public static List<StaffAccount> loadManager(){
        
        File file = new File("data",FileMenu.MANAGER); 
        List<String[]> read = CRUD.readFile(file); 
        List<StaffAccount> vals = new ArrayList<>(); 
        try{
            for (int x = 1; x < read.size(); x++){
                String[] row = read.get(x);
                // check the row, if it has N/A or not correct length, it will skip to next row, instead of break
                if (row.length < 9 || row[1].equalsIgnoreCase(FileMenu.EMPTY_DOMAIN)) {
                    continue;
                }try{
                      vals.add(StaffAccount.fromRow(row));
                    } catch(DateTimeParseException e){
                        System.out.println("Invalid manager row: " + row[0]);
                    }
            }       
        } catch(DateTimeParseException e){
            System.out.println("Invalid parsing the time format, Manager");
        } catch (NullPointerException e){
            System.out.println("There is Null value, Manager");
        }
        
        return vals;
    }

}
