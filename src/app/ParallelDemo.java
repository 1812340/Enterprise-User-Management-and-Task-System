package app;

import core.AdminRole;
import core.UserRecord;
import repository.InMemoryUserRepository;
import service.UserService;
import service.UserServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ParallelDemo {

    public static void main(String[] args) {

        UserService service = new UserServiceImpl(new InMemoryUserRepository());

        List<CompletableFuture<Void>> tasks = new ArrayList<>();

        // simulate 100 parallel users
        for (int i = 1; i <= 100; i++) {
            int id = i;
            tasks.add(
                    service.addUser(
                            new UserRecord(
                                    id,
                                    "User-" + id,
                                    "user" + id + "@mail.com",
                                    new AdminRole("IT")
                            )
                    )
            );
        }

        // wait for all tasks
        CompletableFuture.allOf(tasks.toArray(new CompletableFuture[0])).join();

        System.out.println("✅ All users added in parallel using virtual threads!");
    }
}
