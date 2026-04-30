package com.inmobi.media;

import android.media.MediaPlayer;
import kotlin.Unit;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class G8 extends MediaPlayer {
    public static final Object d = new Object();
    public static G8 e;
    public static int f;
    public int a;
    public int b;
    public G8 c;

    public final void a() {
        if (3 == this.a) {
            return;
        }
        synchronized (d) {
            try {
                int i = f;
                if (i < 5) {
                    this.c = e;
                    e = this;
                    f = i + 1;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
