package com.smartdigimkt.e0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class f {
    protected e a;

    public e a() {
        return this.a;
    }

    public abstract List<e> b();

    public e a(ArrayList<e> arrayList, a aVar, String str) {
        e eVar = new e();
        eVar.a(aVar);
        eVar.a(str);
        arrayList.add(eVar);
        return eVar;
    }

    public f(String str) {
        e eVar = new e();
        eVar.a(str);
        eVar.a(a.AD_ROOT);
        List<e> listB = b();
        if (listB != null && listB.size() > 0) {
            eVar.a(listB);
        }
        this.a = eVar;
    }
}
