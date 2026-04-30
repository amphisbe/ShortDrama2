package p017IiLi;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.p086firebaseauthapi.zzadg;
import com.google.android.gms.internal.p086firebaseauthapi.zzahr;
import com.google.android.gms.internal.p086firebaseauthapi.zzal;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.zze;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class LL1IL {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static long f334IL = 3600000;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public long f21480I1I = 0;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Task f21481IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Task f21482ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final zzal f21479Ilil = zzal.zza("firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp");

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final LL1IL f335lLi1LL = new LL1IL();

    public static void I1I(Context context, zzahr zzahrVar, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putString("verifyAssertionRequest", SafeParcelableSerializer.serializeToString(zzahrVar));
        editorEdit.putString("operation", str);
        editorEdit.putString("tenantId", str2);
        editorEdit.putLong("timestamp", DefaultClock.getInstance().currentTimeMillis());
        editorEdit.commit();
    }

    public static void ILil(Context context, Status status) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putInt("statusCode", status.getStatusCode());
        editorEdit.putString("statusMessage", status.getStatusMessage());
        editorEdit.putLong("timestamp", DefaultClock.getInstance().currentTimeMillis());
        editorEdit.commit();
    }

    public static void Ilil(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putString("recaptchaToken", str);
        editorEdit.putString("operation", str2);
        editorEdit.putLong("timestamp", DefaultClock.getInstance().currentTimeMillis());
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static LL1IL m454L11I() {
        return f335lLi1LL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m453IL(Context context, FirebaseAuth firebaseAuth) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(firebaseAuth);
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0).edit();
        editorEdit.putString("firebaseAppName", firebaseAuth.I1I().Lil());
        editorEdit.commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m455lLi1LL(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        zzal zzalVar = f21479Ilil;
        int size = zzalVar.size();
        int i = 0;
        while (i < size) {
            E e = zzalVar.get(i);
            i++;
            editorEdit.remove((String) e);
        }
        editorEdit.commit();
    }

    public final void IL1Iii(Context context) {
        Preconditions.checkNotNull(context);
        m455lLi1LL(context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        this.f21481IL1Iii = null;
        this.f21480I1I = 0L;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final Task m456IiL() {
        if (DefaultClock.getInstance().currentTimeMillis() - this.f21480I1I < f334IL) {
            return this.f21482ILil;
        }
        return null;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m457iILLL1(FirebaseAuth firebaseAuth) {
        zzahr zzahrVar;
        String string;
        Preconditions.checkNotNull(firebaseAuth);
        SharedPreferences sharedPreferences = firebaseAuth.I1I().m6751Ll1().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
        if (firebaseAuth.I1I().Lil().equals(sharedPreferences.getString("firebaseAppName", ""))) {
            if (sharedPreferences.contains("verifyAssertionRequest")) {
                zzahrVar = (zzahr) SafeParcelableSerializer.deserializeFromString(sharedPreferences.getString("verifyAssertionRequest", ""), zzahr.CREATOR);
                String string2 = sharedPreferences.getString("operation", "");
                String string3 = sharedPreferences.getString("tenantId", null);
                string = sharedPreferences.getString("firebaseUserUid", "");
                this.f21480I1I = sharedPreferences.getLong("timestamp", 0L);
                if (string3 != null) {
                    firebaseAuth.ILL(string3);
                    zzahrVar.zzb(string3);
                }
                string2.getClass();
                switch (string2) {
                    case "com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE":
                        if (firebaseAuth.m6459IL().mo6481iiIIi11().equals(string)) {
                            this.f21481IL1Iii = firebaseAuth.m6462LIll(firebaseAuth.m6459IL(), zze.I1(zzahrVar));
                            break;
                        } else {
                            this.f21481IL1Iii = null;
                            break;
                        }
                        break;
                    case "com.google.firebase.auth.internal.NONGMSCORE_LINK":
                        if (firebaseAuth.m6459IL().mo6481iiIIi11().equals(string)) {
                            this.f21481IL1Iii = firebaseAuth.m6470llL1ii(firebaseAuth.m6459IL(), zze.I1(zzahrVar));
                            break;
                        } else {
                            this.f21481IL1Iii = null;
                            break;
                        }
                        break;
                    case "com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN":
                        this.f21481IL1Iii = firebaseAuth.m6464Ll1(zze.I1(zzahrVar));
                        break;
                    default:
                        this.f21481IL1Iii = null;
                        break;
                }
                m455lLi1LL(sharedPreferences);
                return;
            }
            if (sharedPreferences.contains("recaptchaToken")) {
                String string4 = sharedPreferences.getString("recaptchaToken", "");
                String string5 = sharedPreferences.getString("operation", "");
                this.f21480I1I = sharedPreferences.getLong("timestamp", 0L);
                string5.getClass();
                if (!string5.equals("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA")) {
                    this.f21482ILil = null;
                } else {
                    this.f21482ILil = Tasks.forResult(string4);
                }
                m455lLi1LL(sharedPreferences);
                return;
            }
            if (sharedPreferences.contains("statusCode")) {
                Status status = new Status(sharedPreferences.getInt("statusCode", 17062), sharedPreferences.getString("statusMessage", ""));
                this.f21480I1I = sharedPreferences.getLong("timestamp", 0L);
                m455lLi1LL(sharedPreferences);
                this.f21481IL1Iii = Tasks.forException(zzadg.zza(status));
            }
        }
    }
}
