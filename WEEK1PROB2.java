public class WEEK1PROB2 {
    public static void checkTypingAccuracy(String original, String typed) {
        int len = original.length();
        int matched = 0;
        int firstMismatchPos = -1; // 1-indexed position of first mismatch
        char origChar = ' ';
        char typedChar = ' ';
        for (int i = 0; i < len; i++) {
            if (original.charAt(i) == typed.charAt(i)) {
                matched++;
            } else if (firstMismatchPos == -1) {
                firstMismatchPos = i + 1; // report as 1-indexed position
                origChar = original.charAt(i);
                typedChar = typed.charAt(i);
            }
        }
        double accuracy = ((double) matched / len) * 100;
        StringBuilder result = new StringBuilder();
        result.append("Matched: ").append(matched).append("/").append(len);
        result.append(" | Accuracy: ").append(String.format("%.2f", accuracy)).append("%");
        if (firstMismatchPos == -1) {
            result.append(" | No Mismatches");
        } else {
            result.append(" | First Mismatch at position ").append(firstMismatchPos)
                  .append(" ('").append(origChar).append("' vs '").append(typedChar).append("')");
        }
        System.out.println(result.toString());
    }
    public static void main(String[] args) {
        checkTypingAccuracy("hello world", "hello worlt");
        checkTypingAccuracy("coding", "coding");
    }
}