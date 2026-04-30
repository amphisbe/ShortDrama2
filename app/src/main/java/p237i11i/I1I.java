package p237i11i;

import L1iI1.IL1Iii;
import java.io.File;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;
import lL.LlLI1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL1Iii f33509I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final File f33510IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final L1iI1.I1I f33511ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final LlLI1 f33512Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final l1Lll.I1I f19764IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final TrustManager[] f19765iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final HostnameVerifier f19766lLi1LL;

    public File IL1Iii(String str) {
        return new File(this.f33510IL1Iii, this.f33511ILil.IL1Iii(str));
    }

    public I1I(File file, L1iI1.I1I i1i, IL1Iii iL1Iii, l1Lll.I1I i1i2, LlLI1 llLI1, HostnameVerifier hostnameVerifier, TrustManager[] trustManagerArr) {
        this.f33510IL1Iii = file;
        this.f33511ILil = i1i;
        this.f33509I1I = iL1Iii;
        this.f19764IL = i1i2;
        this.f33512Ilil = llLI1;
        this.f19766lLi1LL = hostnameVerifier;
        this.f19765iILLL1 = trustManagerArr;
    }
}
