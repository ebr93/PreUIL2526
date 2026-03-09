

public class Asa {
    public static void main(String[] args) {
        String[] arr = {"Happy", "Valentine's", "Day", "to", "the", "World's", "Greatest", "CompSci", "Judges!!!"};

        outputMessage(arr);
        outputMessage(arr);
        outputMessage(arr);

        printLine(arr, 0); // your final original print
    }

    public static void outputMessage(String[] text) {
        for (int start = 0; start < text.length; start++) {
            printLine(text, start);
        }
    }

    // Prints one rotation starting at index "start"
    private static void printLine(String[] text, int start) {
        boolean first = true;

        // part 1: start -> end
        for (int i = start; i < text.length; i++) {
            if (!first) System.out.print(" ");
            System.out.print(text[i]);
            first = false;
        }

        // part 2: 0 -> start-1
        for (int i = 0; i < start; i++) {
            if (!first) System.out.print(" ");
            System.out.print(text[i]);
            first = false;
        }

        System.out.println();
    }
}