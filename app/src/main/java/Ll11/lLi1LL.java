package Ll11;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: renamed from: Ll11.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class lLi1LL extends ContentObserver {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Boolean f23122I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ArrayList f23123IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Application f23124ILil;

    /* JADX INFO: renamed from: Ll11.l丨Li1LL$ILil */
    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final lLi1LL f23125IL1Iii = new lLi1LL();
    }

    public lLi1LL() {
        super(new Handler(Looper.getMainLooper()));
        this.f23122I1I = Boolean.FALSE;
    }

    public void I1I(Application application) {
        Uri uriFor;
        this.f23124ILil = application;
        if (application == null || application.getContentResolver() == null || this.f23122I1I.booleanValue() || (uriFor = Settings.System.getUriFor("navigationbar_is_min")) == null) {
            return;
        }
        this.f23124ILil.getContentResolver().registerContentObserver(uriFor, true, this);
        this.f23122I1I = Boolean.TRUE;
    }

    public void IL1Iii(L11I l11i) {
        if (l11i == null) {
            return;
        }
        if (this.f23123IL1Iii == null) {
            this.f23123IL1Iii = new ArrayList();
        }
        if (this.f23123IL1Iii.contains(l11i)) {
            return;
        }
        this.f23123IL1Iii.add(l11i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m2478IL(L11I l11i) {
        ArrayList arrayList;
        if (l11i == null || (arrayList = this.f23123IL1Iii) == null) {
            return;
        }
        arrayList.remove(l11i);
    }

    public static lLi1LL ILil() {
        return ILil.f23125IL1Iii;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        ArrayList arrayList;
        super.onChange(z);
        Application application = this.f23124ILil;
        if (application != null && application.getContentResolver() != null && (arrayList = this.f23123IL1Iii) != null && !arrayList.isEmpty()) {
            int i = Settings.System.getInt(this.f23124ILil.getContentResolver(), "navigationbar_is_min", 0);
            for (L11I l11i : this.f23123IL1Iii) {
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                l11i.IL1Iii(z2);
            }
        }
    }
}
