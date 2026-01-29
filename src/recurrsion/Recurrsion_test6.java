package recurrsion;

public class Recurrsion_test6 {			//interview question

	public static void main(String[] args) {
		
		String str="ABC";
		System.out.println(str.substring(0,0));
		permute(str,"");
	}
	static void permute(String s, String prefix)
	{
		if(s.isEmpty())
		{
			System.out.println(prefix);
			return;
		}
		for(int i=0; i<=s.length()-1; i++)
		{
			permute(s.substring(0, i)+s.substring(i+1),prefix+s.charAt(i));
		}
	}
	
}














//    static void perm(char[] a, int l) {
//        if (l == a.length - 1) {
//            System.out.println(a);
//            return;
//        }
//        for (int i = l; i < a.length; i++) {
//            swap(a, l, i);
//            perm(a, l + 1);
//            swap(a, l, i); // backtrack
//        }
//    }
//
//    static void swap(char[] a, int i, int j) {
//        char t = a[i]; a[i] = a[j]; a[j] = t;
//    }
//
//    public static void main(String[] args) {
//        char[] arr = {'A','B','C'};
//        perm(arr, 0);
//    }
//}