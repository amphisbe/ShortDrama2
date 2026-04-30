package com.smartdigimkt.j8;

import com.smartdigimkt.g8.b;
import com.smartdigimkt.g8.d;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class d implements com.smartdigimkt.g8.a {
    private static final String f = "d";
    private b a;
    private e b;
    private final com.smartdigimkt.g8.d c;
    private String d;
    private int e;

    private void c(String str) {
        b bVarA = a();
        if (bVarA != null) {
            bVarA.remove(str);
        }
    }

    @Override // com.smartdigimkt.g8.a
    public <V> void a(String str, V v) {
        com.smartdigimkt.g8.d dVar = this.c;
        if (dVar != null) {
            a(str, v, dVar.d());
        } else {
            a(str, v, 1);
        }
    }

    @Override // com.smartdigimkt.g8.a
    public <V> V b(String str, V v) {
        e eVar;
        if (b(str)) {
            return (V) c(str, v);
        }
        if (this.e == 0 && (eVar = this.b) != null) {
            return (V) eVar.b(str, v);
        }
        b bVar = this.a;
        if (bVar == null) {
            return v;
        }
        V v2 = (V) bVar.b(str, v);
        if (v2 != null && v2 != v) {
            return v2;
        }
        e eVar2 = this.b;
        if (eVar2 != null) {
            return (V) eVar2.b(str, v);
        }
        return null;
    }

    @Override // com.smartdigimkt.g8.a
    public void clear() {
        b bVar;
        if (this.e == 1 && (bVar = this.a) != null) {
            bVar.clear();
            return;
        }
        e eVar = this.b;
        if (eVar != null) {
            eVar.clear();
        }
    }

    @Override // com.smartdigimkt.g8.a
    public Map<String, Object> getAll() {
        b bVar;
        if (this.e == 1 && (bVar = this.a) != null) {
            return bVar.getAll();
        }
        e eVar = this.b;
        if (eVar != null) {
            return eVar.getAll();
        }
        return null;
    }

    public d(com.smartdigimkt.g8.d dVar) {
        this.c = dVar;
        a(dVar);
        dVar.d();
    }

    private <V> V c(String str, V v) {
        b bVarA = a();
        return bVarA != null ? (V) bVarA.b(str, v) : v;
    }

    @Override // com.smartdigimkt.g8.a
    public boolean contains(String str) {
        b bVar;
        if (b(str)) {
            return a(str);
        }
        if (this.e == 1 && (bVar = this.a) != null) {
            return bVar.contains(str);
        }
        e eVar = this.b;
        if (eVar != null) {
            return eVar.contains(str);
        }
        return false;
    }

    @Override // com.smartdigimkt.g8.a
    public void remove(String str) {
        b bVar;
        if (b(str)) {
            c(str);
            return;
        }
        if (this.e == 1 && (bVar = this.a) != null) {
            bVar.remove(str);
            return;
        }
        e eVar = this.b;
        if (eVar != null) {
            eVar.remove(str);
        }
    }

    @Override // com.smartdigimkt.g8.a
    public <V> void a(String str, V v, int i) {
        b bVar;
        if (b(str)) {
            b(str, v, i);
            return;
        }
        if (this.e == 1 && (bVar = this.a) != null) {
            bVar.a(str, v, i);
            return;
        }
        e eVar = this.b;
        if (eVar != null) {
            eVar.a(str, v, i);
        }
    }

    private boolean b(String str) {
        return com.smartdigimkt.g8.c.a().b(str) && "sdm_sdk".equals(this.d);
    }

    private <V> void b(String str, V v, int i) {
        b bVarA = a(i);
        if (bVarA != null) {
            bVarA.a(str, v);
        }
    }

    public void a(com.smartdigimkt.g8.d dVar) {
        this.d = dVar.b();
        this.e = dVar.c();
        this.a = c.a(dVar);
        this.b = c.c(dVar);
    }

    private b a(int i) {
        if (this.c == null) {
            return null;
        }
        return c.a(new d.b().a(this.c.a()).a(b.C0763b.q).a(this.c.c()).b(i).a());
    }

    private b a() {
        com.smartdigimkt.g8.d dVar = this.c;
        if (dVar != null) {
            return a(dVar.d());
        }
        return null;
    }

    private boolean a(String str) {
        b bVarA = a();
        return bVarA != null && bVarA.contains(str);
    }
}
