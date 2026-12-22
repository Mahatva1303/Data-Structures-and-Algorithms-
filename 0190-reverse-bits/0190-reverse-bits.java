class Solution {
    public static int reversing(int x) {
        String bits = Integer.toBinaryString(x);
        while (bits.length() < 32) {
            bits = "0" + bits;
        }
        String reversed = "";
        for (int i = bits.length() - 1; i >= 0; i--) {
            reversed += bits.charAt(i);
        }
        int converted = Integer.parseUnsignedInt(reversed, 2);
        return converted;
    }
    public int reverseBits(int n) {
        int result = reversing(n);
        return result;
    }
}

