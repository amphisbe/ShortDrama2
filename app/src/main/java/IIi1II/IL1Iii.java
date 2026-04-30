package IIi1II;

import L1li1.IiL;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii implements IiL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final String f21205I1I;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final String f21206Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final String f169IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static final IL1Iii f170IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final IL1Iii f171iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final Set f172lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f21207IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f21208ILil;

    static {
        String strIL1Iii = lLi1LL.IL1Iii("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f21205I1I = strIL1Iii;
        String strIL1Iii2 = lLi1LL.IL1Iii("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f169IL = strIL1Iii2;
        String strIL1Iii3 = lLi1LL.IL1Iii("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f21206Ilil = strIL1Iii3;
        f172lLi1LL = Collections.unmodifiableSet(new HashSet(Arrays.asList(p123iliiL.I1I.ILil("proto"), p123iliiL.I1I.ILil("json"))));
        f171iILLL1 = new IL1Iii(strIL1Iii, null);
        f170IiL = new IL1Iii(strIL1Iii2, strIL1Iii3);
    }

    public static IL1Iii I1I(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new IL1Iii(str2, str3);
    }

    @Override // L1li1.IiL
    public Set IL1Iii() {
        return f172lLi1LL;
    }

    public byte[] ILil() {
        String str = this.f21208ILil;
        if (str == null && this.f21207IL1Iii == null) {
            return null;
        }
        String str2 = this.f21207IL1Iii;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String Ilil() {
        return this.f21207IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m229IL() {
        return this.f21208ILil;
    }

    @Override // L1li1.iILLL1
    public String getName() {
        return "cct";
    }

    public IL1Iii(String str, String str2) {
        this.f21207IL1Iii = str;
        this.f21208ILil = str2;
    }

    @Override // L1li1.iILLL1
    public byte[] getExtras() {
        return ILil();
    }
}
