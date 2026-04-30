package lILi1lLl;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import p116il1L.AbstractC3393il;

/* JADX INFO: renamed from: lILi1lLl.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f31064IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public ILil f31065ILil = null;

    /* JADX INFO: renamed from: lILi1lLl.l丨Li1LL$ILil */
    public class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f31067IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f31068ILil;

        public ILil() {
            int iLlLI1 = AbstractC3393il.LlLI1(lLi1LL.this.f31064IL1Iii, "com.google.firebase.crashlytics.unity_version", "string");
            if (iLlLI1 == 0) {
                if (!lLi1LL.this.I1I("flutter_assets/NOTICES.Z")) {
                    this.f31067IL1Iii = null;
                    this.f31068ILil = null;
                    return;
                } else {
                    this.f31067IL1Iii = "Flutter";
                    this.f31068ILil = null;
                    iILLL1.m12885lLi1LL().m12889L11I("Development platform is: Flutter");
                    return;
                }
            }
            this.f31067IL1Iii = "Unity";
            String string = lLi1LL.this.f31064IL1Iii.getResources().getString(iLlLI1);
            this.f31068ILil = string;
            iILLL1.m12885lLi1LL().m12889L11I("Unity Editor version is: " + string);
        }
    }

    public final boolean I1I(String str) {
        if (this.f31064IL1Iii.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f31064IL1Iii.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final ILil m12893lLi1LL() {
        if (this.f31065ILil == null) {
            this.f31065ILil = new ILil();
        }
        return this.f31065ILil;
    }

    public lLi1LL(Context context) {
        this.f31064IL1Iii = context;
    }

    public String Ilil() {
        return m12893lLi1LL().f31068ILil;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m12892IL() {
        return m12893lLi1LL().f31067IL1Iii;
    }
}
