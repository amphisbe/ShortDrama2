package com.smartdigimkt.u2;

import com.smartdigimkt.expressad.video.module.AnythinkClickMiniCardView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class g extends i {
    private AnythinkClickMiniCardView X;

    @Override // com.smartdigimkt.u2.i, com.smartdigimkt.u2.f, com.smartdigimkt.t2.a
    public void a(int i, Object obj) {
        boolean z = false;
        switch (i) {
            case 100:
                AnythinkClickMiniCardView anythinkClickMiniCardView = this.X;
                if (anythinkClickMiniCardView != null) {
                    anythinkClickMiniCardView.webviewshow();
                    AnythinkClickMiniCardView anythinkClickMiniCardView2 = this.X;
                    anythinkClickMiniCardView2.onSelfConfigurationChanged(anythinkClickMiniCardView2.getResources().getConfiguration());
                }
                break;
            case 101:
            case 102:
                z = true;
                break;
            case 103:
                i = 107;
                break;
        }
        if (z) {
            return;
        }
        super.a(i, obj);
    }

    public g(AnythinkClickMiniCardView anythinkClickMiniCardView, com.smartdigimkt.t2.a aVar) {
        super(aVar);
        this.X = anythinkClickMiniCardView;
    }
}
