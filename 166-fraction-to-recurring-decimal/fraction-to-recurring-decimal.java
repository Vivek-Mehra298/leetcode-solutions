
class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        StringBuilder sb = new StringBuilder();
        HashMap<Long, Integer> map = new HashMap<>();

        if (numerator == 0) return "0";

        if ((numerator < 0) != (denominator < 0)) {
            sb.append("-");
        }

        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);

        long rem = num % den;
        long queo = num / den;

        sb.append(queo);

        if (rem == 0) return sb.toString();

        sb.append(".");

        while (rem != 0) {
            if (map.containsKey(rem)) {
                sb.insert(map.get(rem), "(");
                sb.append(")");
                break;
            }

            map.put(rem, sb.length());

            rem = rem * 10;

            queo = rem / den;
            sb.append(queo);

            rem = rem % den;
        }

        return sb.toString();
    }
}
