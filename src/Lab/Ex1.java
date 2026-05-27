package Lab;

/*1 Создать приложения для демонстрации примеров 1 – 5 из раздела 1
Для примера 5 дополнительно вывести в консоль последовательность обхода
дерева рекурсивных вызовов.*/

public class Ex1 {

    public static void main(String[] args){
        System.out.println("\nНачало примера 1\n");
        m1(1);
        System.out.println("\nПример 1 успешно закончен");
        System.out.println("\nНачало примера 2\n");
        m2(1);
        System.out.println("\nПример 2 успешно закончен");
        System.out.println("\nНачало примера 3\n");
        m3(1);
        System.out.println("\nПример 3 успешно закончен");
        System.out.println("\nНачало примера 4\n");
        System.out.println("Факториал числа 5 = " + fact1(5));
        System.out.println("\nПример 4 успешно закончен");
        System.out.println("\nНачало примера 5\n");
        System.out.println("Число фибоначи для числа 5 = " + fact2(5, 0));
        System.out.println("\nПример 5 успешно закончен");
    }

    public static void m1(int x){
        System.out.println("x=" + x);
        if((2 * x + 1) < 20){
            m1(2 * x + 1);
        }
    }

    public static void m2(int x){
        if((2 * x + 1) < 20){
            m2(2 * x + 1);
        }
        System.out.println("x=" + x);
    }

    private static int step = 0;

    public static void m3(int x){
        space();
        System.out.println("" + x + "->");
        step++;
        if((2 * x + 1) < 20){
            m3(2 * x + 1);
        }
        step--;
        space();
        System.out.println("" + x + "<-");
    }

    public static void space(){
        for (int i = 0; i < step; i++){
            System.out.print(" ");
        }
    }

    public static int fact1(int n){
        int result;
        if(n == 1) return 1;
        else {
            result = fact1(n - 1) * n;
            return result;
        }
    }

    public static int fact2(int n, int d){
        for(int i = 0; i < d; i++)
            System.out.print("\t");
        System.out.println(n);
        if(n == 0)
        {
            System.out.println();
            return 0;
        }
        else if (n == 1)
        {
            System.out.println();
            return 1;
        }
        else {
            return fact2(n - 2, d + 1) + fact2(n - 1, d + 1);
        }
    }
}
