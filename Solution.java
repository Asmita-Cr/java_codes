public class Solution {
    public static void main(String[] args) {
        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();

        System.out.println(l1.hashCode());
        System.out.println(l2.hashCode());

        if (l1.hashCode() == l2.hashCode()) {
            System.out.println("Logger instances are same");
        } else {
            System.out.println("Logger instances are different");
        }
    }
}
