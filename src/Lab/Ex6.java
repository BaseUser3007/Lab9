package Lab;

import java.util.HashMap;
import java.util.Map;

public class Ex6 {
    static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        for (int i = 0; i <= 10 ; i++)
            map.put(i, i + " это " + i);

        // key > 5
        for (Map.Entry<Integer, String> entry : map.entrySet())
            if (entry.getKey() > 5)
                System.out.println(entry.getValue());

        // key == 0
        if (map.containsKey(0))
            System.out.println(String.join(", ", map.values()));
        else
            System.out.println("Ключа 0 нет");

        // *= if key > 5
        int increaseKey = 1;
        for (Map.Entry<Integer, String> entry : map.entrySet())
            if (entry.getKey() > 5)
                increaseKey *= entry.getKey();

        System.out.println(increaseKey);
    }
}
