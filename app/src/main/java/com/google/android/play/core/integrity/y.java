package com.google.android.play.core.integrity;

import android.content.Context;
import p019IlILil.I11li1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class y implements ae {
    private Context a;

    private y() {
        throw null;
    }

    public /* synthetic */ y(aa aaVar) {
    }

    @Override // com.google.android.play.core.integrity.ae
    public final z b() {
        I11li1.IL1Iii(this.a, Context.class);
        return new z(this.a);
    }

    public final y a(Context context) {
        context.getClass();
        this.a = context;
        return this;
    }
}
