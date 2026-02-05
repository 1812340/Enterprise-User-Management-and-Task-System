package repository;

import core.UserRecord;
import java.util.List;
import java.util.Optional;

public interface UserRepository {

    void save(UserRecord user);

    Optional<UserRecord> findById(int id);

    List<UserRecord> findAll();

    void deleteById(int id);

    boolean existsById(int id);
}
