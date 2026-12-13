package system.attendance_office;

import system.instructor.MAClass;
import system.instructor.ScheStats;
import system.instructor.Schedule;
import system.structure.AttendanceOfficer;
import system.structure.StudentAccount;
import system.util.*;
//import system.structure.AttendanceOfficer;
//import system.structure.Student;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;


public class ManageAttendance {
    private String atdOffID;
    private List<Schedule> scheList ;
    private List<Attendance> atdList ;
    public ManageAttendance(String atdOffID){
        this.atdOffID = atdOffID;
        scheList = Schedule.loadSchedule();
        atdList =  Attendance.loadAtd();
    }
    
    public List<Attendance> getAtd(){
        return atdList;
    }
    
    public void setAtd(List<Attendance> atd){
        this.atdList = atd;
    }
    
    // This one for generateing new Attendance
   
    public List<Schedule> dispNeedtoMarkSche(){
        List<Schedule> fs =new ArrayList<>();
        for(Schedule s : scheList){
            if(s.getStatus() != ScheStats.COMPLETED){
                continue;
            }
            
            if(!isAtdExist(s.getID(), atdList)){
                fs.add(s);
            }
        }
        Schedule.sortScheDateTime(fs);
        return fs;
    }
    
    //past schedule means it has been marked
    public List<Schedule> dispMarkedSche(){
        List<Schedule> ps = new ArrayList<>();
        for(Schedule s : scheList){
            if(s.getStatus() != ScheStats.COMPLETED){
                continue;
            }

            if(isAtdExist(s.getID(),atdList)){
                ps.add(s);
            }
        }
        Schedule.sortScheDateTime(ps);       
        return ps;
    }
    
    public List<Schedule> searchSchedule(String key, String cat, List<Schedule> sche){
        
         List<Schedule> filtered = new ArrayList<>();

            if(key.isEmpty()){
                return sche;
            }

            for(Schedule a : sche){
                String x = "";
                switch(cat){
                    case "Instructor" -> x = a.getClassID().getInstructor().getName();
                    case "Discipline" -> x = a.getClassID().getDiscipline();
                    case "Grade" -> x = a.getClassID().getGrade();
                    case "Class Name" -> x = a.getClassID().getClassName();
                    case "Class ID" -> x = a.getClassID().getID();
                    case "Schedule ID" -> x = a.getID();
                }

                if (x.trim().toLowerCase().contains(key.trim().toLowerCase())){
                    filtered.add(a);
                }
            }
            
            Schedule.sortScheDateTime(sche);
            return filtered;
    }
    
    // ================================ FILTER ============================================================
    
        public List<Schedule> filterDate(List<Schedule> list, LocalDate sd){
            List<Schedule> filtered = new ArrayList<>();

            for(Schedule a : list){

                if(a.getDate().isEqual(sd)){
                    filtered.add(a);
                }
            }
            return filtered;
        }
        
               public List<Schedule> filterALScheAtdRate(List<Schedule> list,List<Attendance> aL, double rate){
            List<Schedule> sche = new ArrayList<>();
            for(Schedule s : list){
                AtdReport ar = new AtdReport();
                ar = ar.calcAttendance(Attendance.getScheduleAttendance(aL,s.getID())); 
                if(ar.ScheAttRate() >= rate ){
                    sche.add(s);
                }
            }
            return sche;
        }
    public List<Schedule> filterAMScheAtdRate(List<Schedule> list,List<Attendance> aL, double rate){
            List<Schedule> sche = new ArrayList<>();
            for(Schedule s : list){
                AtdReport ar = new AtdReport();
                ar = ar.calcAttendance(Attendance.getScheduleAttendance(aL,s.getID())); 
                if(ar.ScheAttRate() <= rate ){
                    sche.add(s);
                }
            }
            return sche;
        }
    
    // ================================ FILTER STUDENT============================================================
    public List<StudentAccount> filterALStudent(List<StudentAccount> list, List<Attendance> aL, double rate){
        List<StudentAccount> stud = new ArrayList<>();
        for(StudentAccount s : list){
            AtdReport ar = new AtdReport();
            ar = ar.calcAttendance(Attendance.getStudentAttendance(aL, s.getId()));
            if(ar.StudentAttRate() >= rate ){
                stud.add(s);
            }
        }
        return stud;
    }
    
