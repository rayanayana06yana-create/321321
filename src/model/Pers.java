package model;

public abstract class Pers {
    protected int id;
    protected String name;

    public Pers(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract void dispInfo();

    public int getId() { return id; }
    public String getName() { return name; }
}