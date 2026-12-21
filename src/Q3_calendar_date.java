public class Q3_calendar_date {
    public static void main(String[] args) {

        int day = 28;
        int month = 2;
        int year = 2024;

        int daysInMonth;
        boolean leapYear = (year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0);

        switch (month) {

            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                daysInMonth = 31;
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;

            case 2:
                if (leapYear) {
                    daysInMonth = 29;
                } else {
                    daysInMonth = 28;
                }
                break;

            default:
                System.out.println("Invalid Month");
                return;
        }
        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid Date");
            return;
        }

        if (day < daysInMonth) {
            day++;
        } else {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",
                day, month, year);
    }
}
