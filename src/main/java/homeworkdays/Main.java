package homeworkdays;

public class Main {
    static void main(String[] args) {
        int number=7;
        String day=switch(number) {

            case 1-> "Понедiлок:(";
            case 2-> "Вiвторок:(";
            case 3-> "Середа:?";
            case 4-> "Четвер:?";
            case 5-> "П'ятниця:)";
            case 6-> "Cубота:))";
            case 7-> "Недiля:)))";
            default-> "Невiрно введенi данi!";

        };
        System.out.println(day);
    }

}
