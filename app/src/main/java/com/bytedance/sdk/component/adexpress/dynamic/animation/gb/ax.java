package com.bytedance.sdk.component.adexpress.dynamic.animation.gb;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ax {
    private static volatile ax gb;

    public static ax gb() {
        if (gb == null) {
            synchronized (ax.class) {
                try {
                    if (gb == null) {
                        gb = new ax();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return gb;
    }

    private ax() {
    }

    public gq gb(View view, com.bytedance.sdk.component.adexpress.dynamic.gq.gb gbVar) {
        if (gbVar == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup) view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals(gbVar.id())) {
            return new Is(view, gbVar);
        }
        if ("translate".equals(gbVar.id())) {
            return new kf(view, gbVar);
        }
        if ("ripple".equals(gbVar.id())) {
            return new Ofk(view, gbVar);
        }
        if ("marquee".equals(gbVar.id())) {
            return new Czi(view, gbVar);
        }
        if ("waggle".equals(gbVar.id())) {
            return new YM(view, gbVar);
        }
        if ("shine".equals(gbVar.id())) {
            return new Rct(view, gbVar);
        }
        if ("swing".equals(gbVar.id())) {
            return new pn(view, gbVar);
        }
        if ("fade".equals(gbVar.id())) {
            return new gb(view, gbVar);
        }
        if ("rubIn".equals(gbVar.id())) {
            return new LQ(view, gbVar);
        }
        if ("rotate".equals(gbVar.id())) {
            return new id(view, gbVar);
        }
        if ("cutIn".equals(gbVar.id())) {
            return new cHk(view, gbVar);
        }
        if ("stretch".equals(gbVar.id())) {
            return new Db(view, gbVar);
        }
        if ("bounce".equals(gbVar.id())) {
            return new jK(view, gbVar);
        }
        return null;
    }
}
