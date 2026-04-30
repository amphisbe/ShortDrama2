package com.inmobi.media;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class X7 implements ff {
    public final Rect a = new Rect();

    @Override // com.inmobi.media.ff
    public final boolean a(View rootView, View adView, int i) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(adView, "adView");
        return true;
    }

    @Override // com.inmobi.media.ff
    public final boolean a(View view, View view2, int i, Object obj) {
        G8 mediaPlayer;
        if (!(obj instanceof T7) || ((T7) obj).t) {
            return false;
        }
        if ((!(view2 instanceof C2294l9) || (mediaPlayer = ((C2294l9) view2).getMediaPlayer()) == null || 3 == mediaPlayer.a) && view2 != null && view2.isShown()) {
            if ((view != null ? view.getParent() : null) == null || !view2.getGlobalVisibleRect(this.a)) {
                return false;
            }
            long jHeight = ((long) this.a.height()) * ((long) this.a.width());
            long width = ((long) view.getWidth()) * ((long) view.getHeight());
            if (width > 0 && ((long) 100) * jHeight >= ((long) i) * width) {
                return true;
            }
        }
        return false;
    }
}
