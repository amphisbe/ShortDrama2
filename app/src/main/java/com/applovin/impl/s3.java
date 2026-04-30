package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class s3 {
    private final List a = Collections.synchronizedList(new ArrayList());

    public interface a {
        void a(v2 v2Var);
    }

    public void a(a aVar) {
        this.a.add(aVar);
    }

    public void a(v2 v2Var) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(v2Var);
        }
    }

    public void b(a aVar) {
        this.a.remove(aVar);
    }
}
