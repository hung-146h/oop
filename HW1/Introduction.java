/* *****************************************************************************
 *  Name:              Ada Lovelace
 *  Coursera User ID:  123456
 *  Last modified:     October 16, 1842
 **************************************************************************** */

public class Introduction {
    public static void main(String[] args) {
        System.out.println("Phan Văn Thái Hưng" + "\t"
                                   + "24022798" + "\t"
                                   + "K69I-CN2" + "\t"
                                   + "hung-146h" + "\t"
                                   + "hungphantoanlyhoa@gmail.com");

        for (int i = 9; i >= 1; i--) {
            String bottleWord = (i == 1) ? "bottle" : "bottles";
            System.out.println(i + " " + bottleWord + " of beer on the wall, "
                                       + i + " " + bottleWord + " of beer.");
            System.out.println("Take one down, pass it around,");
        }
        System.out.println("No more bottles of beer on the wall.");
    }
}

