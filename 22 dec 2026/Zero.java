
public class Zero {

    public static void main(String[] args) {

        int[] arr = {0, 14, 0, 28, 9, 0, 35};

        int index = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {

                arr[index] = arr[i];

                index++;
            }
        }

        while (index < arr.length) {

            arr[index] = 0;

            index++;
        }

        System.out.print("Compacted Row: [");

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i]);

            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
