package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class I11li1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public volatile Logger f26707I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Object f26708IL1Iii = new Object();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f26709ILil;

    public Logger IL1Iii() {
        Logger logger = this.f26707I1I;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f26708IL1Iii) {
            try {
                Logger logger2 = this.f26707I1I;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f26709ILil);
                this.f26707I1I = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public I11li1(Class cls) {
        this.f26709ILil = cls.getName();
    }
}
