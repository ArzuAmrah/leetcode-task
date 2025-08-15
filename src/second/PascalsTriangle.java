package second;

import java.util.ArrayList;
import java.util.List;

public class PascalsTriangle {

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        // Pascal üçbucağının hər sətri üçün
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();

            // Hər sətirin elementi üçün
            for (int j = 0; j <= i; j++) {
                // Sətirin ilk və son elementi həmişə 1-dir
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    // Ortadakı elementlər yuxarıdakı sətrin iki elementi cəmi olur
                    int val = triangle.get(i - 1).get(j - 1) + triangle.get(i - 1).get(j);
                    row.add(val);
                }
            }

            // Sətiri üçbucağa əlavə et
            triangle.add(row);
        }

        return triangle;
    }

    // Test etmək üçün əsas metod
    public static void main(String[] args) {
        PascalsTriangle pt = new PascalsTriangle();
        List<List<Integer>> result = pt.generate(5);
        System.out.println(result);
    }
}
