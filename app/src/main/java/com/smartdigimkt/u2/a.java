package com.smartdigimkt.u2;

import android.app.Activity;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class a extends f {
    private Activity W;
    private com.smartdigimkt.x.d X;

    public a(Activity activity, com.smartdigimkt.x.d dVar) {
        this.W = activity;
        this.X = dVar;
    }

    @Override // com.smartdigimkt.u2.f, com.smartdigimkt.t2.a
    public void a(int i, Object obj) {
        Activity activity;
        super.a(i, obj);
        if (i == 106 && (activity = this.W) != null && this.X != null) {
            activity.finish();
        }
    }
}
