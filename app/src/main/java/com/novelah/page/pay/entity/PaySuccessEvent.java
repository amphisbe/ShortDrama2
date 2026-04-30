package com.novelah.page.pay.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class PaySuccessEvent implements Serializable {
    public boolean showToast;
    public int state;

    public PaySuccessEvent(int i, boolean z) {
        this.state = i;
        this.showToast = z;
    }
}
