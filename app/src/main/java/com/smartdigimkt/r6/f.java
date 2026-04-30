package com.smartdigimkt.r6;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.n8.p;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class f extends d {
    @Override // com.smartdigimkt.r6.e
    public int a() {
        return 1;
    }

    public f(Context context, String str, String str2, long j) {
        super(context, str, str2, j);
    }

    @Override // com.smartdigimkt.r6.e
    public b c() {
        String strA;
        boolean z;
        long jCurrentTimeMillis;
        if (System.currentTimeMillis() - this.d > h.e().i()) {
            strA = com.smartdigimkt.n8.c.d(this.b, this.a);
            p.b(this.b, "sdm_sdk", "det" + this.c, strA);
            p.b(this.b, "sdm_sdk", "det_time_" + this.c, System.currentTimeMillis());
            z = true;
        } else {
            strA = p.a(this.b, "sdm_sdk", "det" + this.c, "");
            z = false;
        }
        String str = strA;
        String str2 = this.a;
        String str3 = this.c;
        if (z) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = this.d;
        }
        return new b(str2, str3, z, jCurrentTimeMillis, !TextUtils.isEmpty(str), str);
    }
}
