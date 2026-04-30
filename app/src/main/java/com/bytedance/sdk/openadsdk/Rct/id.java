package com.bytedance.sdk.openadsdk.Rct;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class id {
    private final AudioManager gb;
    private int pFY = -1;
    private boolean ax = false;

    public int gb() {
        return this.pFY;
    }

    public void gb(boolean z) {
        gb(z, false);
    }

    public id(Context context) {
        this.gb = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public void gb(boolean z, boolean z2) {
        if (this.gb == null) {
            return;
        }
        int i = 0;
        if (z) {
            int iCzi = DeviceUtils.Czi();
            if (iCzi != 0) {
                this.pFY = iCzi;
            } else if (!z2) {
                return;
            }
            gb(3, 0, 0);
            this.ax = true;
            return;
        }
        int iId = this.pFY;
        if (iId == 0) {
            iId = DeviceUtils.id() / 15;
        } else {
            if (iId == -1) {
                if (!z2) {
                    return;
                } else {
                    iId = DeviceUtils.id() / 15;
                }
            }
            this.pFY = -1;
            gb(3, iId, i);
            this.ax = true;
        }
        i = 1;
        this.pFY = -1;
        gb(3, iId, i);
        this.ax = true;
    }

    private void gb(int i, int i2, int i3) {
        try {
            this.gb.setStreamVolume(i, i2, i3);
        } catch (Throwable unused) {
        }
    }
}
