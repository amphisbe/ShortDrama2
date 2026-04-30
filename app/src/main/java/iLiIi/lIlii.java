package iLiIi;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: iLiIi.lI丨lii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class lIlii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f30098I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f30099IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f30100ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Map f30101Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Map f15408IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int f15409iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int f15410lLi1LL;

    public lIlii(String str, String str2) {
        this.f15410lLi1LL = 60000;
        this.f15409iILLL1 = 60000;
        this.f30099IL1Iii = str;
        this.f30100ILil = str2;
        this.f15408IL = new HashMap();
        this.f30101Ilil = new HashMap();
    }

    public final void I1I() {
        this.f15410lLi1LL = 30000;
    }

    public final void IL1Iii() {
        this.f15409iILLL1 = 30000;
    }

    public final void ILil(String str, String str2) {
        this.f15408IL.put(str, str2);
    }

    public lIlii(String str, String str2, String str3) {
        this(str, str2);
        this.f30098I1I = str3;
    }
}