    public List<StudentAccount> filterAMStudent(List<StudentAccount> list, List<Attendance> aL, double rate){
        List<StudentAccount> stud = new ArrayList<>();
        for(StudentAccount s : list){
            AtdReport ar = new AtdReport();
            ar = ar.calcAttendance(Attendance.getStudentAttendance(aL, s.getId()));
            if(ar.StudentAttRate() <= rate ){
                stud.add(s);
            }
        }
        return stud;
    }
    
    public List<StudentAccount> searchStudent(String key, String cat, List<StudentAccount> list){
        List<StudentAccount> filtered = new ArrayList<>();

            if(key.isEmpty()){
                return list;
            }

            for(StudentAccount s : list){
                String x = "";
                switch(cat.trim()){
                    case "Student Name" -> x = s.getName();
                    case "Student ID" -> x = s.getId();
                    case "Speciality" -> x = s.getSpecialty();
                    case "Grade" -> x = s.getGrade();
                    case"Email" -> x= s.getEmail();
                }

                if (x.trim().toLowerCase().contains(key.trim().toLowerCase())){
                    filtered.add(s);
                }
            }
            return filtered;
    }
    
    public List<Attendance> searchStudentAtd(String key, String cat, List<Attendance> list){
        List<Attendance> filtered = new ArrayList<>();
        
         if(key.isEmpty()){
                return list;
            }

            for(Attendance s : list){
                String x = "";
                switch(cat.trim()){
                    case "Student Name" -> x = s.getStudent().getName();
                    case "Student ID" -> x = s.getStudent().getId();
                }

                if (x.trim().toLowerCase().contains(key.trim().toLowerCase())){
                    filtered.add(s);
                }
            }
            return filtered;
    
    }
    
    //This must be perform in JToggleButton present,late, and absent (Put them in a groupButton)... can also be used to both update and add the attendance
    //or perhaps.. this att is already updaeted one...
    // IT WORKSS KYHHHH
    public boolean markAttendance(Attendance att){
        String dateTime = att.getDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")); //put it inside the markAtd.
        String[] x = {att.getSchedule().getID(), att.getStudent().getId(), att.getStatus().toString(), dateTime, att.getAtdOff().getId()};
        
        try {
            CRUD.updateRecord("Attendance Officers", new File("data",FileMenu.ATTENDANCE), x);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    //will add each =
    public boolean generateAtd(String scheID){
        
        List<String[]> atds = new ArrayList<>();
        
        //since Update and mark shares the same ui, then if it existed it will be considered marked attendance and u allowed to update
        if(isAtdExist(scheID, atdList)){
            return true;
        }
        List<String> student = new ArrayList<>();
        
        for(Booking b : Booking.loadBooking()){
            if(!b.getScheID().equals(scheID)){
                continue;
            }
            if(!b.getStatus().equalsIgnoreCase("CONFIRMED") && !b.getStatus().equalsIgnoreCase("Completed")){
                continue;
            }
            
            for(Schedule s: scheList){
                if(!scheID.equals(s.getID())){
                    continue;
                }
                
                //prevents dup 
                if(!student.contains(b.getStudent())){
                    //uhh I think better to use string cuz I only wanna add the value...
                    String[] x = {s.getID(), b.getStudent(), AttendStats.ABSENT.toString(),
                        LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), atdOffID };
                    atds.add(x);
                    student.add(b.getStudent());
                }
            }
        }
        
        if(!atds.isEmpty()){
            
            for(String[] a: atds){
                CRUD.addRecord("Attendance Officers", new File("data",FileMenu.ATTENDANCE), a);
            }
            return true;
        }
        System.out.println("Return false");
        return  false;
    }
    
    //attendance exist for that schedule
    public boolean isAtdExist(String scheID, List<Attendance> atdList){
        for(Attendance a: atdList){
            if(a.getSchedule().getID().equals(scheID)){
                return true;
            }
        }
        return false;
    }


}