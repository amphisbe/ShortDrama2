package p139il1Li;

import com.smartdigimkt.o0.b;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: i丨l1Li.I丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f30778I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30779IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30780ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Map f30781Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Map f16557IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f16558lLi1LL;

    public I(String str, String str2, Map map, Map map2) {
        this.f16558lLi1LL = true;
        this.f30779IL1Iii = str;
        this.f30780ILil = str2;
        this.f16557IL = map == null ? new HashMap() : map;
        this.f30781Ilil = map2 == null ? new HashMap() : map2;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m11086L11I() {
        this.f16558lLi1LL = false;
    }

    public final String I1I() {
        return this.f30778I1I;
    }

    public final void IL1Iii() {
        this.f16557IL.put("content-encoding", b.d);
    }

    public final void ILil(String str) {
        this.f16557IL.put("Adjoe-RequestToken", str);
    }

    public final String Ilil() {
        return this.f30780ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m11084IL(String str) {
        this.f30780ILil = str;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Map m11085IiL() {
        return this.f30781Ilil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String m11087iILLL1() {
        return this.f30779IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Map m11088lLi1LL() {
        return this.f16557IL;
    }

    public I(String str, Map map, Map map2, String str2) {
        this("POST", str, map, map2);
        this.f30778I1I = str2;
    }
}
