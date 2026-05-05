public class LibraryFineCalculator {
    public static void main(String[] args) {
        String studentName = "Kabita";
        int lateDays = 6;
        double finePerDay = 2.0;

        double totalFine = calculateFine(lateDays, finePerDay);

        System.out.println("Library Fine Calculator");
        System.out.println("----------------------------");
        System.out.println("Student Name: " + studentName);
        System.out.println("Late Days: " + lateDays);
        System.out.println("Fine Per Day: $" + finePerDay);
        System.out.println("Total Fine: $" + totalFine);
    }

    public static double calculateFine(int days, double finePerDay) {
        return days * finePerDay;
    }
}
