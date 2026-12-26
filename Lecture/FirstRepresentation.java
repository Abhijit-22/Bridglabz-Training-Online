
public class FirstRepresentation {
    public static void main(String[] args) {

        int[] arr = {4, 7, 2, 7, 9, 2, 5};

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {

                    System.out.println("First Repeat Found: "
                            + arr[i] + " (at Position " + (i + 1) + ")");

                    return;
                }
            }
        }

        System.out.println("No Repeating Element Found");
    }
}
