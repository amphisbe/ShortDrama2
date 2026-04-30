package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.y8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class ViewOnAttachStateChangeListenerC2500y8 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ D8 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ C2164d8 c;

    public ViewOnAttachStateChangeListenerC2500y8(D8 d8, ArrayList arrayList, C2164d8 c2164d8) {
        this.a = d8;
        this.b = arrayList;
        this.c = c2164d8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.a.l.a(this.b);
        T7 t7 = this.a.b;
        C2164d8 c2164d8A = t7.a(t7.b, this.c);
        C2164d8 c2164d8 = this.c;
        T7 t72 = this.a.b;
        if (c2164d8A == null) {
            c2164d8A = c2164d8;
        }
        c2164d8.a("creativeView", t72.a(c2164d8A), (L7) null, this.a.f);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.removeOnAttachStateChangeListener(this);
        C2123b1 c2123b1 = this.a.l;
        ArrayList arrayList = this.b;
        c2123b1.getClass();
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C2106a1) it.next()).a.cancel();
        }
        c2123b1.b.removeAll(arrayList);
    }
}
