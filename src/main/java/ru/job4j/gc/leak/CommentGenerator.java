package ru.job4j.gc.leak;

import ru.job4j.gc.leak.models.Comment;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.StringJoiner;

public class CommentGenerator implements Generate {

    private final List<Comment> comments = new ArrayList<>();
    private final UserGenerator userGenerator;
    private final Random random;
    private final List<String> phrases;

    public CommentGenerator(Random random, UserGenerator userGenerator) {
        this.userGenerator = userGenerator;
        this.random = random;
        try {
            phrases = read("files/phrases.txt");
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }


    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public void generate() {
        comments.clear();
        String separator = System.lineSeparator();

        for (int i = 0; i < 50; i++) {
            String text = new StringJoiner(separator)
                    .add(phrases.get(random.nextInt(phrases.size())))
                    .add(phrases.get(random.nextInt(phrases.size())))
                    .add(phrases.get(random.nextInt(phrases.size())))
                    .toString();
            var comment = new Comment();
            comment.setText(text);
            comment.setUser(userGenerator.randomUser());
            comments.add(comment);
        }
    }
}