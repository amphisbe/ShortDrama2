package com.smartdigimkt.f7;

import com.smartdigimkt.d7.d;
import com.smartdigimkt.d7.e;
import com.smartdigimkt.n8.l;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class a extends b {
    e i;
    InterfaceC0751a j;

    /* JADX INFO: renamed from: com.smartdigimkt.f7.a$a, reason: collision with other inner class name */
    public interface InterfaceC0751a {
        void a(e eVar);

        void a(e eVar, String str);
    }

    @Override // com.smartdigimkt.f7.b
    public void a(String str, String str2) {
    }

    @Override // com.smartdigimkt.f7.b
    public Map<String, String> e() {
        return null;
    }

    public a(e eVar) {
        super(eVar.b);
        this.i = eVar;
    }

    public void a(InterfaceC0751a interfaceC0751a) {
        this.j = interfaceC0751a;
    }

    @Override // com.smartdigimkt.f7.b
    public void b(String str, String str2) {
        InterfaceC0751a interfaceC0751a = this.j;
        if (interfaceC0751a != null) {
            interfaceC0751a.a(this.i, str2);
        }
    }

    @Override // com.smartdigimkt.f7.b
    public void d() {
        InterfaceC0751a interfaceC0751a = this.j;
        if (interfaceC0751a != null) {
            interfaceC0751a.a(this.i);
        }
    }

    @Override // com.smartdigimkt.f7.b
    public boolean a(InputStream inputStream) {
        d dVarC = d.c();
        e eVar = this.i;
        return dVarC.a(eVar.a, l.b(eVar.b), inputStream);
    }

    @Override // com.smartdigimkt.f7.b
    public void a(com.smartdigimkt.l7.d dVar) {
        com.smartdigimkt.l7.b.a().a(dVar, 4);
    }
}
