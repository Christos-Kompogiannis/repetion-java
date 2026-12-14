package gr.aueb.cf;

/**
 * Εκτυπώνει μία σκάλα με # που είναι
 * right aligned. πχ αν το ύψος της σκάλας είναι 4
 * τότε η έξοδος θα είναι:
 *     #
 *    ##
 *   ###
 *  ####
 */
public class StairCase {

    public static void main(String[] args) {
        printStair(8);
    }

    public static void printStair(int n) {
        for (int i = 1; i <= n; i++) {
            // print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // print hashes
            for (int k = 1; k <= i; k++) {
                System.out.print("#");
            }
            System.out.println();
        }
    }

}
