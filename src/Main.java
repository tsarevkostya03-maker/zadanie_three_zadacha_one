public class Main {
    public static void main(String[] args) {
        // Объявляем переменные для входных данных
        int ticketPrice = 13676; // стоимость билета в рублях
        int rublesMile = 20;  // количество рублей для одной бонусной мили

        // Рассчитываем количество бонусных миль
        // Используем целочисленное деление, так как дробные мили не начисляются
        int bonusMiles = ticketPrice / rublesMile;

        // Выводим результат на экран
        System.out.println("Количество начисленных бонусных миль: " + bonusMiles);
    }
}