package logical;

public class duplicateNum {
public static void main(String[] args) {
	
	int[] arr= { 11, 22, 33, 44, 55, 33 , 22, 11 , 22 } ;
	int count=0;
	for(int i=0;i<arr.length-1;i++) {
	for(int j=i+1;j<arr.length-1;j++) {
			if(arr[i]==arr[j])
				count++;
		}
		if(count==1)
			System.out.println(arr[i]);
		
	}
}
}
