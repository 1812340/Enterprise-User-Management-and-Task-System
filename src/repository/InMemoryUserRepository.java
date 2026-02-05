package repository;

import core.UserRecord;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUserRepository implements UserRepository {

    private final Map<Integer, UserRecord> storage = new ConcurrentHashMap<>();

    @Override
    public void save(UserRecord user) {
        storage.put(user.id(), user);
    }

    @Override
    public Optional<UserRecord> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<UserRecord> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(int id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(int id) {
        return storage.containsKey(id);
    }
}
