package model;

import java.util.ArrayList;
import java.util.List;

public class Empl extends Pers {
    private Dept dept;
    private double sal;
    private List<Integer> scores;

    public Empl(int id, String name, Dept dept, double sal) {
        super(id, name);
        this.dept = dept;
        this.sal = sal;
        this.scores = new ArrayList<>();
    }

    public void addSc(int sc) { scores.add(sc); }

    public double avgSc() {
        if (scores.isEmpty()) return 0;
        int sum = 0;
        for (int s : scores) sum += s;
        return (double) sum / scores.size();
    }

    @Override
    public void dispInfo() {
        System.out.println("ID:" + id + " Name:" + name + " Dept:" + dept +
                " Sal:" + sal + " Avg:" + avgSc());
    }

    public Dept getDept() { return dept; }
    public double getSal() { return sal; }
}