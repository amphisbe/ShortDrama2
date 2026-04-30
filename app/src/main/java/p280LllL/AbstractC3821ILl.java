package p280LllL;

import p016IiL.LlLI1;

/* JADX INFO: renamed from: 丨丨LllL.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class AbstractC3821ILl {
    public static byte IL1Iii(long j) {
        LlLI1.m418il((j >> 8) == 0, "out of range: %s", j);
        return (byte) j;
    }

    public static int ILil(byte b) {
        return b & 255;
    }
}
