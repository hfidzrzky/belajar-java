// slide 20
// membuat string builder

package pertemuan5_6;

public class BelajarStringBuilder {
    public static void main(String[] args) {
        String numbers = "0123456789";

        StringBuilder sb = new StringBuilder(numbers);

        System.out.println(sb.substring(3));
        System.out.println(sb.substring(4, 8));
        System.out.println(sb.replace(3, 5, "ABCDE")); 

        sb = new StringBuilder(numbers);
        System.out.println(sb.reverse()); 
        sb.reverse();

        sb = new StringBuilder(numbers);
        System.out.println(sb.delete(5, 9)); 
        System.out.println(sb.deleteCharAt(1)); 
        System.out.println(sb.insert(1, "One"));
    }
}