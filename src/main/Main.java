package main;

import model.*;
import service.*;
import exception.*;
import thread.*;
import util.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmplServ es = new EmplServ();
        new AutoSaveTh(es).start();

        while(true) {
            System.out.println("\n1.Add Empl 2.Add Score 3.Show All 4.Top 5.Avg 6.Save 0.Exit");
            int c = sc.nextInt(); sc.nextLine();

            try {
                switch(c) {
                    case 1:
                        System.out.print("Name: "); String n=sc.nextLine();
                        System.out.print("Dept(IT,HR,SALES,MKT): "); Dept d=Dept.valueOf(sc.nextLine().toUpperCase());
                        System.out.print("Sal: "); double s=sc.nextDouble(); sc.nextLine();
                        es.addEmpl(n,d,s);
                        break;
                    case 2:
                        System.out.print("ID: "); int id=sc.nextInt();
                        System.out.print("Score: "); int scv=sc.nextInt(); sc.nextLine();
                        es.addScore(id,scv);
                        break;
                    case 3: es.showAll(); break;
                    case 4: es.showTop(); break;
                    case 5: System.out.println("Avg Perf: "+es.avgPerf()); break;
                    case 6: FManager.save(es.getAll(),"empls.txt"); break;
                    case 0: System.exit(0);
                }
            } catch(BadInputEx|IllegalArgumentException e){ System.out.println("Error:"+e.getMessage()); }
        }
    }
}