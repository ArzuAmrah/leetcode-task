package second;

import java.util.ArrayList;
import java.util.List;

public class PascalsTriangle2 {

    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        row.add(1); // ilk element həmişə 1

        for (int i = 1; i <= rowIndex; i++) {
            // sətiri sonundan başlayaraq yenilə
            for (int j = i - 1; j > 0; j--) {
                row.set(j, row.get(j) + row.get(j - 1));
            }
            row.add(1); // sətirin sonuna 1 əlavə et
        }

        return row;
    }

    // Test üçün əsas metod
    public static void main(String[] args) {
        PascalsTriangle2 pt = new PascalsTriangle2();

        System.out.println(pt.getRow(0)); // [1]
        System.out.println(pt.getRow(1)); // [1, 1]
        System.out.println(pt.getRow(3)); // [1, 3, 3, 1]
    }
}
