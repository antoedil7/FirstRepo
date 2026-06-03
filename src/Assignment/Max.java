package Assignment;

public class Max {

	public static void main(String[] args) {
		int arr[] = {5,3,9};
		int x = arr[0];
		for(int i = 0; i<arr.length; i++)
		{
			
			if (arr[i] > x)
			{
				x = arr[i];
			}
		}
        System.out.println(x);
}
}