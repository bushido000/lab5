import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            House[] array = new House[] {
                    new House(0, 1, 72, 1, 3, "Mazurova 111a", "duplex", 100),
                    new House(1, 2, 73, 2, 4, "Mazurova 111a", "duplex", 100),
                    new House(2, 2, 50, 1, 2, "Mazurova 111", "house", 50),
                    new House(3, 30, 54, 4, 1, "Borisa Carikava 15", "house", 30),
                    new House(4, 20, 56, 3, 3, "Panoskina 28", "village", 40),
                    new House(5, 21, 150, 12, 6, "Burdzh khalifa", "skyware", 200),
            };
            while (true){
                System.out.printf("=============Menu==============\n" +
                        "1. Фильтр домов по комнатам\n" +
                        "2. Фильтр домов по комнатам в указанном интервале этажей\n" +
                        "3. Фильтр домов по минимальной площади\n" +
                        "4. выход\n");
                Scanner in = new Scanner(System.in);
                System.out.println("Выберите пункт");
                int point = in.nextInt();

                switch (point){

                    case 1 ->{
                        System.out.println("Введите количество комнат");
                        int num = in.nextInt();
                        Tasks.filter_on_rooms(array, num);
                    }
                    case 2 ->{
                        System.out.println("Введите количество комнат");
                        int quant = in.nextInt();
                        System.out.println("Введите интервал : нижний и верхний этаж");
                        int start = in.nextInt();
                        int end = in.nextInt();
                        Tasks.filt_on_rooms_floors(array, quant, start, end);
                    }
                    case 3 ->{
                        System.out.println("Введите минимальную площадь");
                        int x = in.nextInt();
                        Tasks.filt_on_square(array, x);
                    }
                    case 4 ->{
                        return;
                    }
                    default -> System.out.println("Вы ввели не то, еще раз");



                }

            }

        }
    }

