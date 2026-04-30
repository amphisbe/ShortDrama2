package com.smartdigimkt.z2;

import android.app.Activity;
import com.smartdigimkt.expressad.video.module.AnythinkContainerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class o extends e {
    private Activity n;
    private AnythinkContainerView o;

    public o(Activity activity, AnythinkContainerView anythinkContainerView) {
        this.n = activity;
        this.o = anythinkContainerView;
    }

    @Override // com.smartdigimkt.z2.e, com.smartdigimkt.x2.g
    public void a(int i, String str) {
        Activity activity;
        super.a(i, str);
        int iIntValue = 1;
        if (i != 1) {
            if (i == 2 && (activity = this.n) != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (this.o != null) {
            try {
                iIntValue = Integer.valueOf(str).intValue();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.o.showVideoClickView(iIntValue);
        }
    }
}
