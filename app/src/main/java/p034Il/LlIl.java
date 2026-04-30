package p034Il;

import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.I11L;
import java.time.format.DateTimeFormatter;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p139il1Li.L111;

/* JADX INFO: renamed from: I丨l.LlIl丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class LlIl extends AbstractC1212i implements Comparable {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f836IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public long f837L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public long f21958LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f838LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f839iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f840ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f841lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public long f842;

    public LlIl() {
    }

    public LlIl(String str, long j, long j2) {
        this.f840ill = str;
        this.f842 = j;
        this.f837L11 = j2;
    }

    public final void I1I(String str) {
        this.f840ill = str;
    }

    public final String IL1Iii() {
        return this.f839iI1iI;
    }

    public final long ILL() {
        return this.f842;
    }

    public final void ILil(long j) {
        this.f842 = j;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final long m1208ILl() {
        return this.f21958LLL;
    }

    public final boolean Ilil(LlIl llIl2) {
        if (llIl2 == null || !this.f840ill.equals(llIl2.f840ill) || this.f837L11 / 1000 != llIl2.f842 / 1000) {
            return false;
        }
        this.f837L11 = llIl2.f837L11;
        return true;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1209IL(boolean z) {
        this.f838LlIl = z;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m1210IiL(boolean z) {
        this.f836IIiI = z;
    }

    public final boolean Lil() {
        return this.f838LlIl;
    }

    public final boolean LlLI1() {
        return this.f836IIiI;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final long m1211Ll1() {
        return this.f837L11;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final String m1212L11I() {
        return this.f840ill;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        LlIl llIl2 = (LlIl) obj;
        if (llIl2 == null) {
            return 1;
        }
        return I11L.m10811L11I(this.f842, llIl2.f842);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LlIl.class != obj.getClass()) {
            return false;
        }
        LlIl llIl2 = (LlIl) obj;
        if (this.f842 != llIl2.f842) {
            return false;
        }
        return I11L.LL1IL(this.f840ill, llIl2.f840ill);
    }

    public final int hashCode() {
        String str = this.f840ill;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.f842;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1213iILLL1(String str) {
        this.f841lliiI1 = str;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final String m1214lIiI() {
        return this.f841lliiI1;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final boolean m1215llL1ii() {
        if (this.f840ill.isEmpty()) {
            StringBuilder sbIL1Iii = L111.IL1Iii("isValidInterval: Filtered Interval without package name - ");
            sbIL1Iii.append(toString());
            iIlL1.m1227Ll1(Playtime.TAG, sbIL1Iii.toString());
            return false;
        }
        if (Math.abs(this.f837L11 - this.f842) < 1000) {
            StringBuilder sbIL1Iii2 = L111.IL1Iii("isValidInterval: Filtered Empty Interval - ");
            sbIL1Iii2.append(toString());
            iIlL1.m1227Ll1(Playtime.TAG, sbIL1Iii2.toString());
            return false;
        }
        long j = this.f842;
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        if (j > System.currentTimeMillis() || this.f837L11 > System.currentTimeMillis()) {
            return false;
        }
        long j2 = this.f842;
        if (j2 > 0 && j2 < this.f837L11) {
            return true;
        }
        iIlL1.m1227Ll1(Playtime.TAG, "isValidInterval: Filtered Invalid Interval - " + this);
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m1216lLi1LL(long j) {
        this.f837L11 = j;
    }

    public final String toString() {
        try {
            return "AppActivityLogEntry{packageName='" + this.f840ill + "', activityName=" + this.f839iI1iI + ", start=" + I11L.m10822lIiI(this.f842) + ", stop=" + I11L.m10822lIiI(this.f837L11) + ", isPartnerApp=" + this.f838LlIl + ", isSending=" + this.f836IIiI + AbstractJsonLexerKt.END_OBJ;
        } catch (Exception e) {
            iIlL1.m1231il(Playtime.TAG, "Exception in AppActivityLogEntry#toString", e);
            StringBuilder sbIL1Iii = L111.IL1Iii("AppActivityLogEntry{packageName='");
            sbIL1Iii.append(this.f840ill);
            sbIL1Iii.append('\'');
            sbIL1Iii.append(", activityName=");
            sbIL1Iii.append(this.f839iI1iI);
            sbIL1Iii.append(", start=");
            sbIL1Iii.append(this.f842);
            sbIL1Iii.append(", stop=");
            sbIL1Iii.append(this.f837L11);
            sbIL1Iii.append(", isPartnerApp=");
            sbIL1Iii.append(this.f838LlIl);
            sbIL1Iii.append(", isSending=");
            sbIL1Iii.append(this.f836IIiI);
            sbIL1Iii.append(AbstractJsonLexerKt.END_OBJ);
            return sbIL1Iii.toString();
        }
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m1217il(long j) {
        this.f21958LLL = j;
    }

    public LlIl(String str, String str2, long j) {
        this.f840ill = str;
        this.f839iI1iI = str2;
        this.f842 = j;
        this.f837L11 = 0L;
    }
}
