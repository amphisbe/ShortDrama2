package com.smartdigimkt.b2;

import com.smartdigimkt.expressad.video.bt.module.ATTempContainer;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class f extends ATTempContainer.i.a {
    private h c;

    public f(h hVar) {
        this.c = hVar;
    }

    @Override // com.smartdigimkt.expressad.video.bt.module.ATTempContainer.i.a, com.smartdigimkt.expressad.video.bt.module.ATTempContainer.i
    public void a(String str) {
        super.a(str);
        h hVar = this.c;
        if (hVar != null) {
            hVar.onShowFail(str);
        }
    }
}
