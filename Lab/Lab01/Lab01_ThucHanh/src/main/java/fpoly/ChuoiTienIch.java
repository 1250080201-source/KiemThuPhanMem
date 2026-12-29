package fpoly;

public class ChuoiTienIch {

    public String daoNguoc(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public boolean laDoiXung(String s) {
        String lower = s.toLowerCase();
        return lower.equals(daoNguoc(lower));
    }

    public int demNguyenAm(String s) {
        int count = 0;
        String lower = s.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if ("aeiouy".indexOf(c) >= 0) {
                count++;
            }
        }
        return count;
    }
}
