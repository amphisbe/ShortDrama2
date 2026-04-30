package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.i7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC2244i7 {
    public static void a(Ab ab) {
        CopyOnWriteArrayList copyOnWriteArrayList = AbstractC2260j7.a;
        Objects.toString(ab);
        if (ab == null) {
            return;
        }
        try {
            for (WeakReference weakReference : AbstractC2260j7.a) {
                if (weakReference.get() == null || Intrinsics.areEqual(weakReference.get(), ab)) {
                    AbstractC2260j7.a.remove(weakReference);
                }
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
        }
    }
}
