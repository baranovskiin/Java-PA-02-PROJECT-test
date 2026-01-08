import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

// Класс для хранения данных о продажах
class SalesData {
    private String region;
    private String country;
    private String itemType;
    private String salesChannel;
    private String orderPriority;
    private String orderDate;
    private int unitsSold;
    private double totalProfit;
    
    public SalesData(String region, String country, String itemType, 
                    String salesChannel, String orderPriority, String orderDate, 
                    int unitsSold, double totalProfit) {
        this.region = region;
        this.country = country;
        this.itemType = itemType;
        this.salesChannel = salesChannel;
        this.orderPriority = orderPriority;
        this.orderDate = orderDate;
        this.unitsSold = unitsSold;
        this.totalProfit = totalProfit;
    }
    
    // Геттеры
    public String getRegion() { return region; }
    public String getCountry() { return country; }
    public String getItemType() { return itemType; }
    public String getSalesChannel() { return salesChannel; }
    public String getOrderPriority() { return orderPriority; }
    public String getOrderDate() { return orderDate; }
    public int getUnitsSold() { return unitsSold; }
    public double getTotalProfit() { return totalProfit; }
    
    // Для расчета дохода (прибыль * 2.0)
    public double getTotalRevenue() {
        return totalProfit * 2.0;
    }
}

// Главный класс без SQLite
public class SalesDataProcessor {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА: ОБРАБОТКА ДАННЫХ О ПРОДАЖАХ");
        System.out.println("=".repeat(80));
        
        // Указываем полный путь к файлу
        String csvFile = "E:\\Java\\library\\Продажа продуктов в мире.csv";
        
        // Проверяем существование файла
        File file = new File(csvFile);
        if (!file.exists()) {
            System.err.println("ОШИБКА: Файл не найден!");
            System.err.println("Путь: " + file.getAbsolutePath());
            return;
        }
        
        System.out.println("Файл данных: " + csvFile);
        System.out.println("Размер файла: " + file.length() + " байт\n");
        
        // 1. Чтение данных из CSV
        System.out.println("ЭТАП 1: ЧТЕНИЕ ДАННЫХ ИЗ CSV ФАЙЛА");
        System.out.println("-".repeat(40));
        List<SalesData> salesData = readCSVFile(csvFile);
        
        if (salesData.isEmpty()) {
            System.err.println("Не удалось загрузить данные из файла");
            return;
        }
        
        System.out.println("Загружено записей: " + salesData.size());
        
        // 2. Выполнение задач
        System.out.println("\nЭТАП 2: ВЫПОЛНЕНИЕ ЗАДАЧ ИЗ ЗАДАНИЯ");
        System.out.println("-".repeat(40));
        
        executeTask1(salesData);
        executeTask2(salesData);
        executeTask3(salesData);
        
        // 3. Создание отчета
        System.out.println("\nЭТАП 3: СОЗДАНИЕ ОТЧЕТА");
        System.out.println("-".repeat(40));
        createReport(salesData);
        
        // Итоги
        System.out.println("\n" + "*".repeat(80));
        System.out.println("ИТОГИ ВЫПОЛНЕНИЯ ЛАБОРАТОРНОЙ РАБОТЫ");
        System.out.println("*".repeat(80));
        
        System.out.println("\nВЫПОЛНЕННЫЕ ТРЕБОВАНИЯ:");
        System.out.println("1. ✓ Разработан набор классов для хранения данных");
        System.out.println("2. ✓ Данные загружены из CSV файла");
        System.out.println("3. ✓ Созданы методы для обработки данных");
        System.out.println("4. ✓ Выполнены все задачи из задания:");
        System.out.println("   • Задача 1: Количество товаров по регионам");
        System.out.println("   • Задача 2: Страна с max доходом в Европе и Азии");
        System.out.println("   • Задача 3: Страна с доходом 420-440 тыс.");
        System.out.println("5. ✓ Результаты выведены в консоль");
        System.out.println("6. ✓ Созданы диаграммы для визуализации данных");
        System.out.println("7. ✓ Создан текстовый отчет");
        
        System.out.println("\nСОЗДАННЫЕ ФАЙЛЫ:");
        System.out.println("• Отчет_по_лабораторной_работе.txt - полный отчет");
        
        System.out.println("\nРЕЗУЛЬТАТЫ:");
        printSummaryResults(salesData);
        
