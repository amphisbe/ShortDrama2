package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Df implements yf {
    public static final WeakHashMap g = new WeakHashMap();
    public final Af a;
    public final InterfaceC2513z5 b;
    public View c;
    public final ConcurrentHashMap d;
    public final WeakReference e;
    public EnumC2359pa f;

    public final void a(Bf insets, int i) {
        EnumC2359pa orientation = AbstractC2375qa.a(U3.g());
        Cf cf = (Cf) this.d.get(Integer.valueOf(i));
        if (cf == null) {
            cf = new Cf();
            this.d.put(Integer.valueOf(i), cf);
        }
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Bf bf = (Bf) cf.a.get(orientation);
        if (bf == null || !Intrinsics.areEqual(insets, bf)) {
            InterfaceC2513z5 interfaceC2513z5 = this.b;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("WindowInsetsHandler", "safeArea - New value, updating to KV store");
            }
            Intrinsics.checkNotNullParameter(orientation, "orientation");
            Intrinsics.checkNotNullParameter(insets, "insets");
            cf.a.put(orientation, insets);
            ConcurrentHashMap concurrentHashMap = this.d;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(concurrentHashMap.size()));
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                linkedHashMap.put(entry.getKey(), ((Cf) entry.getValue()).a());
            }
            U3.a(linkedHashMap);
        } else {
            InterfaceC2513z5 interfaceC2513z52 = this.b;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).a("WindowInsetsHandler", "SafeArea - Same value, no need to update");
            }
        }
        if (this.f != orientation) {
            this.f = orientation;
            Af af = this.a;
            Object obj = this.d.get(Integer.valueOf(i));
            Intrinsics.checkNotNull(obj);
            af.a(orientation, (Cf) obj);
        }
    }

    public Df(Activity activity, Af windowInsetListener, InterfaceC2513z5 interfaceC2513z5) {
        Window window;
        Intrinsics.checkNotNullParameter(windowInsetListener, "windowInsetListener");
        this.a = windowInsetListener;
        this.b = interfaceC2513z5;
        this.d = new ConcurrentHashMap();
        WeakReference weakReference = new WeakReference(activity);
        this.e = weakReference;
        if (!L3.a.F()) {
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("WindowInsetsHandler", "WindowInsetsHandler is not supported for this version");
                return;
            }
            return;
        }
        Activity activity2 = (Activity) weakReference.get();
        View decorView = (activity2 == null || (window = activity2.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            this.c = decorView;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("WindowInsetsHandler", "startListeningToInsets");
            }
            WeakHashMap weakHashMap = g;
            Object zfVar = weakHashMap.get(decorView);
            if (zfVar == null) {
                zfVar = new zf(decorView);
                weakHashMap.put(decorView, zfVar);
            }
            Intrinsics.checkNotNullParameter(this, "listener");
            ((zf) zfVar).a.add(this);
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("WindowInsetsHandler_INSTANCE", this + " created - " + weakHashMap.size());
            }
        }
    }

    public final void a() {
        View view = this.c;
        if (view != null) {
            WeakHashMap weakHashMap = g;
            zf zfVar = (zf) weakHashMap.get(view);
            if (zfVar != null) {
                Intrinsics.checkNotNullParameter(this, "listener");
                zfVar.a.remove(this);
                if (zfVar.a.isEmpty()) {
                    zfVar.a();
                    weakHashMap.remove(view);
                }
            }
            InterfaceC2513z5 interfaceC2513z5 = this.b;
            if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("WindowInsetsHandler_INSTANCE", this + " destroy - " + weakHashMap.size());
            }
        }
    }
}
