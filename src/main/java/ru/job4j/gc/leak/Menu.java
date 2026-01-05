package ru.job4j.gc.leak;

import ru.job4j.gc.leak.models.Post;

import java.util.Random;
import java.util.Scanner;

public class Menu {


    public static void main(String[] args) {
        Random random = new Random();
        UserGenerator userGenerator = new UserGenerator(random);
        CommentGenerator commentGenerator = new CommentGenerator(random, userGenerator);
        Scanner scanner = new Scanner(System.in);
        PostStore postStore = new PostStore();
        Menu menu = new Menu();
        menu.start(menu, commentGenerator, scanner, userGenerator, postStore);
    }

    private void start(Menu menu, CommentGenerator commentGenerator, Scanner scanner, UserGenerator userGenerator, PostStore postStore) {
        boolean run = true;
        String textOfPost = "Введите текст";

        String menuText = """
                    Введите 1 для создание поста.
                    Введите 2, чтобы создать определенное количество постов.
                    Введите 3, чтобы показать все посты.
                    Введите 4, чтобы удалить все посты.
                    Введите любое другое число для выхода.
                """;

        while (run) {
            System.out.println(menuText);
            System.out.println("Выберите меню");
            int userChoice = Integer.parseInt(scanner.nextLine());
            System.out.println(userChoice);
            if (1 == userChoice) {
                System.out.println(textOfPost);
                String text = scanner.nextLine();
                userGenerator.generate();
                commentGenerator.generate();
                var post = new Post();
                post.setText(text);
                post.setComments(commentGenerator.getComments());
                var saved = postStore.add(post);
                System.out.println("Generate: " + saved.getId());
            } else if (2 == userChoice) {
                System.out.println(textOfPost);
                String text = scanner.nextLine();
                System.out.println("Выберите количество создаваемых постов");
                String count = scanner.nextLine();
                memUsage();
                for (int i = 0; i < Integer.parseInt(count); i++) {
                    System.out.printf("\rGenerate %.2f%% %.2fMb",
                            ((double) i / Integer.parseInt(count)) * 100,
                            memUsage());
                    menu.createPost(commentGenerator, userGenerator, postStore, text);
                }
                System.out.println();
                memUsage();
            } else if (3 == userChoice) {
                System.out.println(postStore.getPosts());
            } else if (4 == userChoice) {
                System.out.println("Удаление всех постов ...");
                postStore.removeAll();
            } else {
                run = false;
                System.out.println("Конец работы");
            }
        }
    }

    private static double memUsage() {
        var rt = Runtime.getRuntime();
        var totalMem = rt.totalMemory();
        var freeMem = rt.freeMemory();
        var usedMem = totalMem - freeMem;
        return (double) usedMem / 1024 / 1024;
    }

    private void createPost(CommentGenerator commentGenerator,
                            UserGenerator userGenerator,
                            PostStore postStore, String text) {
        userGenerator.generate();
        commentGenerator.generate();
        var post = new Post();
        post.setText(text);
        post.setComments(commentGenerator.getComments());
        postStore.add(post);
    }
}