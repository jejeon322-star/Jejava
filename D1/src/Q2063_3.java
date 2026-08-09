// 중간값 구하기
import java.util.Arrays;
import java.util.Scanner;

class Q2063_3

{
	public static void main(String args[]) 
	{
		
		Scanner sc = new Scanner(System.in);

		
			///문제읽기
			/// N 입력받고 배열크기N인 배열입력받고
			/// 크기순서로 다시 재배열하고
			/// 항상 배열의크기가 홀수니까 N/2+1번째 거 가져오면될듯??????
			/// 
			///구현
			/// 0. 변수선언하고배열입력받게 N이랑 arr선언
			/// 1. N입력받고 for문으로 arr배열입력받기
			/// 
			/// 2. arr를 크기순으로 받기위해 새로 선언
			/// int min=0;선언
			/// >>>>for문 돌려서 배열이 min보다 작으면 arr[j]=arr[i]를 넣자
			/// min을 충분히 큰수로 해야되는데 배열값중에 제일 큰걸 대입할수있나?
			/// 배열의원소를 서로 크기비교해서 버블정렬 하듯이.. 어떻게하는건지모루게성 ㅠㅠ
			/// 
			/// 3. 그리고 거기에서 N/2+1번째 배열을 출력
			
			int N = sc.nextInt();
						
			int[] arr1 = new int[N];
			int min = 0;
					
			for (int i = 0; i<N; i++) {
				arr1[i] = sc.nextInt();
			}
			//배열입력받음
			System.out.println(Arrays.toString(arr1));
			
			int[] arr2 = new int [N];
			for(int j = 0; j<N; j++) {
				if(arr1[j] < arr1[j+1]) {
					min = arr1[j];
				}
				arr2[j] = min;
			}
			//arr2 배열이 크기순서대로 정렬됨
			
//			System.out.println(arr2);
			
			int ans = N/2+1;
			System.out.println(arr2[ans]);
			
			
			
			
		
	}
}