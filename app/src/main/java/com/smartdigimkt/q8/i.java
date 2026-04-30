package com.smartdigimkt.q8;

import android.content.Context;
import com.smartdigimkt.m6.a;
import com.smartdigimkt.sdk.api.SDMAdRequest;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class i {
    public static final String c = "i";
    private final int a;
    private final String b;

    public class a implements Runnable {
        final /* synthetic */ Context X;
        final /* synthetic */ int Y;
        final /* synthetic */ SDMAdRequest Z;
        final /* synthetic */ k e0;

        public a(Context context, int i, SDMAdRequest sDMAdRequest, k kVar) {
            this.X = context;
            this.Y = i;
            this.Z = sDMAdRequest;
            this.e0 = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.smartdigimkt.n8.n.a(i.this.b, com.smartdigimkt.n8.f.a(String.valueOf(i.this.a)), a.r.v, "start", "", true);
            com.smartdigimkt.u8.e eVar = new com.smartdigimkt.u8.e();
            eVar.a(new com.smartdigimkt.u8.g()).a(new com.smartdigimkt.u8.c()).a(new com.smartdigimkt.u8.h()).a(new com.smartdigimkt.u8.f()).a(new com.smartdigimkt.u8.b()).a(new com.smartdigimkt.u8.a());
            eVar.c(new com.smartdigimkt.s8.b(this.X, i.this.b, i.this.a, this.Y, this.Z, this.e0));
        }
    }

    public void a(Context context, k kVar, SDMAdRequest sDMAdRequest) {
        a(context, kVar, sDMAdRequest, 0);
    }

    public i(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public void a(Context context, k kVar, SDMAdRequest sDMAdRequest, int i) {
        com.smartdigimkt.l7.b.a().g(new a(context, i, sDMAdRequest, kVar));
    }
}
