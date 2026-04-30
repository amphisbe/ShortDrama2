package io.adjoe.protection;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import iLiIi.C1;
import iLiIi.IL;
import io.adjoe.protection.LlLI1;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.concurrent.Semaphore;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.adjoe.protection.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class LlLLL {

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static volatile LlLLL f15857IiL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LlLI1 f30500I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llI f30501IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final C3399lIII f30502ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public StandardIntegrityManager.StandardIntegrityTokenProvider f30503Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f15858IL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Semaphore f15859iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public long f15860lLi1LL = 0;

    /* JADX INFO: renamed from: io.adjoe.protection.L丨lLLL$IL1Iii */
    public class IL1Iii extends ILil {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ boolean f30504I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ Context f30505IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ L111 f30506ILil;

        /* JADX INFO: renamed from: io.adjoe.protection.L丨lLLL$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C1066IL1Iii extends LlLI1.IL {
            @Override // io.adjoe.protection.LlLI1.IL
            public final void I1I(JSONObject jSONObject) {
            }

            public C1066IL1Iii() {
            }

            @Override // io.adjoe.protection.LlLI1.I1I
            public final void IL1Iii() {
                LlLLL.this.f30500I1I.Ilil("integrity token error", LlLLL.this.f30502ILil, new AdjoeProtectionException("callback without response"));
            }

            @Override // io.adjoe.protection.LlLI1.I1I
            public final void ILil(Exception exc) {
                LlLLL.this.f30500I1I.Ilil("integrity token error", LlLLL.this.f30502ILil, new AdjoeProtectionException("postIntegrityTokenRequest onFailure", exc));
            }
        }

        public IL1Iii(Context context, L111 l111, boolean z) {
            this.f30505IL1Iii = context;
            this.f30506ILil = l111;
            this.f30504I1I = z;
        }

        @Override // io.adjoe.protection.LlLLL.ILil
        public final void IL1Iii(Exception exc) {
            LlLLL.this.f30500I1I.Ilil("integrity token error", LlLLL.this.f30502ILil, new AdjoeProtectionException("integrityRequest onFailure", exc));
        }

        @Override // io.adjoe.protection.LlLLL.ILil
        public final void ILil(String str) {
            try {
                LlLLL.this.f30500I1I.m10744iILLL1(llL1ii.IL1Iii(this.f30505IL1Iii, LlLLL.this.f30501IL1Iii.m10761IL(), LlLLL.this.f30501IL1Iii.I1I(), LlLLL.this.f30501IL1Iii.IL1Iii(), LlLLL.this.f15858IL, str, this.f30506ILil.ILil(), this.f30504I1I).toString(), new C1066IL1Iii());
            } catch (JSONException e) {
                LlLLL.this.f30500I1I.Ilil("integrity token error", LlLLL.this.f30502ILil, new AdjoeProtectionException("caught JSONException", e));
            }
        }
    }

    /* JADX INFO: renamed from: io.adjoe.protection.L丨lLLL$ILil */
    public static abstract class ILil {
        public abstract void IL1Iii(Exception exc);

        public abstract void ILil(String str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static LlLLL m10748iILLL1(Context context, LlLI1 llLI1, llI lli2, C1 c1, long j) {
        if (f15857IiL == null || j != f15857IiL.f15858IL) {
            f15857IiL = new LlLLL(context, llLI1, lli2, c1, j);
        }
        return f15857IiL;
    }

    public final void ILL(Context context, boolean z) {
        L111 l111 = new L111(this.f30501IL1Iii.Ilil(), this.f30501IL1Iii.ILil(), System.currentTimeMillis());
        try {
            m10756il(context, l111.IL1Iii(), new IL1Iii(context, l111, z));
        } catch (NoSuchAlgorithmException e) {
            this.f30500I1I.Ilil("integrity token error", this.f30502ILil, new AdjoeProtectionException("failed to get a nonce", e));
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final /* synthetic */ void m10752ILl(ILil iLil, Exception exc) {
        this.f15859iILLL1.release();
        if (!(exc instanceof ApiException)) {
            this.f30500I1I.Ilil("integrity token error", this.f30502ILil, exc);
            iLil.IL1Iii(exc);
            return;
        }
        ApiException apiException = (ApiException) exc;
        AdjoeProtectionException adjoeProtectionException = new AdjoeProtectionException("prepare integrity token api error, Status code: " + apiException.getStatusCode() + " Message: " + apiException.getMessage(), apiException);
        this.f30500I1I.Ilil("integrity token error", this.f30502ILil, adjoeProtectionException);
        iLil.IL1Iii(adjoeProtectionException);
    }

    public final void Lil(final String str, final int i, final ILil iLil) {
        int iNextInt;
        if (i > 0) {
            iNextInt = new Random().nextInt(500) + (((int) Math.pow(2.0d, i)) * 5000);
        } else {
            iNextInt = 0;
        }
        final StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequestBuild = StandardIntegrityManager.StandardIntegrityTokenRequest.builder().setRequestHash(str).build();
        IL.m10251IL().m10257lIiI(new Runnable() { // from class: io.adjoe.protection.llliI
            @Override // java.lang.Runnable
            public final void run() {
                this.f15875ill.m10753Ll1(standardIntegrityTokenRequestBuild, iLil, i, str);
            }
        }, iNextInt);
    }

    public final void LlLI1(final String str, final ILil iLil, Context context) {
        try {
            this.f15859iILLL1.acquire();
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f15860lLi1LL;
            if (this.f30503Ilil == null || jCurrentTimeMillis >= 86400000) {
                IntegrityManagerFactory.createStandard(context).prepareIntegrityToken(StandardIntegrityManager.PrepareIntegrityTokenRequest.builder().setCloudProjectNumber(this.f15858IL).build()).addOnSuccessListener(new OnSuccessListener() { // from class: io.adjoe.protection.丨lL
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        this.f30524IL1Iii.m10755llL1ii(str, iLil, (StandardIntegrityManager.StandardIntegrityTokenProvider) obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: io.adjoe.protection.I11L
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        this.f30482IL1Iii.m10752ILl(iLil, exc);
                    }
                });
            } else {
                this.f15859iILLL1.release();
                Lil(str, 0, iLil);
            }
        } catch (InterruptedException e) {
            this.f30500I1I.Ilil("prepare integrity token InterruptedException", this.f30502ILil, e);
            this.f15859iILLL1.release();
            iLil.IL1Iii(e);
        } catch (Exception e2) {
            this.f30500I1I.Ilil("prepare integrity token Exception", this.f30502ILil, e2);
            this.f15859iILLL1.release();
            iLil.IL1Iii(e2);
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final /* synthetic */ void m10753Ll1(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, final ILil iLil, final int i, final String str) {
        this.f30503Ilil.request(standardIntegrityTokenRequest).addOnSuccessListener(new OnSuccessListener() { // from class: io.adjoe.protection.丨l丨
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                LlLLL.m10749lIiI(iLil, (StandardIntegrityManager.StandardIntegrityToken) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: io.adjoe.protection.丨丨丨1丨
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.f30531IL1Iii.m10754L11I(i, str, iLil, exc);
            }
        });
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m10754L11I(int i, String str, ILil iLil, Exception exc) {
        AdjoeProtectionException adjoeProtectionException;
        if (exc instanceof ApiException) {
            ApiException apiException = (ApiException) exc;
            adjoeProtectionException = new AdjoeProtectionException("integrity token api error, Status code: " + apiException.getStatusCode() + " Message: " + apiException.getMessage(), apiException);
        } else {
            adjoeProtectionException = null;
        }
        this.f30502ILil.IL1Iii("attempt", String.valueOf(i));
        if (adjoeProtectionException != null) {
            this.f30500I1I.Ilil("integrity token error", this.f30502ILil, adjoeProtectionException);
        } else {
            this.f30500I1I.Ilil("integrity token error", this.f30502ILil, exc);
        }
        int i2 = i + 1;
        if (i2 < 3) {
            Lil(str, i2, iLil);
        } else {
            iLil.IL1Iii(adjoeProtectionException);
        }
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final void m10755llL1ii(String str, ILil iLil, StandardIntegrityManager.StandardIntegrityTokenProvider standardIntegrityTokenProvider) {
        this.f30503Ilil = standardIntegrityTokenProvider;
        this.f15860lLi1LL = System.currentTimeMillis();
        this.f15859iILLL1.release();
        Lil(str, 0, iLil);
    }

    public LlLLL(Context context, LlLI1 llLI1, llI lli2, C1 c1, long j) {
        this.f30500I1I = llLI1;
        this.f30501IL1Iii = lli2;
        this.f15858IL = j;
        C3399lIII c3399lIIIIL1Iii = LL1IL.IL1Iii(context, lli2, c1);
        this.f30502ILil = c3399lIIIIL1Iii;
        c3399lIIIIL1Iii.IL1Iii("event", "integrity");
        c3399lIIIIL1Iii.IL1Iii("cloud_project_number", String.valueOf(j));
        this.f15859iILLL1 = new Semaphore(1);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static /* synthetic */ void m10749lIiI(ILil iLil, StandardIntegrityManager.StandardIntegrityToken standardIntegrityToken) {
        iLil.ILil(standardIntegrityToken.token());
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m10756il(final Context context, final String str, final ILil iLil) {
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) != 0) {
            iLil.ILil("play services unavailable");
            this.f30500I1I.Ilil("integrity token error", this.f30502ILil, new AdjoeProtectionException("play services unavailable"));
        } else {
            IL.m10251IL().m10254ILl(new Runnable() { // from class: io.adjoe.protection.I11li1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15849ill.LlLI1(str, iLil, context);
                }
            });
        }
    }
}
