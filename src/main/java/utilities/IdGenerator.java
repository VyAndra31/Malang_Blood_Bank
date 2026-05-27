package utilities;

public class IdGenerator {
    private static int donorCount = 1;
    private static int hospitalCount = 1;
    private static int orderCount = 1;
    private static int bloodBankCount = 1;

    public static String generateDonorId() {
        return String.format("D%03d", donorCount++);
    }

    public static String generateHospitalId() {
        return String.format("H%03d", hospitalCount++);
    }

    public static String generateOrderId() {
        return String.format("ORD%03d", orderCount++);
    }

    public static String generateBloodBankId() {
        return String.format("BB%03d", bloodBankCount++);
    }
}