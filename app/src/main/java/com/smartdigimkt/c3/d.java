package com.smartdigimkt.c3;

import android.text.TextUtils;
import com.smartdigimkt.c3.i;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class d implements i.d {
    private static String f = "DownLoadH5SourceListener";
    private ConcurrentMap<String, d> a;
    private n b;
    private CopyOnWriteArrayList<i.e> c;
    private String d;
    private String e;

    @Override // com.smartdigimkt.c3.i.d
    public void a() {
    }

    public void a(i.e eVar) {
        this.c.add(eVar);
    }

    public d(ConcurrentMap<String, d> concurrentMap, n nVar, i.e eVar, String str, String str2) {
        CopyOnWriteArrayList<i.e> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.c = copyOnWriteArrayList;
        this.a = concurrentMap;
        this.b = nVar;
        copyOnWriteArrayList.add(eVar);
        this.d = str;
        this.e = str2;
    }

    @Override // com.smartdigimkt.c3.i.d
    public void a(String str, String str2) {
        ConcurrentMap<String, d> concurrentMap;
        String str3;
        String message = "";
        try {
            concurrentMap = this.a;
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
            try {
                message = e.getMessage();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        if (concurrentMap == null) {
            for (i.e eVar : this.c) {
                if (eVar != null) {
                    eVar.b(str2, "mResDownloadingMap  is null");
                    this.c.remove(eVar);
                }
            }
            return;
        }
        if (concurrentMap.containsKey(this.e)) {
            this.a.remove(this.e);
        }
        if (!TextUtils.isEmpty(str)) {
            String strA = this.b.a(str2, str);
            if (TextUtils.isEmpty(strA)) {
                for (i.e eVar2 : this.c) {
                    if (eVar2 != null) {
                        eVar2.a(str2, "", false);
                        this.c.remove(eVar2);
                    }
                }
                return;
            }
            str3 = "data save failed:" + strA;
        } else {
            str3 = "response data is error";
        }
        message = str3;
        for (i.e eVar3 : this.c) {
            if (eVar3 != null) {
                eVar3.b(str2, message);
            }
        }
    }

    @Override // com.smartdigimkt.c3.i.d
    public void a(String str) {
        ConcurrentMap<String, d> concurrentMap;
        try {
            concurrentMap = this.a;
        } catch (Exception e) {
            if (com.smartdigimkt.b.b.a) {
                e.printStackTrace();
            }
            try {
                str = e.getMessage();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        if (concurrentMap == null) {
            for (i.e eVar : this.c) {
                if (eVar != null) {
                    eVar.b(this.d, "mResDownloadingMap  is null");
                    this.c.remove(eVar);
                }
            }
            return;
        }
        if (concurrentMap.containsKey(this.e)) {
            this.a.remove(this.e);
        }
        for (i.e eVar2 : this.c) {
            if (eVar2 != null) {
                eVar2.b(this.d, str);
                this.c.remove(eVar2);
            }
        }
    }
}
