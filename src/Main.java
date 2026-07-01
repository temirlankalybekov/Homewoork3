//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    class Main {
        public static void main(String[] args) {
            // 1. Создаем массив на 15 дробных чисел
            double[] numbers = {8.5, 3.2, -2.1, -4.7, 2.0, 3.3, 6.1, -7.0,
                    5.5, -1.2, 4.4, -3.3, 9.1, -6.6, 7.7};

            // 2. Проверка: первые 2 числа положительные (по условию)
            if (numbers[0] <= 0 || numbers[1] <= 0) {
                System.out.println("Первые два числа должны быть положительными!");
                return;
            }

            // 3. Переменные для подсчета
            boolean foundNegative = false; // флаг - нашли первое отрицательное?
            double sum = 0.0;
            int count = 0;

            // 4. Один цикл for each
            for (double num : numbers) {
                if (!foundNegative) {
                    // Ищем первое отрицательное число
                    if (num < 0) {
                        foundNegative = true; // нашли, теперь начинаем считать
                    }
                    // Если еще не нашли - пропускаем число
                } else {
                    // После первого отрицательного считаем только положительные
                    if (num > 0) {
                        sum += num;
                        count++;
                    }
                }
            }

            // 5. Вывод результата
            if (count == 0) {
                System.out.println("После первого отрицательного нет положительных чисел.");
            } else {
                double average = sum / count;
                System.out.println("Среднее арифметическое положительных чисел после первого отрицательного: " + average);
                // Для проверки: (2.0 + 3.3 + 6.1 + 5.5 + 4.4 + 9.1 + 7.7) / 7 = 38.1 / 7 ≈ 5.442857
            }
        }
    }
    }
