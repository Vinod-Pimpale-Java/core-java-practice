package com.CollectionsFrameWork.Set.TreeSet;

public class Employee {
    public void addOperation() {
        System.out.println("This is Addition");
    }
    public void editOperation() {
        System.out.println("This is edit");
    }
    public void deleteOPeration() {
        System.out.println("This is delete");
    }
    private void removeOperation() {
        System.out.println(" this is remove Operation");
    }
    public void getEmployeeData() {
        addOperation();
        editOperation();
        deleteOPeration();
        removeOperation();// private can access within same class
    }
    public static void main(String[] args) {
        com.AccessSpecifiers.Employee emp = new com.AccessSpecifiers.Employee();
        emp.addOperation();
        emp.editOperation();
        emp.deleteOPeration();
        emp.removeOperation();
    }
}
