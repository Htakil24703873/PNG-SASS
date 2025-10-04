package pngedu.model;

import java.util.ArrayList;
import java.util.List;

public class Lecturer extends Person {

    private String lecturerId;
    private String department;

    public Lecturer(String id, String name, int age, String gender, String lecturerId, String department) {
        super(id, name, age, gender);
        this.lecturerId = lecturerId;
        this.department = department;
    }

    public String getLecturerId() {
        return lecturerId;
    }

    public void setLecturerId(String lecturerId) {
        this.lecturerId = lecturerId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department != null && !department.isEmpty()) {
            this.department = department;
        }
    }

    @Override
    public String toString() {
        return getName() + " (" + department + ")";
    }
}

