import java.util.Arrays;

public class GridIntegrity {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
                {"Name", "Age"},
                {"Arun", 21},
                {"Kumar", 22}
        };

        Object[][] sheet2 = {
                {"Name", "Age"},
                {"Arun", 21},
                {"Kumar", 22}
        };

        System.out.println("Sheets equal: " +
                areSheetsEqual(sheet1, sheet2));

        System.out.println("Sheet 1 digest: " +
                sheetDigest(sheet1));

        System.out.println("Sheet 2 digest: " +
                sheetDigest(sheet2));

        System.out.println("Digests equal: " +
                (sheetDigest(sheet1) == sheetDigest(sheet2)));
    }
}