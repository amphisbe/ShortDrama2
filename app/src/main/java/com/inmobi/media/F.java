package com.inmobi.media;

import com.inmobi.media.F;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class F extends Lambda implements Function0 {
    public final /* synthetic */ I a;

    public final void a() {
        I i = this.a;
        i.getClass();
        L3 l3 = L3.a;
        if (l3.A()) {
            GestureDetectorOnGestureListenerC2185ec view = i.a;
            H windowInsetListener = i.m;
            InterfaceC2513z5 interfaceC2513z5 = i.e;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(windowInsetListener, "windowInsetListener");
            Df listener = new Df(null, windowInsetListener, interfaceC2513z5);
            if (l3.F()) {
                listener.c = view;
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).a("WindowInsetsHandler", "startListeningToInsets");
                }
                WeakHashMap weakHashMap = Df.g;
                Object zfVar = weakHashMap.get(view);
                if (zfVar == null) {
                    zfVar = new zf(view);
                    weakHashMap.put(view, zfVar);
                }
                Intrinsics.checkNotNullParameter(listener, "listener");
                ((zf) zfVar).a.add(listener);
                if (interfaceC2513z5 != null) {
                    ((A5) interfaceC2513z5).a("WindowInsetsHandler_INSTANCE", listener + " created - " + weakHashMap.size());
                }
            } else if (interfaceC2513z5 != null) {
                ((A5) interfaceC2513z5).a("WindowInsetsHandler", "WindowInsetsHandler is not supported for this version");
            }
            i.l = listener;
        } else {
            InterfaceC2513z5 interfaceC2513z52 = i.e;
            if (interfaceC2513z52 != null) {
                ((A5) interfaceC2513z52).c("AdExposureTracker", "Cannot calculate curved areas for this Android OS");
            }
        }
        final I i2 = this.a;
        i2.k = i2.i.scheduleWithFixedDelay(new Runnable() { // from class: i丨l.丨iIli1
            @Override // java.lang.Runnable
            public final void run() {
                F.a(i2);
            }
        }, 0L, this.a.c, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(I i) {
        super(0);
        this.a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }

    public static final void a(I this$0) {
        InterfaceC2513z5 interfaceC2513z5;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Throwable thM11162exceptionOrNullimpl = Result.m11162exceptionOrNullimpl(C2.a(new E(this$0)));
        if (thM11162exceptionOrNullimpl == null || (interfaceC2513z5 = this$0.e) == null) {
            return;
        }
        ((A5) interfaceC2513z5).b("AdExposureTracker", "Error calculating exposure metrics - " + thM11162exceptionOrNullimpl.getMessage());
    }
}
