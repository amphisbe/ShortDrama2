package p116il1L;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.crashlytics.internal.concurrency.ILil;
import com.google.firebase.lLi1LL;
import lILi1lLl.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class llI {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Object f30375I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SharedPreferences f30376IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f30377ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public boolean f30378Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public TaskCompletionSource f15736IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final TaskCompletionSource f15737IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Boolean f15738iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean f15739lLi1LL;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized boolean m10605IL() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f15738iILLL1;
            zBooleanValue = bool != null ? bool.booleanValue() : Ilil();
            m10608lLi1LL(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static Boolean m10604iILLL1(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            iILLL1.m12885lLi1LL().Ilil("Could not read data collection permission from manifest", e);
            return null;
        }
    }

    public void I1I(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f15737IiL.trySetResult(null);
    }

    public final Boolean ILil() {
        if (!this.f30376IL1Iii.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f15739lLi1LL = false;
        return Boolean.valueOf(this.f30376IL1Iii.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    public final boolean Ilil() {
        try {
            return this.f30377ILil.m6757lL();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Task m10606IiL() {
        Task task;
        synchronized (this.f30375I1I) {
            task = this.f15736IL.getTask();
        }
        return task;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Task m10607L11I() {
        return ILil.ILil(this.f15737IiL.getTask(), m10606IiL());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10608lLi1LL(boolean z) {
        iILLL1.m12885lLi1LL().ILil(String.format("Crashlytics automatic data collection %s by %s.", z ? "ENABLED" : "DISABLED", this.f15738iILLL1 == null ? "global Firebase setting" : this.f15739lLi1LL ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    public llI(lLi1LL lli1ll) {
        Object obj = new Object();
        this.f30375I1I = obj;
        this.f15736IL = new TaskCompletionSource();
        this.f30378Ilil = false;
        this.f15739lLi1LL = false;
        this.f15737IiL = new TaskCompletionSource();
        Context contextM6751Ll1 = lli1ll.m6751Ll1();
        this.f30377ILil = lli1ll;
        this.f30376IL1Iii = AbstractC3393il.m10662llL1ii(contextM6751Ll1);
        Boolean boolILil = ILil();
        this.f15738iILLL1 = boolILil == null ? IL1Iii(contextM6751Ll1) : boolILil;
        synchronized (obj) {
            try {
                if (m10605IL()) {
                    this.f15736IL.trySetResult(null);
                    this.f30378Ilil = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Boolean IL1Iii(Context context) {
        Boolean boolM10604iILLL1 = m10604iILLL1(context);
        if (boolM10604iILLL1 == null) {
            this.f15739lLi1LL = false;
            return null;
        }
        this.f15739lLi1LL = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolM10604iILLL1));
    }
}
