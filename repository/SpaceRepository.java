package repository;

import model.StudySpace;
import java.util.*;
import java.util.stream.Collectors;

public class SpaceRepository {
    private final Map<String, StudySpace> spaces = new HashMap<>();

    public void save(StudySpace space) {
        spaces.put(space.getSpaceId(), space);
    }

    public Optional<StudySpace> findById(String id) {
        return Optional.ofNullable(spaces.get(id));
    }

    public List<StudySpace> findAll() {
        return new ArrayList<>(spaces.values());
    }

    public List<StudySpace> findAvailable() {
        return spaces.values().stream()
                     .filter(StudySpace::isAvailable)
                     .collect(Collectors.toList());
    }

    public void delete(String id) { spaces.remove(id); }
}
