public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        Product p1 = new Product("P01", "Ноутбук", "Электроника", 5000000, 3);
        Product p2 = new Product("P02", "Мышь", "Электроника", 120000, 10);
        Product p3 = new Product("P03", "Клавиатура", "Электроника", 250000, 0);
        Product p4 = new Product("P04", "Чайник", "Бытовая техника", 300000, 4);
        Product p5 = new Product("P05", "Наушники", "Электроника", 200000, 7);
        Product p6 = new Product("P06", "Утюг", "Бытовая техника", 400000, 2);

        catalog.add(p1);
        catalog.add(p2);
        catalog.add(p3);
        catalog.add(p4);
        catalog.add(p5);
        catalog.add(p6);
        System.out.println("Все товары: " + catalog.getAll());
        System.out.println("Поиск: " + catalog.findBySku("P02"));
        System.out.println("Электроника в наличии: " + catalog.namesInStock("Электроника"));
        System.out.println("Группы: " + catalog.groupByCategory());
        System.out.println("Удаление: " + catalog.remove("P06"));
        System.out.println("После удаления: " + catalog.getAll());

        try {
            new Product("P07", "Монитор", "Электроника", -100, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка " + e.getMessage());
        }
        try {
            catalog.add(p1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка " + e.getMessage());
        }
    }
}
