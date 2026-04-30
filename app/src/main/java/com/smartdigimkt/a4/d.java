package com.smartdigimkt.a4;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.smartdigimkt.a4.b;
import com.smartdigimkt.a4.c;
import com.smartdigimkt.a4.e;
import com.smartdigimkt.a4.f;
import com.smartdigimkt.a4.i;
import com.smartdigimkt.a4.j;
import com.smartdigimkt.p4.f0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class d<T extends i> implements g<T>, b.c<T> {
    public static final String n = "PRCustomData";
    public static final int o = 0;
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 3;
    public static final int s = 3;
    private static final String t = "DefaultDrmSessionMgr";
    private final UUID a;
    private final j<T> b;
    private final n c;
    private final HashMap<String, String> d;
    private final c.a e;
    private final boolean f;
    private final int g;
    private final List<com.smartdigimkt.a4.b<T>> h;
    private final List<com.smartdigimkt.a4.b<T>> i;
    private Looper j;
    private int k;
    private byte[] l;
    volatile d<T>.HandlerC0700d m;

    @Deprecated
    public interface b extends com.smartdigimkt.a4.c {
    }

    public class c implements j.f<T> {
        private c() {
        }

        @Override // com.smartdigimkt.a4.j.f
        public void a(j<? extends T> jVar, byte[] bArr, int i, int i2, byte[] bArr2) {
            if (d.this.k == 0) {
                d.this.m.obtainMessage(i, bArr).sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.a4.d$d, reason: collision with other inner class name */
    public class HandlerC0700d extends Handler {
        public HandlerC0700d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            for (com.smartdigimkt.a4.b bVar : d.this.h) {
                if (bVar.b(bArr)) {
                    bVar.a(message.what);
                    return;
                }
            }
        }
    }

    public static final class e extends Exception {
        private e(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    @Deprecated
    public d(UUID uuid, j<T> jVar, n nVar, HashMap<String, String> map, Handler handler, com.smartdigimkt.a4.c cVar) {
        this(uuid, jVar, nVar, map);
        if (handler == null || cVar == null) {
            return;
        }
        a(handler, cVar);
    }

    @Deprecated
    public static d<k> a(n nVar, HashMap<String, String> map, Handler handler, com.smartdigimkt.a4.c cVar) throws o {
        d<k> dVarA = a(nVar, map);
        if (handler != null && cVar != null) {
            dVarA.a(handler, cVar);
        }
        return dVarA;
    }

    public final String b(String str) {
        return this.b.b(str);
    }

    public d(UUID uuid, j<T> jVar, n nVar, HashMap<String, String> map) {
        this(uuid, (j) jVar, nVar, map, false, 3);
    }

    @Deprecated
    public d(UUID uuid, j<T> jVar, n nVar, HashMap<String, String> map, Handler handler, com.smartdigimkt.a4.c cVar, boolean z) {
        this(uuid, jVar, nVar, map, z);
        if (handler == null || cVar == null) {
            return;
        }
        a(handler, cVar);
    }

    public static d<k> a(n nVar, HashMap<String, String> map) throws o {
        return a(com.smartdigimkt.w3.b.k1, nVar, map);
    }

    @Deprecated
    public static d<k> a(n nVar, String str, Handler handler, com.smartdigimkt.a4.c cVar) throws o {
        d<k> dVarA = a(nVar, str);
        if (handler != null && cVar != null) {
            dVarA.a(handler, cVar);
        }
        return dVarA;
    }

    public d(UUID uuid, j<T> jVar, n nVar, HashMap<String, String> map, boolean z) {
        this(uuid, jVar, nVar, map, z, 3);
    }

    @Deprecated
    public d(UUID uuid, j<T> jVar, n nVar, HashMap<String, String> map, Handler handler, com.smartdigimkt.a4.c cVar, boolean z, int i) {
        this(uuid, jVar, nVar, map, z, i);
        if (handler == null || cVar == null) {
            return;
        }
        a(handler, cVar);
    }

    public static d<k> a(n nVar, String str) throws o {
        HashMap map;
        if (TextUtils.isEmpty(str)) {
            map = null;
        } else {
            map = new HashMap();
            map.put("PRCustomData", str);
        }
        return a(com.smartdigimkt.w3.b.f29319l1, nVar, (HashMap<String, String>) map);
    }

    public d(UUID uuid, j<T> jVar, n nVar, HashMap<String, String> map, boolean z, int i) {
        com.smartdigimkt.p4.a.a(uuid);
        com.smartdigimkt.p4.a.a(jVar);
        com.smartdigimkt.p4.a.a(!com.smartdigimkt.w3.b.f29318i1.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.a = uuid;
        this.b = jVar;
        this.c = nVar;
        this.d = map;
        this.e = new c.a();
        this.f = z;
        this.g = i;
        this.k = 0;
        this.h = new ArrayList();
        this.i = new ArrayList();
        if (z) {
            jVar.a("sessionSharing", "enable");
        }
        jVar.a(new c());
    }

    @Deprecated
    public static d<k> a(UUID uuid, n nVar, HashMap<String, String> map, Handler handler, com.smartdigimkt.a4.c cVar) throws o {
        d<k> dVarA = a(uuid, nVar, map);
        if (handler != null && cVar != null) {
            dVarA.a(handler, cVar);
        }
        return dVarA;
    }

    public static d<k> a(UUID uuid, n nVar, HashMap<String, String> map) throws o {
        return new d<>(uuid, (j) l.a(uuid), nVar, map, false, 3);
    }

    public final void a(Handler handler, com.smartdigimkt.a4.c cVar) {
        this.e.a(handler, cVar);
    }

    public final void a(com.smartdigimkt.a4.c cVar) {
        this.e.a(cVar);
    }

    public final void a(String str, String str2) {
        this.b.a(str, str2);
    }

    public final byte[] a(String str) {
        return this.b.a(str);
    }

    public final void a(String str, byte[] bArr) {
        this.b.a(str, bArr);
    }

    public void a(int i, byte[] bArr) {
        com.smartdigimkt.p4.a.b(this.h.isEmpty());
        if (i == 1 || i == 3) {
            com.smartdigimkt.p4.a.a(bArr);
        }
        this.k = i;
        this.l = bArr;
    }

    @Override // com.smartdigimkt.a4.g
    public boolean a(@NonNull com.smartdigimkt.a4.e eVar) {
        if (this.l != null) {
            return true;
        }
        if (a(eVar, this.a, true) == null) {
            if (eVar.d != 1 || !eVar.a(0).a(com.smartdigimkt.w3.b.f29318i1)) {
                return false;
            }
            Objects.toString(this.a);
        }
        String str = eVar.c;
        if (str == null || "cenc".equals(str)) {
            return true;
        }
        return !("cbc1".equals(str) || "cbcs".equals(str) || "cens".equals(str)) || f0.a >= 25;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.smartdigimkt.a4.d$a] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.smartdigimkt.a4.b, com.smartdigimkt.a4.f<T extends com.smartdigimkt.a4.i>] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.smartdigimkt.a4.b] */
    @Override // com.smartdigimkt.a4.g
    public com.smartdigimkt.a4.f<T> a(Looper looper, com.smartdigimkt.a4.e eVar) {
        e.b bVar;
        ?? r2;
        Looper looper2 = this.j;
        com.smartdigimkt.p4.a.b(looper2 == null || looper2 == looper);
        if (this.h.isEmpty()) {
            this.j = looper;
            if (this.m == null) {
                this.m = new HandlerC0700d(looper);
            }
        }
        com.smartdigimkt.a4.b<T> bVar2 = 0;
        bVar2 = 0;
        if (this.l == null) {
            e.b bVarA = a(eVar, this.a, false);
            if (bVarA == null) {
                e eVar2 = new e(this.a);
                this.e.a(eVar2);
                return new h(new f.a(eVar2));
            }
            bVar = bVarA;
        } else {
            bVar = null;
        }
        if (!this.f) {
            if (!this.h.isEmpty()) {
                bVar2 = this.h.get(0);
            }
        } else {
            byte[] bArr = bVar != null ? bVar.e : null;
            Iterator<com.smartdigimkt.a4.b<T>> it = this.h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.smartdigimkt.a4.b<T> next = it.next();
                if (next.a(bArr)) {
                    bVar2 = next;
                    break;
                }
            }
        }
        if (bVar2 == 0) {
            com.smartdigimkt.a4.b<T> bVar3 = new com.smartdigimkt.a4.b<>(this.a, this.b, this, bVar, this.k, this.l, this.d, this.c, looper, this.e, this.g);
            this.h.add(bVar3);
            r2 = bVar3;
        } else {
            r2 = bVar2;
        }
        ((com.smartdigimkt.a4.b) r2).a();
        return (com.smartdigimkt.a4.f<T>) r2;
    }

    @Override // com.smartdigimkt.a4.g
    public void a(com.smartdigimkt.a4.f<T> fVar) {
        if (fVar instanceof h) {
            return;
        }
        com.smartdigimkt.a4.b<T> bVar = (com.smartdigimkt.a4.b) fVar;
        if (bVar.l()) {
            this.h.remove(bVar);
            if (this.i.size() > 1 && this.i.get(0) == bVar) {
                this.i.get(1).k();
            }
            this.i.remove(bVar);
        }
    }

    @Override // com.smartdigimkt.a4.b.c
    public void a(com.smartdigimkt.a4.b<T> bVar) {
        this.i.add(bVar);
        if (this.i.size() == 1) {
            bVar.k();
        }
    }

    @Override // com.smartdigimkt.a4.b.c
    public void a() {
        Iterator<com.smartdigimkt.a4.b<T>> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().j();
        }
        this.i.clear();
    }

    @Override // com.smartdigimkt.a4.b.c
    public void a(Exception exc) {
        Iterator<com.smartdigimkt.a4.b<T>> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().c(exc);
        }
        this.i.clear();
    }

    private static e.b a(com.smartdigimkt.a4.e eVar, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(eVar.d);
        for (int i = 0; i < eVar.d; i++) {
            e.b bVarA = eVar.a(i);
            if ((bVarA.a(uuid) || (com.smartdigimkt.w3.b.j1.equals(uuid) && bVarA.a(com.smartdigimkt.w3.b.f29318i1))) && (bVarA.e != null || z)) {
                arrayList.add(bVarA);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (com.smartdigimkt.w3.b.k1.equals(uuid)) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                e.b bVar = (e.b) arrayList.get(i2);
                int iC = bVar.a() ? com.smartdigimkt.c4.h.c(bVar.e) : -1;
                int i3 = f0.a;
                if ((i3 < 23 && iC == 0) || (i3 >= 23 && iC == 1)) {
                    return bVar;
                }
            }
        }
        return (e.b) arrayList.get(0);
    }
}
