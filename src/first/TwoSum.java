package first;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {


    public static int [] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int differecnce = target - nums[i];
            if (map.containsKey(differecnce)) {
                return new int[]{map.get(differecnce), i};
            }
            map.put(nums[i], i);
        }

        return null;
    }
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int [] result = twoSum(nums, target);


        if(result!=null){
            System.out.println( "Indeksler" + " " + result[0]+" " + result[1]);
        }else  {
            System.out.println("Ədəd tapılmadı");
        }

    }
}
