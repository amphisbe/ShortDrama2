package p186ll;

import java.util.Map;
import p210IlL.lI11lLL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class ILil {
    public static String IL1Iii(boolean z, int i, int i2) {
        int i3 = i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? 0 : 80 : 64 : 48 : 32 : 16;
        if (z) {
            i3 |= 1;
        }
        if (i2 == 1) {
            i3 |= 2;
        } else if (i2 == 2) {
            i3 |= 4;
        }
        return String.valueOf(i3);
    }

    public static Map I1I() {
        return lI11lLL.m15742llI11I().m15748I11IIi();
    }

    public static Map ILil() {
        return lI11lLL.Li1l().m15748I11IIi();
    }
}
