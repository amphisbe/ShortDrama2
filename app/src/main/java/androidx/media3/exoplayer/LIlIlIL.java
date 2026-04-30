package androidx.media3.exoplayer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract /* synthetic */ class LIlIlIL {
    public static void I1I(Renderer renderer) {
    }

    public static void IL1Iii(Renderer renderer) {
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m3114IL(Renderer renderer, float f, float f2) {
    }

    public static long ILil(Renderer renderer, long j, long j2) {
        if (renderer.getState() == 1) {
            if (renderer.isReady() || renderer.isEnded()) {
                return 1000000L;
            }
            return 10000L;
        }
        return 10000L;
    }
}
