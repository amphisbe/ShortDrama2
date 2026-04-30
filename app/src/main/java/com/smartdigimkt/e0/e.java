package com.smartdigimkt.e0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class e {
    private a a;
    private String b;
    private e c;
    private List<e> d;

    public void a(a aVar) {
        this.a = aVar;
    }

    public String b() {
        return this.b;
    }

    public void a(String str) {
        this.b = str;
    }

    public void b(e eVar) {
        this.c = eVar;
    }

    public e c() {
        return this.c;
    }

    public a d() {
        return this.a;
    }

    public List<e> a() {
        return this.d;
    }

    public void a(e eVar) {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        eVar.b(this);
        this.d.add(eVar);
    }

    public void a(a aVar, String str) {
        e eVar = new e();
        eVar.a(aVar);
        eVar.a(str);
        a(eVar);
    }

    public void a(List<e> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<e> it = list.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }
}
