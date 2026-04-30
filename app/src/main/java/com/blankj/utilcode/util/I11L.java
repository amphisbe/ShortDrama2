package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import com.blankj.utilcode.util.iIlLiL;
import java.io.File;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class I11L {
    public static void I11li1(Runnable... runnableArr) {
        for (Runnable runnable : runnableArr) {
            lIlii.ILil().execute(runnable);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public static LlLI1 m4105ILl() {
        return LlLI1.IL1Iii("Utils");
    }

    public static Activity Lil() {
        return lL.f24844LLL.m4166L11I();
    }

    public static void LlLI1(Application application) {
        lL.f24844LLL.m4169il(application);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static Application m4109L11I() {
        return lL.f24844LLL.m4164IiL();
    }

    public static void addOnAppStatusChangedListener(iIlLiL.IL1Iii iL1Iii) {
        lL.f24844LLL.addOnAppStatusChangedListener(iL1Iii);
    }

    public static void llliI(Application application) {
        lL.f24844LLL.Lil(application);
    }

    public static void removeOnAppStatusChangedListener(iIlLiL.IL1Iii iL1Iii) {
        lL.f24844LLL.removeOnAppStatusChangedListener(iL1Iii);
    }

    public static void I11L(Runnable runnable, long j) {
        lIlii.m4160lLi1LL(runnable, j);
    }

    public static boolean I1I(File file) {
        return IiL.ILil(file);
    }

    public static void IL1Iii(Activity activity) {
        Ll1.IL1Iii(activity);
    }

    public static File ILL(String str) {
        return IiL.I1I(str);
    }

    public static boolean ILil(File file) {
        return IiL.IL1Iii(file);
    }

    public static void Ilil(Activity activity) {
        ILL.IL1Iii(activity);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m4106IL(CharSequence charSequence, CharSequence charSequence2) {
        return llL1ii.IL1Iii(charSequence, charSequence2);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static String m4107IiL() {
        return IL.I1I();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public static String m4108Ll1(Throwable th) {
        return iIi1.IL1Iii(th);
    }

    public static boolean iIi1(String str) {
        return llL1ii.I1I(str);
    }

    public static void iIlLiL() {
        I11li1(ILil.m4120lLi1LL());
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m4110iILLL1() {
        return IL.IL1Iii();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public static com.google.gson.I1I m4111lIiI() {
        return L11I.IL1Iii();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public static boolean m4112lIlii() {
        return Lil.IL1Iii();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public static boolean m4113llL1ii(Activity activity) {
        return IL1Iii.ILil(activity);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String m4114lLi1LL(String str) {
        return AbstractC1839il.IL1Iii(str);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static String m4115il() {
        return AbstractC1838ILl.IL1Iii();
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public static void m4116lL(Runnable runnable) {
        lIlii.Ilil(runnable);
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public static boolean m4117l(String str, String str2, boolean z) {
        return iILLL1.ILil(str, str2, z);
    }
}
