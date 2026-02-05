package service;

import core.UserRecord;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface UserService {
    CompletableFuture<Void> addUser(UserRecord user);  // <- must be CompletableFuture<Void>
    CompletableFuture<UserRecord> getUser(int id);
    CompletableFuture<Void> deleteUser(int id);
    CompletableFuture<List<UserRecord>> listUsers();
}

