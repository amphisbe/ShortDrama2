package com.google.gson.internal.sql;

import com.google.gson.LlLI1;
import com.google.gson.internal.bind.IL1Iii;
import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IL1Iii.ILil f27443I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final boolean f27444IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final IL1Iii.ILil f27445ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final LlLI1 f27446Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final LlLI1 f7749IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final LlLI1 f7750lLi1LL;

    /* JADX INFO: renamed from: com.google.gson.internal.sql.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class C0474IL1Iii extends IL1Iii.ILil {
        @Override // com.google.gson.internal.bind.IL1Iii.ILil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Date mo6912IL(java.util.Date date) {
            return new Date(date.getTime());
        }

        public C0474IL1Iii(Class cls) {
            super(cls);
        }
    }

    public class ILil extends IL1Iii.ILil {
        @Override // com.google.gson.internal.bind.IL1Iii.ILil
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public Timestamp mo6912IL(java.util.Date date) {
            return new Timestamp(date.getTime());
        }

        public ILil(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        f27444IL1Iii = z;
        if (z) {
            f27445ILil = new C0474IL1Iii(Date.class);
            f27443I1I = new ILil(Timestamp.class);
            f7749IL = SqlDateTypeAdapter.f27447ILil;
            f27446Ilil = SqlTimeTypeAdapter.f27449ILil;
            f7750lLi1LL = SqlTimestampTypeAdapter.f27451ILil;
            return;
        }
        f27445ILil = null;
        f27443I1I = null;
        f7749IL = null;
        f27446Ilil = null;
        f7750lLi1LL = null;
    }
}
