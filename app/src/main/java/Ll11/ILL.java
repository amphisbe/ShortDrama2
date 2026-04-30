package Ll11;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class ILL extends ContentObserver {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Boolean f23086I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ArrayList f23087IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Application f23088ILil;

    public static class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ILL f23089IL1Iii = new ILL();
    }

    public ILL() {
        super(new Handler(Looper.getMainLooper()));
        this.f23086I1I = Boolean.FALSE;
    }

    public void ILil(Application application) {
        this.f23088ILil = application;
        if (application == null || application.getContentResolver() == null || this.f23086I1I.booleanValue()) {
            return;
        }
        Uri uriFor = lIiI.m2472Ll1() ? Settings.Global.getUriFor("force_fsg_nav_bar") : lIiI.m2476lLi1LL() ? !lIiI.m2473L11I() ? Settings.Global.getUriFor("navigationbar_is_min") : Settings.System.getUriFor("navigationbar_is_min") : null;
        if (uriFor != null) {
            this.f23088ILil.getContentResolver().registerContentObserver(uriFor, true, this);
            this.f23086I1I = Boolean.TRUE;
        }
    }

    public void addOnNavigationBarListener(InterfaceC1289ILl interfaceC1289ILl) {
        if (interfaceC1289ILl == null) {
            return;
        }
        if (this.f23087IL1Iii == null) {
            this.f23087IL1Iii = new ArrayList();
        }
        if (this.f23087IL1Iii.contains(interfaceC1289ILl)) {
            return;
        }
        this.f23087IL1Iii.add(interfaceC1289ILl);
    }

    public void removeOnNavigationBarListener(InterfaceC1289ILl interfaceC1289ILl) {
        ArrayList arrayList;
        if (interfaceC1289ILl == null || (arrayList = this.f23087IL1Iii) == null) {
            return;
        }
        arrayList.remove(interfaceC1289ILl);
    }

    public static ILL IL1Iii() {
        return ILil.f23089IL1Iii;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        ArrayList arrayList;
        int i;
        super.onChange(z);
        Application application = this.f23088ILil;
        if (application != null && application.getContentResolver() != null && (arrayList = this.f23087IL1Iii) != null && !arrayList.isEmpty()) {
            if (lIiI.m2472Ll1()) {
                i = Settings.Global.getInt(this.f23088ILil.getContentResolver(), "force_fsg_nav_bar", 0);
            } else if (lIiI.m2476lLi1LL()) {
                if (!lIiI.m2473L11I()) {
                    i = Settings.Global.getInt(this.f23088ILil.getContentResolver(), "navigationbar_is_min", 0);
                } else {
                    i = Settings.System.getInt(this.f23088ILil.getContentResolver(), "navigationbar_is_min", 0);
                }
            } else {
                i = 0;
            }
            for (InterfaceC1289ILl interfaceC1289ILl : this.f23087IL1Iii) {
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                interfaceC1289ILl.IL1Iii(z2);
            }
        }
    }
}
