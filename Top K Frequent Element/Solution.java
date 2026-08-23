import java.util.*;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Top K elements");
		int nums[] = {1,1,1,2,2,3,3,3,3,3,3,3,1};
		int k = 2;
		
        //Add frequency in Hashmap
		HashMap<Integer, Integer> hm=new HashMap<>();
		int res[]=new int[k];
		for(int num: nums){
		    hm.put(num,hm.getOrDefault(num, 0)+1);
		}
		
        // create a bucket of keys for frequency
		List<Integer> bucket[]=new List[nums.length+1];
		for(int key: hm.keySet()){
		    int freq=hm.get(key);
		    if(bucket[freq]==null){
		        bucket[freq]=new ArrayList<>();
		    }   
		    bucket[freq].add(key);
		}
		
		
		
        // Traverse from back and fetch the top K elemenets
		int j=0;
		for(int i=bucket.length-1;i>=0 && j<k;i--){
		    if(bucket[i]!=null){
		        for(int x: bucket[i]){
		            res[j]=x;
		            j++;
		        }
		    }
		}
		
        //Print Top K elements
		for(int x: res){
		    System.out.println(x);
		}
	}
}
