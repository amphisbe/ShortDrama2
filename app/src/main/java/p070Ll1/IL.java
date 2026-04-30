package p070Ll1;

import androidx.webkit.ProxyConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: Ll丨1.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IL f23324I1I = new IL("COMPOSITION");

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final List f23325IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public lLi1LL f23326ILil;

    public IL(String... strArr) {
        this.f23325IL1Iii = Arrays.asList(strArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            IL il2 = (IL) obj;
            if (!this.f23325IL1Iii.equals(il2.f23325IL1Iii)) {
                return false;
            }
            lLi1LL lli1ll = this.f23326ILil;
            lLi1LL lli1ll2 = il2.f23326ILil;
            if (lli1ll != null) {
                return lli1ll.equals(lli1ll2);
            }
            if (lli1ll2 == null) {
                return true;
            }
        }
        return false;
    }

    public boolean I1I(String str, int i) {
        if (i >= this.f23325IL1Iii.size()) {
            return false;
        }
        boolean z = i == this.f23325IL1Iii.size() - 1;
        String str2 = (String) this.f23325IL1Iii.get(i);
        if (!str2.equals("**")) {
            return (z || (i == this.f23325IL1Iii.size() + (-2) && ILil())) && (str2.equals(str) || str2.equals(ProxyConfig.MATCH_ALL_SCHEMES));
        }
        if (!z && ((String) this.f23325IL1Iii.get(i + 1)).equals(str)) {
            return i == this.f23325IL1Iii.size() + (-2) || (i == this.f23325IL1Iii.size() + (-3) && ILil());
        }
        if (z) {
            return true;
        }
        int i2 = i + 1;
        if (i2 < this.f23325IL1Iii.size() - 1) {
            return false;
        }
        return ((String) this.f23325IL1Iii.get(i2)).equals(str);
    }

    public IL IL1Iii(String str) {
        IL il2 = new IL(this);
        il2.f23325IL1Iii.add(str);
        return il2;
    }

    public final boolean ILil() {
        return ((String) this.f23325IL1Iii.get(r0.size() - 1)).equals("**");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public lLi1LL m2714IL() {
        return this.f23326ILil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public boolean m2715IiL(String str, int i) {
        return "__container".equals(str) || i < this.f23325IL1Iii.size() - 1 || ((String) this.f23325IL1Iii.get(i)).equals("**");
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL m2716L11I(lLi1LL lli1ll) {
        IL il2 = new IL(this);
        il2.f23326ILil = lli1ll;
        return il2;
    }

    public int hashCode() {
        int iHashCode = this.f23325IL1Iii.hashCode() * 31;
        lLi1LL lli1ll = this.f23326ILil;
        return iHashCode + (lli1ll != null ? lli1ll.hashCode() : 0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m2718lLi1LL(String str) {
        return "__container".equals(str);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.f23325IL1Iii);
        sb.append(",resolved=");
        sb.append(this.f23326ILil != null);
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    public IL(IL il2) {
        this.f23325IL1Iii = new ArrayList(il2.f23325IL1Iii);
        this.f23326ILil = il2.f23326ILil;
    }

    public int Ilil(String str, int i) {
        if (m2718lLi1LL(str)) {
            return 0;
        }
        if (!((String) this.f23325IL1Iii.get(i)).equals("**")) {
            return 1;
        }
        if (i == this.f23325IL1Iii.size() - 1 || !((String) this.f23325IL1Iii.get(i + 1)).equals(str)) {
            return 0;
        }
        return 2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m2717iILLL1(String str, int i) {
        if (m2718lLi1LL(str)) {
            return true;
        }
        if (i >= this.f23325IL1Iii.size()) {
            return false;
        }
        if (((String) this.f23325IL1Iii.get(i)).equals(str) || ((String) this.f23325IL1Iii.get(i)).equals("**") || ((String) this.f23325IL1Iii.get(i)).equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            return true;
        }
        return false;
    }
}
