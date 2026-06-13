package service;

import exception.SpaceNotFoundException;
import model.StudySpace;
import repository.SpaceRepository;
import java.util.List;

public class SpaceService {
    private final SpaceRepository repo;

    public SpaceService(SpaceRepository repo) { this.repo = repo; }

    public void addSpace(StudySpace space) {
        repo.save(space);
        System.out.println("Space added: " + space.getName());
    }

    public StudySpace getSpace(String spaceId) {
        return repo.findById(spaceId)
                   .orElseThrow(() -> new SpaceNotFoundException(spaceId));
    }

    public List<StudySpace> getAllSpaces()       { return repo.findAll(); }
    public List<StudySpace> getAvailableSpaces() { return repo.findAvailable(); }

    public void removeSpace(String spaceId) {
        repo.findById(spaceId).orElseThrow(() -> new SpaceNotFoundException(spaceId));
        repo.delete(spaceId);
        System.out.println("Space removed: " + spaceId);
    }

    public void displayAllSpaces() {
        List<StudySpace> all = repo.findAll();
        if (all.isEmpty()) { System.out.println("No spaces registered."); return; }
        System.out.println("\n===== All Study Spaces =====");
        all.forEach(s -> System.out.println("  " + s));
    }
}
