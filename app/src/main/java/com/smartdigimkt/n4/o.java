package com.smartdigimkt.n4;

import android.content.Context;
import com.smartdigimkt.n4.h;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class o implements h.a {
    private final Context a;
    private final a0<? super h> b;
    private final h.a c;

    public o(Context context, String str) {
        this(context, str, (a0<? super h>) null);
    }

    public o(Context context, String str, a0<? super h> a0Var) {
        this(context, a0Var, new q(str, a0Var));
    }

    @Override // com.smartdigimkt.n4.h.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public n a() {
        return new n(this.a, this.b, this.c.a());
    }

    public o(Context context, a0<? super h> a0Var, h.a aVar) {
        this.a = context.getApplicationContext();
        this.b = a0Var;
        this.c = aVar;
    }
}
