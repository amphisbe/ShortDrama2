package p147lI1Ll;

import p046LIIi.ILil;
import p135ii1LI1.IiL;

/* JADX INFO: renamed from: lI1丨Ll.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class lLi1LL extends I1I {

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static char[][] f31038i1;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public static char[][] f31039iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public static char[][] f16903ili11;

    static {
        char[] cArr = IiL.f16076lIiI;
        f31039iIilII1 = new char[][]{cArr};
        char[] cArr2 = IiL.f16079llL1ii;
        f31038i1 = new char[][]{cArr, cArr2};
        f16903ili11 = new char[][]{cArr2};
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static char[] m12871llL1ii(char[] cArr, int i) {
        char[] charArray;
        if (i < 10) {
            charArray = IiL.f16081l[i];
        } else {
            charArray = ("/" + String.valueOf(i)).toCharArray();
        }
        return ILil.m1954Ll1(cArr, charArray);
    }
}
