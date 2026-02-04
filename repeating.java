public class hi {
	public static boolean check_num(int i) {
		int arr[] =new int[10];
		while(i!=0) {
			arr[i%10]++;
			i/=10;
		}
		for(int z:arr) {
			if(z>1) return false;
		} return true;
	}
	public static void main(String[] args) {
		int low=109;
		int high=123;
		int c=0;
		for(int i=low;i<=high;i++) {
			if(check_num(i)) {
				c++;
			}
		}
		System.out.println(c);
	}
}