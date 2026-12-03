class Solution {
    public String convertToBase7(int num) {
        if (num == 0) {
            return "0";
        }

        boolean isNegative = num < 0;
        long value = Math.abs((long) num);
        StringBuilder sb = new StringBuilder();

        while (value > 0) {
            sb.append(value % 7);
            value /= 7;
        }

        if (isNegative) {
            sb.append('-');
        }

        return sb.reverse().toString();
    }
}
