package com.smartdigimkt.r6;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class g extends d {
    a h;

    public interface a {
        void a(PackageInfo packageInfo);
    }

    public g(Context context, String str, a aVar) {
        super(context, str, "", 0L);
        this.h = aVar;
    }

    @Override // com.smartdigimkt.r6.e
    public int a() {
        return 3;
    }

    @Override // com.smartdigimkt.r6.e
    public b c() {
        PackageInfo packageInfoC = !TextUtils.isEmpty(this.a) ? com.smartdigimkt.n8.c.c(this.b, this.a) : null;
        a aVar = this.h;
        if (aVar != null) {
            aVar.a(packageInfoC);
        }
        return null;
    }

    public g(Context context, String str, String str2, long j) {
        super(context, str, str2, j);
    }
}
