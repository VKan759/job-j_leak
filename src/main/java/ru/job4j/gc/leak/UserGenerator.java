package ru.job4j.gc.leak;

import ru.job4j.gc.leak.models.User;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.StringJoiner;

public class UserGenerator implements Generate {

    public static final String PATH_NAMES = "files/names.txt";
    public static final String PATH_SURNAMES = "files/surnames.txt";
    public static final String PATH_PATRONS = "files/patr.txt";

    public static final int NEW_USERS = 1000;
    private final List<User> users = new ArrayList<>();
    private final Random random;
    private final List<String> names;
    private final List<String> surnames;
    private final List<String> patrons;

    public UserGenerator(Random random) {
        this.random = random;
        try {
            names = read(PATH_NAMES);
            surnames = read(PATH_SURNAMES);
            patrons = read(PATH_PATRONS);
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }


    @Override
    public void generate() {
        users.clear();
        String separator = " ";
        for (int i = 0; i < NEW_USERS; i++) {
            StringJoiner joiner = new StringJoiner(separator).add(
                            surnames.get(random.nextInt(surnames.size())))
                    .add(names.get(random.nextInt(names.size())))
                    .add(patrons.get(random.nextInt(patrons.size())));
            var user = new User();
            user.setName(joiner.toString());
            users.add(user);
        }
    }

    public User randomUser() {
        return users.get(random.nextInt(users.size()));
    }
}