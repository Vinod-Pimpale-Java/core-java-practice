package com.CollectionsFrameWork.List.ArrayList;
//ArrayListInArrayList is used to store objects (like Employee) inside an ArrayList
// so we can manage multiple records dynamically in memory.
import java.util.ArrayList;
import java.util.List;

public class ArrayListInArrayList {
    public List<Employee> getStudentList() {
        List<Employee> list = new ArrayList<Employee>();
        list.add(new Employee(101, "Raj", "Gaikwad", "Mumbai"));
        list.add(new Employee(101, "Piyush", "Gaikwad", "Pune"));
        list.add(new Employee(101, "Gayatri", "Dalu", "Amaravati"));
        list.add(new Employee(101, "Supriya", "Shinde", "Moshi"));
        return list;

    }

    public static void main(String[] args) {
        ArrayListInArrayList al = new ArrayListInArrayList();
        System.out.println(al.getStudentList());

    }
}
