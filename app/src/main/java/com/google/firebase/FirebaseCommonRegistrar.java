package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.io.IOUtils;
import p163li.L11I;
import p163li.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String Ilil(String str) {
        return str.replace(' ', '_').replace(IOUtils.DIR_SEPARATOR_UNIX, '_');
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ String m6428IL(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : (Build.VERSION.SDK_INT < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(p163li.I1I.ILil());
        arrayList.add(com.google.firebase.heartbeatinfo.IL1Iii.m6694iILLL1());
        arrayList.add(L11I.ILil("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(L11I.ILil("fire-core", "21.0.0"));
        arrayList.add(L11I.ILil("device-name", Ilil(Build.PRODUCT)));
        arrayList.add(L11I.ILil("device-model", Ilil(Build.DEVICE)));
        arrayList.add(L11I.ILil("device-brand", Ilil(Build.BRAND)));
        arrayList.add(L11I.I1I("android-target-sdk", new L11I.IL1Iii() { // from class: com.google.firebase.I丨iL
            @Override // p163li.L11I.IL1Iii
            public final String IL1Iii(Object obj) {
                return FirebaseCommonRegistrar.I1I((Context) obj);
            }
        }));
        arrayList.add(L11I.I1I("android-min-sdk", new L11I.IL1Iii() { // from class: com.google.firebase.L丨1丨1丨I
            @Override // p163li.L11I.IL1Iii
            public final String IL1Iii(Object obj) {
                return FirebaseCommonRegistrar.ILil((Context) obj);
            }
        }));
        arrayList.add(L11I.I1I("android-platform", new L11I.IL1Iii() { // from class: com.google.firebase.丨il
            @Override // p163li.L11I.IL1Iii
            public final String IL1Iii(Object obj) {
                return FirebaseCommonRegistrar.m6428IL((Context) obj);
            }
        }));
        arrayList.add(L11I.I1I("android-installer", new L11I.IL1Iii() { // from class: com.google.firebase.ILL
            @Override // p163li.L11I.IL1Iii
            public final String IL1Iii(Object obj) {
                return FirebaseCommonRegistrar.IL1Iii((Context) obj);
            }
        }));
        String strIL1Iii = lLi1LL.IL1Iii();
        if (strIL1Iii != null) {
            arrayList.add(L11I.ILil("kotlin", strIL1Iii));
        }
        return arrayList;
    }

    public static /* synthetic */ String I1I(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null) {
            return String.valueOf(applicationInfo.targetSdkVersion);
        }
        return "";
    }

    public static /* synthetic */ String IL1Iii(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        if (installerPackageName != null) {
            return Ilil(installerPackageName);
        }
        return "";
    }

    public static /* synthetic */ String ILil(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo != null && Build.VERSION.SDK_INT >= 24) {
            return String.valueOf(applicationInfo.minSdkVersion);
        }
        return "";
    }
}
