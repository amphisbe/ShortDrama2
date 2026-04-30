package com.bumptech.glide.manager;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import p039L11.llliI;
import p048LIl.Ll1;

/* JADX INFO: renamed from: com.bumptech.glide.manager.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class L11I implements InterfaceC1843il {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Set f24937IL1Iii = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public volatile boolean f24938ILil;

    /* JADX INFO: renamed from: com.bumptech.glide.manager.L丨1丨1丨I$IL1Iii */
    public class IL1Iii implements ViewTreeObserver.OnDrawListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ View f4593ill;

        /* JADX INFO: renamed from: com.bumptech.glide.manager.L丨1丨1丨I$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class RunnableC0181IL1Iii implements Runnable {

            /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
            public final /* synthetic */ ViewTreeObserver.OnDrawListener f4595ill;

            public RunnableC0181IL1Iii(ViewTreeObserver.OnDrawListener onDrawListener) {
                this.f4595ill = onDrawListener;
            }

            @Override // java.lang.Runnable
            public void run() {
                llliI.ILil().m1301IiL();
                L11I.this.f24938ILil = true;
                L11I.ILil(IL1Iii.this.f4593ill, this.f4595ill);
                L11I.this.f24937IL1Iii.clear();
            }
        }

        public IL1Iii(View view) {
            this.f4593ill = view;
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Ll1.m2073lL(new RunnableC0181IL1Iii(this));
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC1843il
    public void IL1Iii(Activity activity) {
        if (!this.f24938ILil && this.f24937IL1Iii.add(activity)) {
            View decorView = activity.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new IL1Iii(decorView));
        }
    }

    public static void ILil(View view, ViewTreeObserver.OnDrawListener onDrawListener) {
        view.getViewTreeObserver().removeOnDrawListener(onDrawListener);
    }
}
