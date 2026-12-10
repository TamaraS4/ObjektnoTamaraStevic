package vezba8;

public class CollectionTest {

	public static void main(String[] args) {
		//zadatak 1/ nizovi
		int [] nizBrojeva = new int [5]; 
		//System.out.println(nizBrojeva [4]);
		nizBrojeva[0] = 4;
		nizBrojeva[1] = 5;
		nizBrojeva[2] = 6;
		nizBrojeva[3] = 7;
		nizBrojeva[4] = 8;

		//for(int i=0; i< nizBrojeva.length; i++) {
		//	System.out.println(nizBrojeva[i] + " ");
		//}
		
		//for (int i = nizBrojeva.length -1; i>= 0; i--) {
			//System.out.print(nizBrojeva [i] + " " );
		//}
		
		//Zadatak 2
		
		int[] drugiNiz = {1,2,3,4,5,6,7,8,9,10};
		for (int i = 0; i< drugiNiz.length; i++) {
			System.out.print(drugiNiz [i] *5 + " " );
			
		}
	}

}
