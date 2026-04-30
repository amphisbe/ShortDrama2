package com.smartdigimkt.m4;

import com.smartdigimkt.p4.f0;
import com.smartdigimkt.w3.a0;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class i {
    public final int a;
    public final a0[] b;
    public final g c;
    public final Object d;

    public boolean a(int i) {
        return this.b[i] != null;
    }

    public boolean a(i iVar) {
        if (iVar == null || iVar.c.a != this.c.a) {
            return false;
        }
        for (int i = 0; i < this.c.a; i++) {
            if (!a(iVar, i)) {
                return false;
            }
        }
        return true;
    }

    public i(a0[] a0VarArr, f[] fVarArr, Object obj) {
        this.b = a0VarArr;
        this.c = new g(fVarArr);
        this.d = obj;
        this.a = a0VarArr.length;
    }

    public boolean a(i iVar, int i) {
        return iVar != null && f0.a(this.b[i], iVar.b[i]) && f0.a(this.c.a(i), iVar.c.a(i));
    }
}
