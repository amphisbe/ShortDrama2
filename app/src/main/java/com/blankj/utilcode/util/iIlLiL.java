package com.blankj.utilcode.util;

import android.app.Application;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class iIlLiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static Application f24824IL1Iii;

    public interface IL1Iii {
    }

    public static Application IL1Iii() {
        Application application = f24824IL1Iii;
        if (application != null) {
            return application;
        }
        ILil(I11L.m4109L11I());
        if (f24824IL1Iii == null) {
            throw new NullPointerException("reflect failed.");
        }
        I11L.m4115il();
        return f24824IL1Iii;
    }

    public static void ILil(Application application) {
        if (application == null) {
            return;
        }
        Application application2 = f24824IL1Iii;
        if (application2 == null) {
            f24824IL1Iii = application;
            I11L.LlLI1(application);
            I11L.iIlLiL();
        } else {
            if (application2.equals(application)) {
                return;
            }
            I11L.llliI(f24824IL1Iii);
            f24824IL1Iii = application;
            I11L.LlLI1(application);
        }
    }
}
