public class WEEK1PROB1 {
    public static void checkDuplicateSeats(int[] seatNumbers) {
        int n = seatNumbers.length;
        int[] duplicatesFound = new int[n];
        int dupCount = 0;
        boolean foundAny = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (seatNumbers[i] == seatNumbers[j]) {
                    boolean alreadyReported = false;
                    for (int k = 0; k < dupCount; k++) {
                        if (duplicatesFound[k] == seatNumbers[i]) {
                            alreadyReported = true;
                            break;
                        }
                    }
                    if (!alreadyReported) {
                        duplicatesFound[dupCount] = seatNumbers[i];
                        dupCount++;
                        foundAny = true;
                    }
                }
            }
        }
        if (foundAny) {
            for (int k = 0; k < dupCount; k++) {
                System.out.println("Duplicate Seat Number Found: " + duplicatesFound[k]);
            }
        } else {
            System.out.println("No Duplicate Seats Found");
        }
    }
    public static void main(String[] args) {
        int[] test1 = {101, 102, 103, 102, 105};
        int[] test2 = {101, 102, 103, 104, 105};
        System.out.println("Test 1: {101, 102, 103, 102, 105}");
        checkDuplicateSeats(test1);
        System.out.println("\nTest 2: {101, 102, 103, 104, 105}");
        checkDuplicateSeats(test2);
    }
}