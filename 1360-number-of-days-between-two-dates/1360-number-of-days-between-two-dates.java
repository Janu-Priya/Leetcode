
class Solution {
    public int daysBetweenDates(String date1, String date2) {
        return Math.abs(days(date1) - days(date2));
    }

    public int days(String date) {
        String[] arr = date.split("-");

        int year = Integer.parseInt(arr[0]);
        int month = Integer.parseInt(arr[1]);
        int day = Integer.parseInt(arr[2]);

        int total = year * 365 + day;

        for(int i = 1; i < month; i++) {
            if(i == 2) {
                total += 28;
            }
            else if(i == 4 || i == 6 || i == 9 || i == 11) {
                total += 30;
            }
            else {
                total += 31;
            }
        }

        for(int i = 1971; i < year; i++) {
            if(i % 400 == 0 || (i % 4 == 0 && i % 100 != 0)) {
                total++;
            }
        }

        if(month > 2 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            total++;
        }

        return total;
    }
}
