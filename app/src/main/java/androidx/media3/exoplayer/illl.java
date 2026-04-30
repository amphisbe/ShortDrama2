package androidx.media3.exoplayer;

import androidx.media3.exoplayer.RendererCapabilities;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract /* synthetic */ class illl {
    public static int I1I(int i) {
        return Ilil(i, 0, 0, 0);
    }

    public static void IL1Iii(RendererCapabilities rendererCapabilities) {
    }

    public static void ILil(RendererCapabilities rendererCapabilities, RendererCapabilities.Listener listener) {
    }

    public static int Ilil(int i, int i2, int i3, int i4) {
        return m3273iILLL1(i, i2, i3, 0, 128, i4);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m3273iILLL1(int i, int i2, int i3, int i4, int i5, int i6) {
        return i | i2 | i3 | i4 | i5 | i6;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static int m3275lLi1LL(int i, int i2, int i3, int i4, int i5) {
        return m3273iILLL1(i, i2, i3, i4, i5, 0);
    }

    public static int ILL(int i) {
        return i & 7;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m3269IL(int i, int i2, int i3) {
        return m3273iILLL1(i, i2, i3, 0, 128, 0);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static int m3270IiL(int i) {
        return i & 24;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static int m3271Ll1(int i) {
        return i & 64;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static int m3272L11I(int i) {
        return i & RendererCapabilities.AUDIO_OFFLOAD_SUPPORT_MASK;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static int m3274lIiI(int i) {
        return i & 32;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static int m3276il(int i) {
        return i & RendererCapabilities.DECODER_SUPPORT_MASK;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static boolean m3268ILl(int i, boolean z) {
        int iILL = ILL(i);
        if (iILL != 4) {
            if (!z || iILL != 3) {
                return false;
            }
            return true;
        }
        return true;
    }
}
