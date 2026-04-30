package com.smartdigimkt.sdk.basead.ui;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.i7.d;
import com.smartdigimkt.m3.i;
import com.smartdigimkt.m3.j;
import com.smartdigimkt.o8.b;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class BaseNewStyleSDKSplashATView extends BaseSdkSplashATView {

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    int f29312l1;
    int m1;
    private boolean n1;

    public BaseNewStyleSDKSplashATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSplashATView, com.smartdigimkt.sdk.basead.ui.BaseATView
    public void a() {
        super.a();
        getMaterialRealSize();
    }

    public BaseNewStyleSDKSplashATView(Context context, com.smartdigimkt.v6.a aVar, f fVar, com.smartdigimkt.f5.a aVar2) {
        super(context, aVar, fVar, aVar2);
    }

    public void getMaterialRealSize() {
        String strS = this.g0.s();
        if (TextUtils.isEmpty(strS)) {
            if (this.g0.l0() <= 0 || this.g0.j0() <= 0) {
                return;
            }
            this.f29312l1 = this.g0.l0();
            this.m1 = this.g0.j0();
            return;
        }
        int[] iArrA = b.a(j.a().a(1, strS));
        if (iArrA != null) {
            this.f29312l1 = iArrA[0];
            this.m1 = iArrA[1];
        }
    }

    @Override // com.smartdigimkt.sdk.basead.ui.BaseSplashATView
    public void a(boolean z, int i) {
        int i2;
        super.a(z, i);
        if (this.n1) {
            return;
        }
        this.n1 = true;
        com.smartdigimkt.v6.a aVar = this.f0;
        f fVar = this.g0;
        boolean zA = i.a(aVar);
        int i3 = 2;
        if (this.f29312l1 > this.m1) {
            i2 = 2;
        } else {
            i2 = 2;
            i3 = 1;
        }
        d.a(aVar, fVar, zA, 1, i3, BaseSdkSplashATView.isSinglePicture(this.g0, this.f0.t) ? i2 : 1, this.y0, this.z0);
    }
}
