package service;

import core.UserRecord;
import exception.DuplicateUserException;
import repository.UserRepository;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static service.VirtualExecutor.EXECUTOR;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public CompletableFuture<Void> addUser(UserRecord user) {
        return CompletableFuture.runAsync(() -> {
            System.out.println("Thread: " + Thread.currentThread());
            if (userRepository.existsById(user.id())) {
                throw new DuplicateUserException("User exists with id: " + user.id());
            }
            userRepository.save(user);
        }, EXECUTOR);
    }

    @Override
    public CompletableFuture<UserRecord> getUser(int id) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Thread: " + Thread.currentThread());
            return userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found: " + id));
        }, EXECUTOR);
    }

    @Override
    public CompletableFuture<Void> deleteUser(int id) {
        return CompletableFuture.runAsync(() -> {
            System.out.println("Thread: " + Thread.currentThread());
            userRepository.deleteById(id);
        }, EXECUTOR);
    }

    @Override
    public CompletableFuture<List<UserRecord>> listUsers() {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Thread: " + Thread.currentThread());
            return userRepository.findAll();
        }, EXECUTOR);
    }
}
