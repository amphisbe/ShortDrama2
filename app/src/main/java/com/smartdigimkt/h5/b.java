package com.smartdigimkt.h5;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.smartdigimkt.sdk.basead.ui.MraidBannerATView;
import com.smartdigimkt.sdk.basead.ui.SdkBannerATView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class b extends c {
    private final String i;
    com.smartdigimkt.f5.a j;

    @Override // com.smartdigimkt.h5.a
    public void a(Activity activity) {
    }

    @Override // com.smartdigimkt.h5.c
    public void c() {
        this.j = null;
    }

    public void a(com.smartdigimkt.f5.a aVar) {
        this.j = aVar;
    }

    public b(Context context, com.smartdigimkt.v6.a aVar, String str, boolean z) {
        super(context, aVar, str, z);
        this.i = getClass().getSimpleName();
    }

    public View h() {
        if (isReady()) {
            if (this.f.v0()) {
                return new MraidBannerATView(this.b, this.c, this.f, this.j);
            }
            return new SdkBannerATView(this.b, this.c, this.f, this.j);
        }
        return null;
    }
}
