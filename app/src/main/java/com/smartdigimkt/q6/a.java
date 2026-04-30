package com.smartdigimkt.q6;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.u6.d;
import com.smartdigimkt.u6.l;
import com.smartdigimkt.w6.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a {
    l b;
    protected int c;
    private final Object d;
    private final String a = "DirectlyAdRecord";
    private Map<String, String> e = new ConcurrentHashMap();
    private Map<String, j> f = new ConcurrentHashMap();

    public int a() {
        return 1;
    }

    public void a(String str, int i, int i2) {
        synchronized (this.d) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    j jVar = this.f.get(str);
                    if (jVar != null) {
                        jVar.f();
                    }
                    j jVarA = this.b.a(this.c, jVar, str, i, i2);
                    if (jVarA != null) {
                        if (com.smartdigimkt.m6.b.p().D()) {
                            jVarA.f();
                        }
                        this.f.put(str, jVarA);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<j> b() {
        return this.b.b(this.c);
    }

    public a(Context context) {
        this.b = l.a(d.a(context));
        Object obj = new Object();
        this.d = obj;
        this.c = a();
        synchronized (obj) {
            try {
                List<j> listA = this.b.a(this.c);
                if (!listA.isEmpty()) {
                    for (int i = 0; i < listA.size(); i++) {
                        j jVar = listA.get(i);
                        this.f.put(jVar.e(), jVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, long j) {
        synchronized (this.d) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    j jVar = this.f.get(str);
                    if (jVar != null) {
                        jVar.f();
                    }
                    j jVarA = this.b.a(this.c, jVar, str, j);
                    if (jVarA != null) {
                        if (com.smartdigimkt.m6.b.p().D()) {
                            jVarA.f();
                        }
                        this.f.put(str, jVarA);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str, String str2) {
        synchronized (this.d) {
            this.e.put(str, str2);
            this.b.c(str, this.c, str2);
        }
    }

    public List<j> a(List<String> list) {
        synchronized (this.d) {
            try {
                ArrayList arrayList = new ArrayList();
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < list.size(); i++) {
                        String str = list.get(i);
                        if (!TextUtils.isEmpty(str)) {
                            String str2 = this.e.get(str);
                            if (!TextUtils.isEmpty(str2)) {
                                j jVar = this.f.get(str2);
                                if (com.smartdigimkt.m6.b.p().D() && jVar != null) {
                                    jVar.f();
                                }
                                if (jVar != null && System.currentTimeMillis() < jVar.b()) {
                                    if (com.smartdigimkt.m6.b.p().D()) {
                                        jVar.c();
                                        jVar.a();
                                        jVar.b();
                                    }
                                    arrayList.add(jVar);
                                }
                            }
                        }
                    }
                    return arrayList;
                }
                return arrayList;
            } finally {
            }
        }
    }
}
