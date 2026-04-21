package util;

import model.Empl;
import java.io.*;
import java.util.List;

public class FManager {
    public static void save(List<Empl> e, String fn) {
        try(BufferedWriter w = new BufferedWriter(new FileWriter(fn))) {
            for (Empl emp : e) {
                w.write(emp.getId() + "," + emp.getName() + "," + emp.getDept() + "," + emp.getSal() + "," + emp.avgSc());
                w.newLine();
            }
            System.out.println("Saved to " + fn);
        } catch(IOException ex) { ex.printStackTrace(); }
    }
}