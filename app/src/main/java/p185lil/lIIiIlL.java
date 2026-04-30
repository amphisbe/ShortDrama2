package p185lil;

/* JADX INFO: renamed from: l丨丨il.lIIiIlL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lIIiIlL extends iI {

    /* JADX INFO: renamed from: I1l丨, reason: contains not printable characters */
    public char[] f17933I1l;

    public lIIiIlL(char[] cArr, int i, int i2) {
        this(i, i2);
        this.f17933I1l = cArr;
    }

    /* JADX INFO: renamed from: 丨iIli1, reason: contains not printable characters */
    public static char[] m14163iIli1(char[] cArr, boolean z) {
        int i;
        char c;
        char c2;
        int length = cArr.length;
        int i2 = length - 1;
        if (z) {
            i2 = length - 2;
        }
        boolean z2 = true;
        if (length <= 1 || cArr[0] != '0') {
            i = 0;
        } else {
            i = 2;
            if ((length <= 2 || ((c2 = cArr[1]) != 'x' && c2 != 'X')) && (length <= 2 || ((c = cArr[1]) != 'b' && c != 'B'))) {
                i = 1;
            }
        }
        boolean z3 = false;
        boolean z4 = true;
        int i3 = i;
        while (true) {
            if (i3 >= length) {
                break;
            }
            char c3 = cArr[i3];
            if (c3 != '0') {
                if (c3 == '_') {
                    z3 = true;
                    break;
                }
                z4 = false;
            } else if (z4 && !z3 && i3 < i2) {
                z3 = true;
            }
            i3++;
        }
        if (!z3) {
            return cArr;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(cArr, 0, i);
        while (i < length) {
            char c4 = cArr[i];
            if (c4 != '0') {
                if (c4 != '_') {
                    z2 = false;
                    stringBuffer.append(c4);
                }
            } else if (!z2 || i >= i2) {
                stringBuffer.append(c4);
            }
            i++;
        }
        return stringBuffer.toString().toCharArray();
    }

    @Override // p185lil.iI
    /* JADX INFO: renamed from: Lil丨I丨 */
    public char[] mo14137LilI() {
        return this.f17933I1l;
    }

    public lIIiIlL(int i, int i2) {
        super(i, i2);
    }
}
