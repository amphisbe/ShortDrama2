package com.inmobi.media;

import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2431u3 extends CustomTabsCallback {
    public final /* synthetic */ C2447v3 a;

    public C2431u3(C2447v3 c2447v3) {
        this.a = c2447v3;
    }

    @Override // androidx.browser.customtabs.CustomTabsCallback
    public final void onActivityLayout(int i, int i2, int i3, int i4, int i5, Bundle extras) {
        InterfaceC2175e2 interfaceC2175e2;
        Intrinsics.checkNotNullParameter(extras, "extras");
        super.onActivityLayout(i, i2, i3, i4, i5, extras);
        Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.k, "access$getLOG_TAG$cp(...)");
        C2271k2 c2271k2 = this.a.c;
        if (c2271k2 == null || (interfaceC2175e2 = (InterfaceC2175e2) c2271k2.i.get()) == null) {
            return;
        }
        interfaceC2175e2.a(i, i2, i3, i4, i5);
    }

    @Override // androidx.browser.customtabs.CustomTabsCallback
    public final void onNavigationEvent(int i, Bundle bundle) {
        super.onNavigationEvent(i, bundle);
        Intrinsics.checkNotNullExpressionValue(com.smartdigimkt.b0.a.k, "access$getLOG_TAG$cp(...)");
        C2271k2 c2271k2 = this.a.c;
        if (c2271k2 != null) {
            C2463w3 c2463w3 = c2271k2.g;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 6 && c2463w3.c == null) {
                            if (c2463w3.d == 4) {
                                c2463w3.c = Boolean.TRUE;
                            } else {
                                c2463w3.c = Boolean.FALSE;
                            }
                            if (Intrinsics.areEqual(c2463w3.c, Boolean.TRUE)) {
                                InterfaceC2175e2 interfaceC2175e2 = (InterfaceC2175e2) c2463w3.e.get();
                                if (interfaceC2175e2 != null) {
                                    interfaceC2175e2.a(F6.i, c2463w3.a, (Integer) 8003);
                                }
                                InterfaceC2175e2 interfaceC2175e22 = (InterfaceC2175e2) c2463w3.e.get();
                                if (interfaceC2175e22 != null) {
                                    interfaceC2175e22.c();
                                }
                            } else {
                                InterfaceC2175e2 interfaceC2175e23 = (InterfaceC2175e2) c2463w3.e.get();
                                if (interfaceC2175e23 != null) {
                                    interfaceC2175e23.a(F6.j, c2463w3.a, (Integer) 8005);
                                }
                            }
                        }
                    } else if (c2463w3.c == null) {
                        c2463w3.c = Boolean.FALSE;
                        InterfaceC2175e2 interfaceC2175e24 = (InterfaceC2175e2) c2463w3.e.get();
                        if (interfaceC2175e24 != null) {
                            interfaceC2175e24.a(F6.j, c2463w3.a, (Integer) 8004);
                        }
                    }
                } else if (c2463w3.c == null) {
                    c2463w3.c = Boolean.TRUE;
                    InterfaceC2175e2 interfaceC2175e25 = (InterfaceC2175e2) c2463w3.e.get();
                    if (interfaceC2175e25 != null) {
                        interfaceC2175e25.a(F6.i, c2463w3.a, (Integer) null);
                    }
                    InterfaceC2175e2 interfaceC2175e26 = (InterfaceC2175e2) c2463w3.e.get();
                    if (interfaceC2175e26 != null) {
                        interfaceC2175e26.c();
                    }
                }
            } else if (!c2463w3.b) {
                c2463w3.b = true;
                InterfaceC2175e2 interfaceC2175e27 = (InterfaceC2175e2) c2463w3.e.get();
                if (interfaceC2175e27 != null) {
                    interfaceC2175e27.a(F6.h, c2463w3.a, (Integer) null);
                }
            }
            c2463w3.d = i;
            if (i != 1) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            InterfaceC2175e2 interfaceC2175e28 = (InterfaceC2175e2) c2271k2.i.get();
                            if (interfaceC2175e28 != null) {
                                GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
                                interfaceC2175e28.a(Gb.a("IN_NATIVE_BROWSER", "onHidden"));
                            }
                            InterfaceC2175e2 interfaceC2175e29 = (InterfaceC2175e2) c2271k2.i.get();
                            if (interfaceC2175e29 != null) {
                                interfaceC2175e29.a();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    InterfaceC2175e2 interfaceC2175e210 = (InterfaceC2175e2) c2271k2.i.get();
                    if (interfaceC2175e210 != null) {
                        GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
                        interfaceC2175e210.a(Gb.a("IN_NATIVE_BROWSER", "onVisible"));
                    }
                    InterfaceC2175e2 interfaceC2175e211 = (InterfaceC2175e2) c2271k2.i.get();
                    if (interfaceC2175e211 != null) {
                        interfaceC2175e211.b();
                        return;
                    }
                    return;
                }
                InterfaceC2175e2 interfaceC2175e212 = (InterfaceC2175e2) c2271k2.i.get();
                if (interfaceC2175e212 != null) {
                    GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
                    interfaceC2175e212.a(Gb.a("IN_NATIVE_BROWSER", "onNavigatingAway"));
                    return;
                }
                return;
            }
            InterfaceC2175e2 interfaceC2175e213 = (InterfaceC2175e2) c2271k2.i.get();
            if (interfaceC2175e213 != null) {
                GestureDetectorOnGestureListenerC2185ec.Y0.getClass();
                interfaceC2175e213.a(Gb.a("IN_NATIVE_BROWSER", "onPageStart"));
            }
        }
    }
}
