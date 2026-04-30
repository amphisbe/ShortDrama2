package p016IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class I1I {
    public static boolean I1I(char c) {
        return c >= 'a' && c <= 'z';
    }

    public static int ILil(char c) {
        return (char) ((c | ' ') - 97);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m391IL(char c) {
        return c >= 'A' && c <= 'Z';
    }

    public static boolean IL1Iii(CharSequence charSequence, CharSequence charSequence2) {
        int iILil;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            char cCharAt2 = charSequence2.charAt(i);
            if (cCharAt != cCharAt2 && ((iILil = ILil(cCharAt)) >= 26 || iILil != ILil(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    public static String Ilil(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (m391IL(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (m391IL(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static String m392iILLL1(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (I1I(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (I1I(c)) {
                        charArray[i] = (char) (c ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static char m393lLi1LL(char c) {
        if (I1I(c)) {
            return (char) (c ^ ' ');
        }
        return c;
    }
}
