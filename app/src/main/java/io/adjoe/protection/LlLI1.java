package io.adjoe.protection;

import androidx.browser.trusted.sharing.ShareTarget;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import iLiIi.AbstractC3369lIII;
import iLiIi.AbstractC3370il;
import iLiIi.IiL;
import iLiIi.Ll1;
import iLiIi.lIlii;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class LlLI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static String f30496IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static LlLI1 f30497ILil;

    public static class I1I {
        public void IL1Iii() {
        }

        public abstract void ILil(Exception exc);
    }

    public class IL1Iii extends IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final AbstractC3369lIII.IL1Iii f30498IL1Iii = new AbstractC3369lIII.IL1Iii();

        @Override // io.adjoe.protection.LlLI1.IL
        public final void I1I(JSONObject jSONObject) {
            this.f30498IL1Iii.ILil(jSONObject);
        }

        @Override // io.adjoe.protection.LlLI1.I1I
        public final void ILil(Exception exc) {
            this.f30498IL1Iii.IL1Iii(exc);
        }
    }

    public class ILil implements Ll1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ I1I f30499IL1Iii;

        public ILil(I1I i1i) {
            this.f30499IL1Iii = i1i;
        }

        @Override // iLiIi.Ll1
        public final void IL1Iii(iLiIi.I11L i11l) {
            if (this.f30499IL1Iii == null) {
                return;
            }
            String strILil = i11l.ILil();
            if (i11l.IL1Iii() != null) {
                this.f30499IL1Iii.ILil(i11l.IL1Iii());
                return;
            }
            if (strILil == null) {
                this.f30499IL1Iii.ILil(new Exception("Empty body"));
                return;
            }
            if (!i11l.I1I()) {
                this.f30499IL1Iii.ILil(i11l.IL1Iii());
                return;
            }
            I1I i1i = this.f30499IL1Iii;
            if (!(i1i instanceof IL)) {
                i1i.IL1Iii();
                return;
            }
            try {
                ((IL) i1i).I1I(new JSONObject(strILil));
            } catch (Exception e) {
                this.f30499IL1Iii.ILil(e);
            }
        }

        @Override // iLiIi.Ll1
        public final void onError(Exception exc) {
            I1I i1i = this.f30499IL1Iii;
            if (i1i == null) {
                return;
            }
            i1i.ILil(exc);
        }
    }

    /* JADX INFO: renamed from: io.adjoe.protection.LlLI1$I丨L, reason: invalid class name */
    public static class IL extends I1I {
        public abstract void I1I(JSONObject jSONObject);
    }

    public final void I1I(IL il2) {
        m10745lLi1LL(ShareTarget.METHOD_GET, null, "/v0/register-challenge", il2);
    }

    public static LlLI1 IL1Iii(String str) {
        if (f30497ILil == null || !str.equals(f30496IL1Iii)) {
            f30497ILil = new LlLI1(str);
        }
        return f30497ILil;
    }

    public final void ILil() {
        m10745lLi1LL(ShareTarget.METHOD_GET, null, "/v0/vpn/detection", new IL1Iii());
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m10742IiL(String str, I1I i1i) {
        m10745lLi1LL("POST", str, "/v0/user/create", i1i);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m10743L11I(String str, I1I i1i) {
        m10745lLi1LL("POST", str, "/v0/user/device/update", i1i);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m10744iILLL1(String str, I1I i1i) {
        m10745lLi1LL("POST", str, "/v0/integrity", i1i);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10745lLi1LL(String str, String str2, String str3, I1I i1i) {
        lIlii lilii = new lIlii(str, AbstractC3370il.IL1Iii(1) + str3, str2);
        lilii.ILil("X-API-KEY", f30496IL1Iii);
        lilii.ILil(RtspHeaders.DATE, iIlLiL.IL1Iii(new Date()));
        lilii.IL1Iii();
        lilii.I1I();
        IiL.m10260IL(lilii, new ILil(i1i));
    }

    public LlLI1(String str) {
        f30496IL1Iii = str;
    }

    public final void Ilil(String str, C3399lIII c3399lIII, Throwable th) {
        try {
            m10745lLi1LL("POST", LL1IL.I1I(str, c3399lIII.ILil(), th).toString(), "/v0/log/error", null);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m10741IL(String str, C3399lIII c3399lIII) {
        try {
            m10745lLi1LL("POST", LL1IL.ILil(str, c3399lIII.ILil()).toString(), "/v0/log/info", null);
        } catch (Exception unused) {
        }
    }
}
