import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

class Solution {
    public static int totalFruit(int[] fruits) {
        Map<Integer,Integer> m = new HashMap<>();
        int n = fruits.length;
        int left =0;
        int max = -1;
        for(int i=0;i<n;i++)
        {
            m.put(fruits[i],m.getOrDefault(fruits[i], 0) + 1);
            while(m.size()>2)
            {
                m.put(fruits[left],m.get(fruits[left]) - 1);
                if(m.get(fruits[left])==0) {
                    m.remove(fruits[left]);
                }
                left++;
            }
            max = Math.max(max,i-left + 1);
        }

        System.out.println(m);
        return max;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{3,3,3,1,2,1,1,2,3,3,4};
        int i = totalFruit(arr);
        System.out.println(i);
    }

}