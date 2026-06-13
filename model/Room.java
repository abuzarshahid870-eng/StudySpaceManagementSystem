package model;

public class Room extends StudySpace {
    public enum RoomType { INDIVIDUAL, GROUP, COMPUTER_LAB, SILENT_ZONE }

    private RoomType roomType;
    private boolean  hasProjector;
    private boolean  hasWhiteboard;

    public Room(String spaceId, String name, int capacity,
                String location, RoomType roomType,
                boolean hasProjector, boolean hasWhiteboard) {
        super(spaceId, name, capacity, location);
        this.roomType      = roomType;
        this.hasProjector  = hasProjector;
        this.hasWhiteboard = hasWhiteboard;
    }

    @Override
    public String getSpaceType() { return "Room - " + roomType; }

    public RoomType getRoomType()   { return roomType; }
    public boolean  hasProjector()  { return hasProjector; }
    public boolean  hasWhiteboard() { return hasWhiteboard; }

    @Override
    public String toString() {
        return super.toString() +
               " | Projector: "  + hasProjector +
               " | Whiteboard: " + hasWhiteboard;
    }
}
