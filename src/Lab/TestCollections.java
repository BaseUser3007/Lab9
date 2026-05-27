package Lab;

import java.util.*;

public class TestCollections {
    static int COUNT_ADD = 3000000;
    static int COUNT_FIND = 30000000;

    static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        Set<Integer> linkedHashSet = new LinkedHashSet<>();
        Deque<Integer> arrayDeque = new ArrayDeque<>();

        RunTestArrayList(arrayList);
        RunTestLinkedHashSet(linkedHashSet);
        RunTestArrayDeque(arrayDeque);
    }

    private static void RunTestArrayList(List<Integer>  list) {
        for (int i = 0; i < COUNT_ADD; i++)
            list.add(i);

        long startTime = System.nanoTime();
        list.add(0,0);
        System.out.println("Добавление в начало ArrayList " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        list.add(1500000,0);
        System.out.println("Добавление в середину ArrayList " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        list.add(0);
        System.out.println("Добавление в конец ArrayList " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        list.remove(0);
        System.out.println("Удаление из начала ArrayList " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        list.remove(1500000);
        System.out.println("Удаление из середины ArrayList " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        list.remove(2999999);
        System.out.println("Удаление из конца ArrayList " +
                (System.nanoTime() - startTime) + " нс");

        list.clear();
        for (int i = 0; i < COUNT_FIND; i++)
            list.add(i);

        startTime = System.nanoTime();
        list.get(15000000);
        System.out.println("Получние по индексу ArrayList " +
                (System.nanoTime() - startTime) + " нс");
    }

    private static void RunTestLinkedHashSet(Set<Integer>  set){
        for (int i = 0; i < COUNT_ADD; i++)
            set.add(i);

        long startTime = System.nanoTime();
        set.add(-1);
        System.out.println("Добавление в конец LinkedHashSet " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        set.remove(0);
        System.out.println("Удаление из начала LinkedHashSet " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        set.remove(1500000);
        System.out.println("Удаление из середины LinkedHashSet " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        set.remove(2999999);
        System.out.println("Удаление из конца LinkedHashSet " +
                (System.nanoTime() - startTime) + " нс");

        set.clear();
        for (int i = 0; i < COUNT_FIND; i++)
            set.add(i);

        startTime = System.nanoTime();
        set.contains(15000000);
        System.out.println("Получние по объекту LinkedHashSet " +
                (System.nanoTime() - startTime) + " нс");
    }

    private static void RunTestArrayDeque(Deque<Integer>  deque){
        for (int i = 0; i < COUNT_ADD; i++) deque.add(i);

        long startTime = System.nanoTime();
        deque.addFirst(-1);
        System.out.println("Добавление в начало ArrayDeque " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        deque.addLast(COUNT_ADD);
        System.out.println("Добавление в конец ArrayDeque " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        deque.removeFirst();
        System.out.println("Удаление из начала ArrayDeque " +
                (System.nanoTime() - startTime) + " нс");

        startTime = System.nanoTime();
        deque.removeLast();
        System.out.println("Удаление из конца ArrayDeque " +
                (System.nanoTime() - startTime) + " нс");

        deque.clear();
        for (int i = 0; i < COUNT_FIND; i++)
            deque.add(i);

        startTime = System.nanoTime();
        deque.contains(15000000);
        System.out.println("Получние по объекту ArrayDeque " +
                (System.nanoTime() - startTime) + " нс");
    }
}


