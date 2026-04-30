package p016IiL;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: IiL丨丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class IL implements llL1ii {

    /* JADX INFO: renamed from: IiL丨丨.I丨L$I1I */
    public static final class I1I extends ILil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final char f300ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final char f301;

        @Override // p016IiL.IL
        /* JADX INFO: renamed from: iI丨LLL1 */
        public boolean mo406iILLL1(char c) {
            return this.f300ill <= c && c <= this.f301;
        }

        public String toString() {
            return "CharMatcher.inRange('" + IL.m404il(this.f300ill) + "', '" + IL.m404il(this.f301) + "')";
        }

        public I1I(char c, char c2) {
            boolean z;
            if (c2 >= c) {
                z = true;
            } else {
                z = false;
            }
            LlLI1.m409IL(z);
            this.f300ill = c;
            this.f301 = c2;
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.I丨L$IL1Iii */
    public static final class IL1Iii extends lLi1LL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public static final IL f302 = new IL1Iii();

        public IL1Iii() {
            super("CharMatcher.ascii()");
        }

        @Override // p016IiL.IL
        /* JADX INFO: renamed from: iI丨LLL1 */
        public boolean mo406iILLL1(char c) {
            return c <= 127;
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.I丨L$ILil */
    public static abstract class ILil extends IL {
        @Override // p016IiL.llL1ii
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.ILil((Character) obj);
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.I丨L$I丨L, reason: invalid class name and collision with other inner class name */
    public static final class C0012IL extends ILil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final char f303ill;

        @Override // p016IiL.IL
        /* JADX INFO: renamed from: iI丨LLL1 */
        public boolean mo406iILLL1(char c) {
            return c == this.f303ill;
        }

        public String toString() {
            return "CharMatcher.is('" + IL.m404il(this.f303ill) + "')";
        }

        public C0012IL(char c) {
            this.f303ill = c;
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.I丨L$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 extends lLi1LL {

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public static final IL f304 = new iILLL1();

        @Override // p016IiL.IL
        /* JADX INFO: renamed from: iI丨LLL1 */
        public boolean mo406iILLL1(char c) {
            return false;
        }

        public iILLL1() {
            super("CharMatcher.none()");
        }

        @Override // p016IiL.IL
        public int Ilil(CharSequence charSequence, int i) {
            LlLI1.iIi1(i, charSequence.length());
            return -1;
        }

        @Override // p016IiL.IL
        /* JADX INFO: renamed from: I丨iL */
        public boolean mo405IiL(CharSequence charSequence) {
            if (charSequence.length() == 0) {
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: IiL丨丨.I丨L$l丨Li1LL, reason: invalid class name */
    public static abstract class lLi1LL extends ILil {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final String f305ill;

        public final String toString() {
            return this.f305ill;
        }

        public lLi1LL(String str) {
            this.f305ill = (String) LlLI1.m416llL1ii(str);
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m404il(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = AbstractJsonLexerKt.UNICODE_ESC;
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract boolean mo406iILLL1(char c);

    public static IL I1I() {
        return IL1Iii.f302;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL m401IL(char c, char c2) {
        return new I1I(c, c2);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static IL m402L11I() {
        return iILLL1.f304;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL m403lLi1LL(char c) {
        return new C0012IL(c);
    }

    public boolean ILil(Character ch) {
        return mo406iILLL1(ch.charValue());
    }

    public int Ilil(CharSequence charSequence, int i) {
        int length = charSequence.length();
        LlLI1.iIi1(i, length);
        while (i < length) {
            if (mo406iILLL1(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean mo405IiL(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!mo406iILLL1(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }
}
