import java.util.*;
import java.util.stream.Collectors;

public class Model {
    public static void main(String[] args) {
        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla Model 3", "Lada Priora",
                "Audi A6", "BMW X5", "Tesla Model 7", "Mercedes E63S", "Toyota Camry"
        ));

        System.out.println("Список с названиями моделей машин: \n" + models);

        //удаление дубликатов
        Set<String> uniqueModelSet = new HashSet<>(models);

        //сортировка в обр. алфавитном порядке
        List<String> sortedList = new ArrayList<>(uniqueModelSet);
        Collections.sort(sortedList, Collections.reverseOrder());

        System.out.println("\nОтсортированный список моделей в обр. алфав. порядке: \n" + sortedList);

        //замена слова "Tesla" на "ELECTRO_CAR"
        Set<String> finalSet = sortedList.stream()
                .map(model -> model.contains("Tesla") ? "ELECTRO_CAR" : model)
                .collect(Collectors.toCollection(LinkedHashSet::new));

        System.out.println("\nЗамена (Tesla): \n" + finalSet);
    }
}
