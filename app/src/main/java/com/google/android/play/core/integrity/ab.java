package com.google.android.play.core.integrity;

import android.content.Context;
import p019IlILil.I11li1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class ab implements ba {
    private Context a;

    private ab() {
        throw null;
    }

    public /* synthetic */ ab(ad adVar) {
    }

    @Override // com.google.android.play.core.integrity.ba
    public final ac b() {
        I11li1.IL1Iii(this.a, Context.class);
        return new ac(this.a);
    }

    public final ab a(Context context) {
        context.getClass();
        this.a = context;
        return this;
    }
}
