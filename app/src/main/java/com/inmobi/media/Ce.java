package com.inmobi.media;

import com.inmobi.media.Ce;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Ce implements InterfaceC2238i1 {
    public static final void b(boolean z) {
        if (z) {
            De.a(De.a);
        } else {
            De.a();
        }
    }

    public final void a(final boolean z) {
        Uc.a(z);
        Uc.a(new Runnable() { // from class: i丨l.LIiiILi
            @Override // java.lang.Runnable
            public final void run() {
                Ce.b(z);
            }
        });
    }
}
