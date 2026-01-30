package com.sudentmgnmt.service;
import com.sudentmgnmt.model.Student;
import com.sudentmgnmt.exception.*;
import java.util.*;

public class StudentService {

    private Map<Integer, Student> students = new HashMap<>();

    public void addStudent(Student s){
        if(students.containsKey(s.getId())){
            throw new StudentAlreadyExistsException("Student already exists");
        }
        else{
            students.put(s.getId(),s);
        }
    }

    public Student getStudent(int id){
        if (students.containsKey(id))
            return students.get(id);

        else{
            throw new StudentNotFoundException("Student not found!!");
        }
    }

    public void removeStudent(int id) {
        if (students.containsKey(id)) {
            students.remove(id);
        }
        else{
            throw new StudentNotFoundException("Student not found!!");
        }
    }
    public void updateStudent(Student s) {
        if (students.containsKey(s.getId())) {
            students.put(s.getId(), s);
        } else {
            throw new StudentNotFoundException("Student not found!!");
        }
    }

    public void displayStudents(){
        System.out.println("Student List:"+ students);
    }

    public List<Student> getStudentsSortedByMarks(){
        List<Student> sortedList = new ArrayList<>(students.values());
        sortedList.sort(Comparator.comparingInt(Student::getMarks));  // for ascending order
        //sortedList.sort(Comparator.comparingInt(Student::getMarks).reversed());
        //for Descending Order
        return sortedList;
    }

    public List<Student> getStudentsSortedByName(){
        List<Student> sortedList = new ArrayList<>(students.values());
        sortedList.sort(Comparator.comparing(Student::getName));
        return sortedList;
    }
}
