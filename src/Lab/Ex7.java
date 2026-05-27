package Lab;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Ex7 {
    static void main() {
        int n = 300000;

        long startTime = System.currentTimeMillis();

        int resultArr = LastInCircle(new ArrayList<Integer>(), n);
        System.out.println("Результат ArrayList для n = 300000 - " + resultArr +
                " за время - " + (System.currentTimeMillis() - startTime) + " мс");

        startTime = System.currentTimeMillis();

        resultArr = LastInCircle(new LinkedList<Integer>(), n);
        System.out.println("Результат LinkedList для n = 300000 - " + resultArr +
                " за время - " + (System.currentTimeMillis() - startTime) + " мс");
    }

    public static int LastInCircle(List<Integer> list, int n){
        for (int i = 1; i <= n; i++)
            list.add(i);

        int index = 0;
        while (list.size() > 1) {
            index = (index + 1) % list.size();
            list.remove(index);
        }
        return list.get(0);
    }
}
