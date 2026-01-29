package patterns;

public class pattern30 {

	public static void main(String[] args) {
		
		
//		int n = 5;
//        for (int i = 1; i <= 2 * n - 1; i++) {
//            int spaces = Math.abs(n - i);
//            int stars = 2 * (n - spaces) - 1;
//
//            for (int j = 0; j < spaces; j++) System.out.print("  ");
//
//            for (int j = 0; j < stars; j++) {
//                if (j == 0 || j == stars - 1) System.out.print("* ");
//                else System.out.print("  ");
//            }
//            System.out.println();
//        }
		
		
		

		//or
		
//		int n = 5; // height of the upper half
//
//        // Upper half of the diamond
//        for (int i = 1; i <= n; i++) {
//            // Print leading spaces
//            for (int j = 1; j <= n - i; j++) {
//                System.out.print("  ");
//            }
//
//            // Print stars and inner spaces
//            for (int j = 1; j <= (2 * i - 1); j++) {
//                if (j == 1 || j == (2 * i - 1))
//                    System.out.print("* ");
//                else
//                    System.out.print("  ");
//            }
//            System.out.println();
//        }
//
//        // Lower half of the diamond
//        for (int i = n - 1; i >= 1; i--) {
//            // Print leading spaces
//            for (int j = 1; j <= n - i; j++) {
//                System.out.print("  ");
//            }
//
//            // Print stars and inner spaces
//            for (int j = 1; j <= (2 * i - 1); j++) {
//                if (j == 1 || j == (2 * i - 1))
//                    System.out.print("* ");
//                else
//                    System.out.print("  ");
//            }
//            System.out.println();
//      }
		
	}

}