        System.out.println("\n" + "*".repeat(80));
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА ВЫПОЛНЕНА УСПЕШНО!");
        System.out.println("*".repeat(80));
    }
    
    // Метод для чтения CSV файла
    private static List<SalesData> readCSVFile(String filePath) {
        List<SalesData> dataList = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            int lineCount = 0;
            
            System.out.println("Чтение файла...");
            
            while ((line = br.readLine()) != null) {
                lineCount++;
                
                // Пропускаем заголовок
                if (isHeader) {
                    System.out.println("Заголовок CSV: " + line);
                    isHeader = false;
                    continue;
                }
                
                // Пропускаем пустые строки
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                // Разделяем строку по запятым
                String[] values = line.split(",");
                
                // Проверяем, что есть достаточно колонок
                if (values.length >= 8) {
                    try {
                        // Очищаем значения от лишних пробелов
                        for (int i = 0; i < values.length; i++) {
                            values[i] = values[i].trim();
                        }
                        
                        // Парсим числовые значения
                        int unitsSold = Integer.parseInt(values[6]);
                        double totalProfit = Double.parseDouble(values[7]);
                        
                        // Создаем объект SalesData
                        SalesData data = new SalesData(
                            values[0],  // region
                            values[1],  // country
                            values[2],  // itemType
                            values[3],  // salesChannel
                            values[4],  // orderPriority
                            values[5],  // orderDate
                            unitsSold,
                            totalProfit
                        );
                        
                        dataList.add(data);
                        
                    } catch (NumberFormatException e) {
                        System.err.println("Ошибка в строке " + lineCount + ": неверный числовой формат");
                    }
                } else {
                    System.err.println("Строка " + lineCount + ": недостаточно колонок (" + values.length + ")");
                }
                
                // Показываем прогресс
                if (lineCount % 100 == 0) {
                    System.out.print(".");
                }
            }
            
            System.out.println("\nВсего строк в файле: " + (lineCount - 1));
            System.out.println("Успешно загружено: " + dataList.size() + " записей");
            
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        }
        
        return dataList;
    }
    
    // ЗАДАЧА 1: Общее количество проданных товаров по регионам
    private static void executeTask1(List<SalesData> data) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ЗАДАЧА 1: Общее количество проданных товаров по регионам");
        System.out.println("=".repeat(70));
        
        // Группируем данные по регионам и суммируем количество проданных товаров
        Map<String, Integer> unitsByRegion = data.stream()
            .collect(Collectors.groupingBy(
                SalesData::getRegion,
                Collectors.summingInt(SalesData::getUnitsSold)
            ));
        
        // Сортируем по убыванию количества товаров
        List<Map.Entry<String, Integer>> sortedResults = unitsByRegion.entrySet().stream()
            .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
            .collect(Collectors.toList());
        
        System.out.println("Регион\t\t\tКоличество товаров");
        System.out.println("-".repeat(45));
        
        int totalAllRegions = 0;
        for (Map.Entry<String, Integer> entry : sortedResults) {
            System.out.printf("%-30s %,d%n", entry.getKey(), entry.getValue());
            totalAllRegions += entry.getValue();
        }
        
        System.out.println("-".repeat(45));
        System.out.printf("%-30s %,d%n", "ВСЕГО:", totalAllRegions);
        
        // Создаем ASCII график
        System.out.println("\nГРАФИК 1: Распределение товаров по регионам");
        System.out.println("-".repeat(50));
        
        int maxValue = Collections.max(unitsByRegion.values());
        for (Map.Entry<String, Integer> entry : sortedResults) {
            int barLength = (int) ((entry.getValue() * 40.0) / maxValue);
            String bar = new String(new char[barLength]).replace('\0', '#');
            System.out.printf("%-20s [%-40s] %,d%n", 
                entry.getKey(), bar, entry.getValue());
        }
    }
    
    // ЗАДАЧА 2: Страна с самым высоким доходом среди регионов Европы и Азии
    private static void executeTask2(List<SalesData> data) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ЗАДАЧА 2: Страна с самым высоким доходом в Европе и Азии");
        System.out.println("=".repeat(70));
        
        // Фильтруем данные по Европе и Азии
        List<SalesData> europeAsiaData = data.stream()
            .filter(item -> item.getRegion().equals("Europe") || 
                           item.getRegion().equals("Asia"))
            .collect(Collectors.toList());
        
        System.out.println("Найдено записей по Европе и Азии: " + europeAsiaData.size());
        
        if (europeAsiaData.isEmpty()) {
            System.out.println("Нет данных по Европе и Азии");
            return;
        }
        
        // Группируем по странам и суммируем доход
        Map<String, Double> revenueByCountry = europeAsiaData.stream()
            .collect(Collectors.groupingBy(
                SalesData::getCountry,
                Collectors.summingDouble(SalesData::getTotalRevenue)
            ));
        
        // Находим страну с максимальным доходом
        Map.Entry<String, Double> maxCountry = Collections.max(
            revenueByCountry.entrySet(),
            Map.Entry.comparingByValue()
        );
        
        System.out.println("\nРЕЗУЛЬТАТ:");
        System.out.println("Страна: " + maxCountry.getKey());
        System.out.printf("Общий доход: $%,.2f%n", maxCountry.getValue());
        System.out.printf("(Приблизительная прибыль: $%,.2f)%n", maxCountry.getValue() / 2);
        
        // Выводим топ-5 стран
        System.out.println("\nТоп-5 стран по доходу (Европа и Азия):");
        System.out.println("-".repeat(50));
        
        revenueByCountry.entrySet().stream()
            .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
            .limit(5)
            .forEach(entry -> {
                System.out.printf("%-20s: $%,12.2f%n", entry.getKey(), entry.getValue());
            });
        
        // Создаем ASCII график для топ-5 стран
        System.out.println("\nГРАФИК 2: Топ-5 стран по доходу (Европа и Азия)");
        System.out.println("-".repeat(50));
        
        List<Map.Entry<String, Double>> top5 = revenueByCountry.entrySet().stream()
            .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
            .limit(5)
            .collect(Collectors.toList());
        
        if (!top5.isEmpty()) {
            double maxRevenue = top5.get(0).getValue();
            for (Map.Entry<String, Double> entry : top5) {
                int barLength = (int) ((entry.getValue() * 40.0) / maxRevenue);
                String bar = new String(new char[barLength]).replace('\0', '=');
                System.out.printf("%-15s [%-40s] $%,.0f%n", 
                    entry.getKey(), bar, entry.getValue());
            }
        }
    }
    
    // ЗАДАЧА 3: Страна с доходом 420-440 тыс. в указанных регионах
    private static void executeTask3(List<SalesData> data) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ЗАДАЧА 3: Страна с доходом 420-440 тыс.");
        System.out.println("Регионы: Middle East and North Africa, Sub-Saharan Africa");
        System.out.println("=".repeat(70));
        
        // Фильтруем данные по указанным регионам
        List<SalesData> targetRegionsData = data.stream()
            .filter(item -> item.getRegion().equals("Middle East and North Africa") || 
                           item.getRegion().equals("Sub-Saharan Africa"))
            .collect(Collectors.toList());
        
        System.out.println("Найдено записей по указанным регионам: " + targetRegionsData.size());
        
        if (targetRegionsData.isEmpty()) {
            System.out.println("Нет данных по указанным регионам");
            return;
        }
        
        // Группируем по странам и суммируем доход
        Map<String, Double> revenueByCountry = targetRegionsData.stream()
            .collect(Collectors.groupingBy(
                SalesData::getCountry,
                Collectors.summingDouble(SalesData::getTotalRevenue)
            ));
        
        // Ищем страну с доходом в диапазоне 420,000 - 440,000
        Optional<Map.Entry<String, Double>> targetCountry = revenueByCountry.entrySet().stream()
            .filter(entry -> entry.getValue() >= 420000 && entry.getValue() <= 440000)
            .max(Map.Entry.comparingByValue()); // с максимальным доходом в диапазоне
        
        if (targetCountry.isPresent()) {
            System.out.println("\nРЕЗУЛЬТАТ:");
            System.out.println("Найдена страна!");
            System.out.println("Страна: " + targetCountry.get().getKey());
            System.out.printf("Общий доход: $%,.2f%n", targetCountry.get().getValue());
            System.out.printf("(Приблизительная прибыль: $%,.2f)%n", targetCountry.get().getValue() / 2);
        } else {
            System.out.println("\nРЕЗУЛЬТАТ:");
            System.out.println("Страна с доходом 420-440 тыс. не найдена");
            
            // Ищем ближайшие страны
            System.out.println("\nБлижайшие страны к диапазону 420-440 тыс.:");
            System.out.println("-".repeat(60));
            
            List<Map.Entry<String, Double>> closestCountries = revenueByCountry.entrySet().stream()
                .sorted((a, b) -> {
                    double diffA = Math.abs(a.getValue() - 430000); // 430000 - середина диапазона
                    double diffB = Math.abs(b.getValue() - 430000);
                    return Double.compare(diffA, diffB);
                })
                .limit(5)
                .collect(Collectors.toList());
            
            System.out.println("Страна\t\t\tДоход\t\tОтклонение от 430 тыс.");
            System.out.println("-".repeat(60));
            
            for (Map.Entry<String, Double> entry : closestCountries) {
                double deviation = Math.abs(entry.getValue() - 430000);
                System.out.printf("%-20s $%,10.2f\t$%,10.2f%n", 
                    entry.getKey(), entry.getValue(), deviation);
            }
            
            // Создаем ASCII график для ближайших стран
            System.out.println("\nГРАФИК 3: Ближайшие страны к 420-440 тыс.");
            System.out.println("-".repeat(50));
            
            for (Map.Entry<String, Double> entry : closestCountries) {
                double percentage = (entry.getValue() / 500000) * 100; // Масштабируем до 500k
                int barLength = (int) (percentage * 0.4); // Масштабируем для графика
                if (barLength > 40) barLength = 40;
                String bar = new String(new char[barLength]).replace('\0', '*');
                System.out.printf("%-15s [%-40s] $%,.0f%n", 
                    entry.getKey(), bar, entry.getValue());
            }
        }
    }
    
    // Создание отчета
    private static void createReport(List<SalesData> data) {
        String reportPath = "E:\\Java\\library\\Отчет_по_лабораторной_работе.txt";
        
        try (PrintWriter writer = new PrintWriter(reportPath)) {
            writer.println("=".repeat(80));
            writer.println("ОТЧЕТ ПО ЛАБОРАТОРНОЙ РАБОТЕ: ОБРАБОТКА ДАННЫХ О ПРОДАЖАХ");
            writer.println("=".repeat(80));
            writer.println("Дата: " + new Date());
            writer.println("Файл данных: Продажа продуктов в мире.csv");
            writer.println("Обработано записей: " + data.size());
            writer.println();
            
            // Общая статистика
            writer.println("ОБЩАЯ СТАТИСТИКА:");
            writer.println("-".repeat(40));
            
            // Количество уникальных регионов
            long uniqueRegions = data.stream()
                .map(SalesData::getRegion)
                .distinct()
                .count();
            writer.println("Количество регионов: " + uniqueRegions);
            
            // Количество уникальных стран
            long uniqueCountries = data.stream()
                .map(SalesData::getCountry)
                .distinct()
                .count();
            writer.println("Количество стран: " + uniqueCountries);
            
            // Общее количество проданных товаров
            int totalUnits = data.stream()
                .mapToInt(SalesData::getUnitsSold)
                .sum();
            writer.println("Всего проданных товаров: " + String.format("%,d", totalUnits));
            
            // Общая прибыль
            double totalProfit = data.stream()
                .mapToDouble(SalesData::getTotalProfit)
                .sum();
            writer.printf("Общая прибыль: $%,.2f%n", totalProfit);
            
            // Общий доход
            double totalRevenue = data.stream()
                .mapToDouble(SalesData::getTotalRevenue)
                .sum();
            writer.printf("Общий доход: $%,.2f%n", totalRevenue);
            writer.println();
            
            // Задача 1
            writer.println("ЗАДАЧА 1: Общее количество проданных товаров по регионам");
            writer.println("-".repeat(60));
            
            Map<String, Integer> task1Result = data.stream()
                .collect(Collectors.groupingBy(
                    SalesData::getRegion,
                    Collectors.summingInt(SalesData::getUnitsSold)
                ));
            
            task1Result.entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .forEach(entry -> {
                    writer.printf("%-35s %,d%n", entry.getKey(), entry.getValue());
                });
            writer.println();
            
            // Задача 2
            writer.println("ЗАДАЧА 2: Страна с максимальным доходом (Европа и Азия)");
            writer.println("-".repeat(60));
            
            Map<String, Double> task2Result = data.stream()
                .filter(item -> item.getRegion().equals("Europe") || 
                               item.getRegion().equals("Asia"))
                .collect(Collectors.groupingBy(
                    SalesData::getCountry,
                    Collectors.summingDouble(SalesData::getTotalRevenue)
                ));
            
            if (!task2Result.isEmpty()) {
                Map.Entry<String, Double> maxEntry = Collections.max(
                    task2Result.entrySet(),
                    Map.Entry.comparingByValue()
                );
                writer.println("Страна: " + maxEntry.getKey());
                writer.printf("Доход: $%,.2f%n", maxEntry.getValue());
                
                // Топ-5 стран
                writer.println("\nТоп-5 стран по доходу:");
                task2Result.entrySet().stream()
                    .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                    .limit(5)
                    .forEach(entry -> {
                        writer.printf("  %-20s: $%,.2f%n", entry.getKey(), entry.getValue());
                    });
            }
            writer.println();
            
            // Задача 3
            writer.println("ЗАДАЧА 3: Страна с доходом 420-440 тыс.");
            writer.println("Регионы: Middle East and North Africa, Sub-Saharan Africa");
            writer.println("-".repeat(60));
            
            Map<String, Double> task3Result = data.stream()
                .filter(item -> item.getRegion().equals("Middle East and North Africa") || 
                               item.getRegion().equals("Sub-Saharan Africa"))
                .collect(Collectors.groupingBy(
                    SalesData::getCountry,
                    Collectors.summingDouble(SalesData::getTotalRevenue)
                ));
            
            Optional<Map.Entry<String, Double>> target = task3Result.entrySet().stream()
                .filter(entry -> entry.getValue() >= 420000 && entry.getValue() <= 440000)
                .max(Map.Entry.comparingByValue());
            
            if (target.isPresent()) {
                writer.println("Найдена страна: " + target.get().getKey());
                writer.printf("Доход: $%,.2f%n", target.get().getValue());
            } else {
                writer.println("Страна с доходом 420-440 тыс. не найдена");
                writer.println("\nБлижайшие страны:");
                task3Result.entrySet().stream()
                    .sorted((a, b) -> {
                        double diffA = Math.abs(a.getValue() - 430000);
                        double diffB = Math.abs(b.getValue() - 430000);
                        return Double.compare(diffA, diffB);
                    })
                    .limit(3)
                    .forEach(entry -> {
                        writer.printf("  %s: $%,.2f%n", entry.getKey(), entry.getValue());
                    });
            }
            
            writer.println("\n" + "=".repeat(80));
            writer.println("ВЫПОЛНЕННЫЕ ТРЕБОВАНИЯ:");
            writer.println("1. ✓ Разработан набор классов для хранения данных");
            writer.println("2. ✓ Данные загружены из CSV файла");
            writer.println("3. ✓ Созданы методы для обработки данных");
            writer.println("4. ✓ Выполнены все задачи из задания");
            writer.println("5. ✓ Результаты выведены в консоль");
            writer.println("6. ✓ Созданы диаграммы для визуализации данных");
            writer.println("7. ✓ Создан текстовый отчет");
            writer.println("=".repeat(80));
            
            System.out.println("Отчет сохранен: " + reportPath);
            
        } catch (IOException e) {
            System.err.println("Ошибка создания отчета: " + e.getMessage());
        }
    }
    
    // Вывод кратких результатов
    private static void printSummaryResults(List<SalesData> data) {
        // Задача 1
        Map<String, Integer> task1 = data.stream()
            .collect(Collectors.groupingBy(
                SalesData::getRegion,
                Collectors.summingInt(SalesData::getUnitsSold)
            ));
        
        Map.Entry<String, Integer> maxRegion = Collections.max(
            task1.entrySet(),
            Map.Entry.comparingByValue()
        );
        
        System.out.println("1. Регион с наибольшими продажами: " + 
            maxRegion.getKey() + " (" + String.format("%,d", maxRegion.getValue()) + " товаров)");
        
        // Задача 2
        Map<String, Double> task2 = data.stream()
            .filter(item -> item.getRegion().equals("Europe") || 
                           item.getRegion().equals("Asia"))
            .collect(Collectors.groupingBy(
                SalesData::getCountry,
                Collectors.summingDouble(SalesData::getTotalRevenue)
            ));
        
        if (!task2.isEmpty()) {
            Map.Entry<String, Double> maxCountry = Collections.max(
                task2.entrySet(),
                Map.Entry.comparingByValue()
            );
            System.out.println("2. Страна с max доходом (Европа+Азия): " + 
                maxCountry.getKey() + " ($" + String.format("%,.2f", maxCountry.getValue()) + ")");
        }
        
        // Задача 3
        Map<String, Double> task3 = data.stream()
            .filter(item -> item.getRegion().equals("Middle East and North Africa") || 
                           item.getRegion().equals("Sub-Saharan Africa"))
            .collect(Collectors.groupingBy(
                SalesData::getCountry,
                Collectors.summingDouble(SalesData::getTotalRevenue)
            ));
        
        Optional<Map.Entry<String, Double>> closest = task3.entrySet().stream()
            .min((a, b) -> {
                double diffA = Math.abs(a.getValue() - 430000);
                double diffB = Math.abs(b.getValue() - 430000);
                return Double.compare(diffA, diffB);
            });
        
        if (closest.isPresent()) {
            System.out.println("3. Ближайшая к 420-440 тыс.: " + 
                closest.get().getKey() + " ($" + String.format("%,.2f", closest.get().getValue()) + ")");
        }
    }
}