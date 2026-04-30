package liIi;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.lLi1LL;
import java.util.List;

/* JADX INFO: renamed from: liIi.LI丨丨l丨l, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class LIll {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public String f31235I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f31236IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public String f31237ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f31238Ilil = 0;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public int f17063IL;

    public synchronized String IL1Iii() {
        try {
            if (this.f31237ILil == null) {
                m13104IiL();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f31237ILil;
    }

    public synchronized String ILil() {
        try {
            if (this.f31235I1I == null) {
                m13104IiL();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f31235I1I;
    }

    public synchronized int Ilil() {
        int i = this.f31238Ilil;
        if (i != 0) {
            return i;
        }
        PackageManager packageManager = this.f31236IL1Iii.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            return 0;
        }
        if (!PlatformVersion.isAtLeastO()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f31238Ilil = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f31238Ilil = 2;
            return 2;
        }
        if (PlatformVersion.isAtLeastO()) {
            this.f31238Ilil = 2;
        } else {
            this.f31238Ilil = 1;
        }
        return this.f31238Ilil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized int m13103IL() {
        PackageInfo packageInfoM13106lLi1LL;
        try {
            if (this.f17063IL == 0 && (packageInfoM13106lLi1LL = m13106lLi1LL("com.google.android.gms")) != null) {
                this.f17063IL = packageInfoM13106lLi1LL.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f17063IL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final synchronized void m13104IiL() {
        PackageInfo packageInfoM13106lLi1LL = m13106lLi1LL(this.f31236IL1Iii.getPackageName());
        if (packageInfoM13106lLi1LL != null) {
            this.f31237ILil = Integer.toString(packageInfoM13106lLi1LL.versionCode);
            this.f31235I1I = packageInfoM13106lLi1LL.versionName;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final PackageInfo m13106lLi1LL(String str) {
        try {
            return this.f31236IL1Iii.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.toString();
            return null;
        }
    }

    public LIll(Context context) {
        this.f31236IL1Iii = context;
    }

    public static String I1I(lLi1LL lli1ll) {
        String strM6430IL = lli1ll.LlLI1().m6430IL();
        if (strM6430IL != null) {
            return strM6430IL;
        }
        String strI1I = lli1ll.LlLI1().I1I();
        if (!strI1I.startsWith("1:")) {
            return strI1I;
        }
        String[] strArrSplit = strI1I.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m13105iILLL1() {
        if (Ilil() != 0) {
            return true;
        }
        return false;
    }
}
