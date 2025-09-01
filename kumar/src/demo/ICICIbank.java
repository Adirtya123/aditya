package demo;
import java.util.*;

public class ICICIbank {
	public void search(int acc_no) {
		System.out.println("account searched by acc_no" + acc_no);
	}
	public void search(int acc_no , String acc_name) {
		System.out.println("account searched by acc_no &  acc_name" + acc_no + " " + acc_name );
	
	}
	public void search(int acc_no , String pan_no, String acc_name) {
		System.out.println("account searched by acc_no ,  pan_no  &  acc_name" + acc_no + " " + pan_no + " "  + acc_name );
	}
	public static void main(String[] args) {
		ICICIbank Ib = new ICICIbank();
		System.out.println("press 1  to search account by acc_no");
		System.out.println("press 2  to search account by acc_no & acc_name");
		System.out.println("press 3  to search account by acc_no & acc_name & pan_no");
		Scanner sc = new Scanner (System.in);
		int num = sc.nextInt();
		if (num == 1) {
			System.out.println("Enter acc_no");
			int acc_no = sc.nextInt();
			Ib .search(acc_no);
		}
		else if (num ==2) {
			System.out.println("Enter acc_no & acc_name");
			int acc_no = sc.nextInt();
			sc.nextLine(); 
			String acc_name = sc.nextLine();
			Ib.search(acc_no , acc_name);
		}
		else if (num == 3) {
			System.out.println("Enter acc_no & pan_no & acc_name");
			int acc_no = sc.nextInt();
			sc.nextLine();
			String pan_no = sc.nextLine();
			String acc_name = sc.nextLine();
			Ib.search(acc_no , pan_no , acc_name);
			
		}
		else {

			System.out.println("Enter a correct acc_no");
			
		}
		
	}
}

	
	

