package com.smartdigimkt.m4;

import androidx.annotation.Nullable;
import com.smartdigimkt.j4.f0;
import com.smartdigimkt.w3.z;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class h {

    @Nullable
    private a a;

    public interface a {
        void a();
    }

    public abstract i a(z[] zVarArr, f0 f0Var) throws com.smartdigimkt.w3.g;

    public final void a(a aVar) {
        this.a = aVar;
    }

    public abstract void a(Object obj);

    public final void a() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
    }
}
