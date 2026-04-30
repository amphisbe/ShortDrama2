package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
import com.inmobi.media.zf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class zf {
    public final ArrayList a;
    public final WeakReference b;

    public static final WindowInsets a(zf this$0, View view, WindowInsets windowInsets) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        if (!this$0.a.isEmpty()) {
            Iterator it = this$0.a.iterator();
            while (it.hasNext()) {
                Df df = (Df) ((yf) it.next());
                df.getClass();
                Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
                df.a.a(windowInsets);
                try {
                    Activity activity = (Activity) df.e.get();
                    if (!df.a.a()) {
                        InterfaceC2513z5 interfaceC2513z5 = df.b;
                        if (interfaceC2513z5 != null) {
                            ((A5) interfaceC2513z5).a("WindowInsetsHandler", "listener is not interested in computing insets, skipping");
                        }
                    } else if (activity == null) {
                        InterfaceC2513z5 interfaceC2513z52 = df.b;
                        if (interfaceC2513z52 != null) {
                            ((A5) interfaceC2513z52).b("WindowInsetsHandler", "Activity is null, skipping safeArea computation");
                        }
                    } else {
                        Bf bfB = B2.a(activity) ? AbstractC2361pc.b(windowInsets) : AbstractC2361pc.a(windowInsets);
                        Integer numF = U3.f();
                        int iIntValue = numF != null ? numF.intValue() : U3.a(windowInsets);
                        U3.a(Integer.valueOf(iIntValue));
                        df.a(bfB, iIntValue);
                    }
                } catch (Error e) {
                    InterfaceC2513z5 interfaceC2513z53 = df.b;
                    if (interfaceC2513z53 != null) {
                        ((A5) interfaceC2513z53).b("WindowInsetsHandler", "Error in getting safeArea " + e.getMessage());
                    }
                } catch (Exception e2) {
                    InterfaceC2513z5 interfaceC2513z54 = df.b;
                    if (interfaceC2513z54 != null) {
                        ((A5) interfaceC2513z54).a("WindowInsetsHandler", "Exception in getting safeArea", e2);
                    }
                }
            }
        }
        return windowInsets;
    }

    public zf(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = new ArrayList();
        this.b = new WeakReference(view);
        if (L3.a.F()) {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: i丨l.丨丨丨1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return zf.a(this.f30770IL1Iii, view2, windowInsets);
                }
            });
        }
    }

    public final void a() {
        View view;
        this.a.clear();
        if (!L3.a.F() || (view = (View) this.b.get()) == null) {
            return;
        }
        view.setOnApplyWindowInsetsListener(null);
    }
}
