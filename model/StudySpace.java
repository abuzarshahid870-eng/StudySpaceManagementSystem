package model;

public abstract class StudySpace {
    private String spaceId;
    private String name;
    private int    capacity;
    private boolean available;
    private String location;

    public StudySpace(String spaceId, String name, int capacity, String location) {
        this.spaceId   = spaceId;
        this.name      = name;
        this.capacity  = capacity;
        this.location  = location;
        this.available = true;
    }

    public abstract String getSpaceType();

    public String  getSpaceId()   { return spaceId; }
    public String  getName()      { return name; }
    public int     getCapacity()  { return capacity; }
    public boolean isAvailable()  { return available; }
    public String  getLocation()  { return location; }
    public void    setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "[" + getSpaceType() + "] " + name +
               " | ID: "        + spaceId   +
               " | Cap: "       + capacity  +
               " | Location: "  + location  +
               " | Available: " + available;
    }
}
