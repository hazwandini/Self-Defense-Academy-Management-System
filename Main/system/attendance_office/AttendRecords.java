package system.attendance_office;

import system.util.*;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import system.instructor.Schedule;


 public class AttendRecords {
        private LocalDate scheDate;
        private String className;
        private String discipline;
        private String instructor;
        private String student;
        private AttendStats status;
        private String scheTime;
        private String grade;
        private String attendOff;
        private LocalDateTime dT;
        private String classID;
        
        public AttendRecords(){};

        public AttendRecords(String classID,String className, String inst, String disc, String grade, String stu,
                AttendStats stat, LocalDate scheDate, String scheTime, String attendOff, LocalDateTime dT){
            this.scheDate = scheDate;
            this.classID = classID;
            this.scheTime = scheTime;
            this.grade = grade;
            this.attendOff = attendOff;
            this.className=className;
            this.discipline = disc;
            this.instructor=inst;
            this.student=stu;
            this.status =stat;
            this.dT = dT;
            
        }

        public String getClassName(){return className;}
        public String getInst(){return instructor;}
        public String getClassID(){return classID;}
        public String getDisc(){return discipline;}

        public String getGrade(){return grade;}

        public String getStu(){return student;}

        public AttendStats getStat(){return status;}

        public LocalDate getScheDate(){return scheDate;}

        public String getScheTime(){return scheTime;}

        public String getAttendOff(){return attendOff;}
        public LocalDateTime getDT(){return dT;}



        public List<AttendRecords> displayRecords(List<Attendance> atds){

            List<AttendRecords> records = new ArrayList<>();

            //since the concept of being recorded only the that has been marked.. but because the attendance can exist before the class st
            for (Attendance ar : atds){
                records.add(new AttendRecords(ar.getSchedule().getClassID().getID(),
                        ar.getSchedule().getClassID().getClassName(), ar.getSchedule().getClassID().getInstructor().getName(),
                        ar.getSchedule().getClassID().getDiscipline(), ar.getSchedule().getClassID().getGrade(),
                        ar.getStudent().getName(), ar.getStatus(), ar.getSchedule().getDate(),
                        ar.getSchedule().getStartTime()+"-"+ar.getSchedule().getEndTime(),
                        ar.getAtdOff().getName(), ar.getDateTime()));
            }
            records.sort(Comparator.comparing(AttendRecords::getDT).reversed());
            return records;
        }
        //maybe can remove recordList and put it inside the parameter?
        public List<AttendRecords> searchRecords(String keyword, String cat, List<AttendRecords> recordList){
            
            List<AttendRecords> filtered = new ArrayList<>();

            if(keyword.isEmpty()){
                System.out.println("test");
                return recordList;
            }
            for(AttendRecords a : recordList){
                String x = "";
                switch(cat){
                    case "Student" -> x = a.getStu();
                    case "Instructor" -> x = a.getInst();
                    case "Discipline" -> x = a.getDisc();
                    case "Grade" -> x = a.getGrade();
                    case "Status" -> x = a.getStat().toString();
                    case "Marked by" -> x = a.getAttendOff();
                    case "Class Name" -> x = a.getClassName();
                    case "Class ID" -> x = a.getClassID();
                }

                if (x.trim().toLowerCase().contains(keyword.trim().toLowerCase())){
                    filtered.add(a);
                }
            }
            return filtered;
        }

        public List<AttendRecords> filterDate(List<AttendRecords> recordList, LocalDate sd, LocalDate ed){
            List<AttendRecords> filtered = new ArrayList<>();

            for(AttendRecords a : recordList){

                if(!a.getScheDate().isBefore(sd) && !a.getScheDate().isAfter(ed)){
                    filtered.add(a);
                }
            }
            return filtered;
        }

    }
