package Lamdas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Employee {
    String name;
    String technology;
    double salary;

    public Employee(String name, String technology, double salary) {
        this.name = name;
        this.technology = technology;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getTechnology() {
        return technology;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTechnology(String technology) {
        this.technology = technology;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Map<String, Double> method2(List<Employee> list) {
        Map<String, List<Employee>> temp = new HashMap<>();
        for(Employee e:list) {
            temp.putIfAbsent(e.getTechnology(), new ArrayList<>());
            temp.get(e.getTechnology()).add(e);
        }

        Map<String, Double> map = new HashMap<>();
        for(Map.Entry<String, List<Employee>> entry : temp.entrySet()) {
            double maxSalary = 0;
            for(Employee e2 : entry.getValue()) {
                maxSalary = Double.max(maxSalary, e2.getSalary());
            }
            map.put(entry.getKey(), maxSalary);
        }
        return map;

    }

    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee("Binita", "Java", 8000));
        list.add(new Employee("Gurkirat", "React", 10000));
        list.add(new Employee("Prashanth", "FullStack", 15000));
        list.add(new Employee("Teja", "Salesforce", 20000));
        list.add(new Employee("Anish", "Python", 12000));

        Employee emp = new Employee("", "", 0); //Dummy method to call method 2

        Map <String, Double> result = emp.method2(list);

        for (Map.Entry <String, Double> entry : result.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
