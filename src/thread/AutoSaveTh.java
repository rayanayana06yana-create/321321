package thread;

import service.EmplServ;
import util.FManager;

public class AutoSaveTh extends Thread {
    private EmplServ es;

    public AutoSaveTh(EmplServ es) { this.es = es; }

    @Override
    public void run() {
        while(true) {
            FManager.save(es.getAll(), "autosave.txt");
            try { Thread.sleep(10000); } catch(InterruptedException e) { e.printStackTrace(); }
        }
    }
}