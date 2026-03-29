//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Задание 1
        int firstFriday = 3; // Например, первая пятница — 3-го числа (можно выбрать любое значение от 1 до 7)

        for (int day = firstFriday; day <= 31; day += 7) {
            System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
        }

        // Задание 2 (do-while)
        int distanceCovered = 0;
        final int TOTAL_DISTANCE = 42195;

        do {
            System.out.println("Держитесь! Осталось " + (TOTAL_DISTANCE - distanceCovered) + " метров");
            distanceCovered += 500;
        } while (distanceCovered < TOTAL_DISTANCE);

        // Задание 2 (for)
        final int TOTAL_DISTANCE1 = 42195;

        for (int covered = 0; covered < TOTAL_DISTANCE; covered += 500) {
            System.out.println("Держитесь! Осталось " + (TOTAL_DISTANCE1 - covered) + " метров");
        }
// Задание 3 (While и условием в конце цикла)
        int budget = 1000;
        int day = 0;

        while (budget >= 0) {
            day++;

            if (day % 5 == 0) {
                // Каждый 5-й день — бесплатно
                continue;
            }

            // На остальных днях списываем 100 ₽
            budget -= 100;

            // Если денег недостаточно для следующего платного дня, выходим
            if (budget < 100 && (day + 1) % 5 != 0) {
                break;
            }
        }

        System.out.println("На ваш бюджет хватит на " + day + " дней парковки.");

        // Задача 3 (for)
        int budget1 = 1000;
        int day2 = 0;

        for (day2 = 1; ; day2++) {
            if (day2 % 5 == 0) {
                // Бесплатный день — ничего не списываем
                continue;
            }

            // Если на платный день не хватает денег — выходим
            if (budget1 < 100) {
                break;
            }

            budget1 -= 100;
        }

        // Так как цикл вышел после увеличения day, нужно уменьшить на 1
        day2--;

        System.out.println("На ваш бюджет хватит на " + day2 + " дней парковки.");

        //Задание 4
        int month = 0;
        double total = 0; // текущая сумма накоплений
        final double MONTHLY_CONTRIBUTION = 15000;
        final double INTEREST_RATE = 0.07; // 7%
        final double TARGET = 12_000_000; // 12 миллионов

        while (true) {
            month++;
            total += MONTHLY_CONTRIBUTION;

            // Каждые 6 месяцев — начисляем 7% от текущей суммы
            if (month % 6 == 0) {
                total += total * INTEREST_RATE;
            }

            // Выводим состояние на конец месяца
            System.out.println("Месяц " + month + ": накоплено " + (long)total + " ₽");

            // Проверяем, достигли ли цели
            if (total >= TARGET) {
                break; // выходим из вечного цикла
            }
        }

        System.out.println("Цель в 12 000 000 ₽ достигнута за " + month + " месяцев.");

        //Задание 5
        int charge = 20;      // начальный уровень заряда
        int minute = 0;       // счётчик времени (в минутах)
        int overheats = 0;    // количество перегревов
        final int MAX_OVERHEATS = 3;

        // Цикл работает, пока заряд < 100% и перегревов меньше 3
        while (charge < 100 && overheats < MAX_OVERHEATS) {
            minute++;  // увеличиваем время на 1 минуту

            // Проверяем, произошёл ли перегрев (каждые 10 минут)
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Зарядка приостановлена на 2 минуты.");

                // Если это третий перегрев — выходим из цикла
                if (overheats >= MAX_OVERHEATS) {
                    break;
                }

                // Пропускаем зарядку на 2 минуты: имитируем паузу
                minute += 2;  // добавляем 2 минуты к счётчику времени
                continue;     // пропускаем увеличение заряда
            }

            // Обычный процесс зарядки — +2% в минуту
            charge += 2;

            // Ограничиваем заряд максимумом в 100%
            if (charge > 100) {
                charge = 100;
            }
        }

        // После завершения цикла — проверяем причину выхода
        if (overheats >= MAX_OVERHEATS) {
            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
        } else {
            System.out.println("Зарядка завершена. Текущий заряд: " + charge + "%");
        }

        // Выводим общее время зарядки
        System.out.println("Время зарядки составило " + minute + " минут.");
    }
}














