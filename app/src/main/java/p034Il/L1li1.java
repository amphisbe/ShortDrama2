package p034Il;

import io.adjoe.sdk.internal.I11L;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class L1li1 extends AbstractC1212i {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public String f787I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f788IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public String f789ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f790L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public long f791LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f21938LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f792LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f793LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public long f21939i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public int f21940iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public String f794iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public String f21941iIilII1;

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public long f795ili11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f796ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f797lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public String f798li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f799;

    public final void I11L(String str) {
        this.f787I1L11L = str;
    }

    public final void I11li1(String str) {
        this.f796ill = str;
    }

    public final void I1I(long j) {
        this.f792LlIl = j;
    }

    public final String IL1Iii() {
        return this.f790L11;
    }

    public final void ILL(long j) {
        this.f795ili11 = j;
    }

    public final void ILil(int i) {
        this.f21940iI = i;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final void m1187ILl(long j) {
        this.f21939i1 = j;
    }

    public final void Ilil(boolean z) {
        this.f793LlLiLL = z;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m1188IL(String str) {
        this.f790L11 = str;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m1189IiL(String str) {
        this.f21941iIilII1 = str;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public final long m1190L111() {
        return this.f21939i1;
    }

    public final String LL1IL() {
        return this.f787I1L11L;
    }

    public final void Lil(String str) {
        this.f797lliiI1 = str;
    }

    public final String LlLI1() {
        return this.f794iI1iI;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final void m1191Ll1(String str) {
        this.f789ILLIi = str;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m1192L11I(boolean z) {
        this.f788IIiI = z;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m1193LlLLL(String str) {
        this.f21938LLL = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || L1li1.class != obj.getClass()) {
            return false;
        }
        L1li1 l1li1 = (L1li1) obj;
        if (this.f792LlIl == l1li1.f792LlIl && this.f788IIiI == l1li1.f788IIiI && this.f21939i1 == l1li1.f21939i1 && this.f795ili11 == l1li1.f795ili11 && this.f796ill.equals(l1li1.f796ill) && I11L.LL1IL(this.f797lliiI1, l1li1.f797lliiI1)) {
            return I11L.LL1IL(this.f21938LLL, l1li1.f21938LLL);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f796ill.hashCode() * 31;
        long j = this.f792LlIl;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.f788IIiI ? 1 : 0)) * 31;
        String str = this.f797lliiI1;
        int iHashCode2 = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f21938LLL;
        int iHashCode3 = str2 != null ? str2.hashCode() : 0;
        long j2 = this.f21939i1;
        int i2 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.f795ili11;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final void iIi1(String str) {
        this.f799 = str;
    }

    public final long iIlLiL() {
        return this.f791LIl;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m1194iILLL1(long j) {
        this.f791LIl = j;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public final boolean m1195l1IIi1() {
        return this.f788IIiI;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final String m1196lIiI() {
        return this.f797lliiI1;
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    public final int m1197lIII() {
        return this.f21940iI;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final long m1198lIlii() {
        return this.f792LlIl;
    }

    public final boolean llI() {
        return this.f793LlLiLL;
    }

    public final String llliI() {
        return this.f799;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m1199llL1ii(String str) {
        this.f794iI1iI = str;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String m1200lLi1LL() {
        return this.f21941iIilII1;
    }

    public final String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("PartnerApp{packageName='");
        sbIL1Iii.append(this.f796ill);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", installClicked=");
        sbIL1Iii.append(this.f792LlIl);
        sbIL1Iii.append(", installed=");
        sbIL1Iii.append(this.f788IIiI);
        sbIL1Iii.append(", clickUUID='");
        sbIL1Iii.append(this.f797lliiI1);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", viewUUID='");
        sbIL1Iii.append(this.f21938LLL);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", creativeSetUUID='");
        sbIL1Iii.append(this.f794iI1iI);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", targetingGroupUUID='");
        sbIL1Iii.append(this.f787I1L11L);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", clickURL='");
        sbIL1Iii.append(this.f789ILLIi);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", viewURL='");
        sbIL1Iii.append(this.f798li11);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", campaignUUID='");
        sbIL1Iii.append(this.f21941iIilII1);
        sbIL1Iii.append('\'');
        sbIL1Iii.append(", usage=");
        sbIL1Iii.append(this.f21939i1);
        sbIL1Iii.append(", lastRewardTime=");
        sbIL1Iii.append(this.f795ili11);
        sbIL1Iii.append(", postInstallRewardCoins=");
        sbIL1Iii.append(this.f21940iI);
        sbIL1Iii.append(", CampaignType=");
        sbIL1Iii.append(this.f790L11);
        sbIL1Iii.append(AbstractJsonLexerKt.END_OBJ);
        return sbIL1Iii.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final String m1201il() {
        return this.f789ILLIi;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final long m1202lL() {
        return this.f795ili11;
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m1203l(String str) {
        this.f798li11 = str;
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final String m1204() {
        return this.f21938LLL;
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final String m1205LLlI1() {
        return this.f798li11;
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final String m12061() {
        return this.f796ill;
    }
}
