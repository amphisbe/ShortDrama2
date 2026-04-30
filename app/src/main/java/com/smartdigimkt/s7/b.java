package com.smartdigimkt.s7;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class b implements a {
    private boolean b = false;
    private final Set<String> a = new CopyOnWriteArraySet();

    @Override // com.smartdigimkt.s7.a
    public void a(String... strArr) {
        for (String str : strArr) {
            this.a.remove(str);
        }
    }

    @Override // com.smartdigimkt.s7.a
    public void b(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        Collections.addAll(this.a, strArr);
    }

    @Override // com.smartdigimkt.s7.a
    public boolean e() {
        return this.b;
    }

    @Override // com.smartdigimkt.s7.a
    public boolean a(String str) {
        return this.a.contains(str);
    }

    @Override // com.smartdigimkt.s7.a
    public void a(boolean z) {
        this.b = z;
    }
}
