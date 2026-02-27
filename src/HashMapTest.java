import java.util.HashMap;
import java.util.Map;

public class HashMapTest {

    public static void main(String[] args) {

        Map<String, Integer> myMap = new HashMap<>();
        Map<String, Integer> javaMap = new HashMap<>();

        myMap.put("one", 1);
        javaMap.put("one", 1);

        myMap.put("two", 2);
        javaMap.put("two", 2);

        System.out.println("Сравнение get:");
        System.out.println(myMap.get("one").equals(javaMap.get("one")));

        System.out.println("Сравнение remove:");
        myMap.remove("two");
        javaMap.remove("two");
        System.out.println(myMap.get("two") == javaMap.get("two"));

        System.out.println("Сравнение size:");
        System.out.println(myMap.size() == javaMap.size());

        System.out.println("Добавление 100 элементов:");
        for (int i = 0; i < 100; i++) {
            myMap.put("k" + i, i);
            javaMap.put("k" + i, i);
        }

        System.out.println(myMap.size() == javaMap.size());
        System.out.println("Тестирование завершено.");
    }
}
