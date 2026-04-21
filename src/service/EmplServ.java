package service;

import model.*;
import exception.*;
import java.util.*;
import java.util.stream.Collectors;

public class EmplServ {
    private List<Empl> empls = new ArrayList<>();
    private int nxtId = 1;

    public void addEmpl(String n, Dept d, double s) {
        empls.add(new Empl(nxtId++, n, d, s));
    }

    public void addScore(int id, int sc) throws BadInputEx {
        Empl e = findEmpl(id);
        e.addSc(sc);
    }

    public Empl findEmpl(int id) throws BadInputEx {
        for (Empl e : empls) if (e.getId() == id) return e;
        throw new BadInputEx("ID not found");
    }

    public void showAll() { empls.forEach(Empl::dispInfo); }

    public void showTop() {
        if (empls.isEmpty()) { System.out.println("No empls"); return; }
        double mx = empls.stream().mapToDouble(Empl::avgSc).max().orElse(0);
        List<Empl> top = empls.stream().filter(e -> e.avgSc() == mx).collect(Collectors.toList());
        System.out.println("Top performers:");
        top.forEach(Empl::dispInfo);
    }

    public double avgPerf() {
        if (empls.isEmpty()) return 0;
        double sum = 0; for (Empl e : empls) sum += e.avgSc();
        return sum / empls.size();
    }

    public List<Empl> getAll() { return empls; }
}