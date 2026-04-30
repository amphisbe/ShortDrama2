package com.inmobi.media;

import com.inmobi.adquality.models.AdQualityResult;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2269k0 implements Va {
    public final /* synthetic */ C2333o0 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Dd c;
    public final /* synthetic */ String d;

    @Override // com.inmobi.media.Va
    public final void a(Object obj) {
        String result = (String) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        this.a.a("file saved - " + result + " , isReporting - " + this.b);
        C2333o0 c2333o0 = this.a;
        Dd process = this.c;
        String beacon = this.d;
        boolean z = this.b;
        c2333o0.getClass();
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(process, "process");
        Intrinsics.checkNotNullParameter(beacon, "beacon");
        Unit unit = null;
        if (z) {
            c2333o0.a(new AdQualityResult(result, null, beacon, c2333o0.k.toString()), false);
            return;
        }
        c2333o0.f.remove(process);
        AdQualityResult adQualityResult = c2333o0.i;
        if (adQualityResult != null) {
            adQualityResult.setImageLocation(result);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            c2333o0.i = new AdQualityResult(result, null, beacon, null, 8, null);
        }
        c2333o0.a("file is saved. result - " + c2333o0.i);
        c2333o0.a(true);
    }

    public C2269k0(C2333o0 c2333o0, boolean z, Dd dd, String str) {
        this.a = c2333o0;
        this.b = z;
        this.c = dd;
        this.d = str;
    }

    @Override // com.inmobi.media.Va
    public final void onError(Exception exc) {
        C2333o0 c2333o0 = this.a;
        Dd process = this.c;
        c2333o0.getClass();
        Intrinsics.checkNotNullParameter(process, "process");
        c2333o0.a(exc, "error in running process - ".concat(Dd.class.getSimpleName()));
        c2333o0.f.remove(process);
        c2333o0.a(true);
    }
}
