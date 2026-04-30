package com.smartdigimkt.u2;

import com.smartdigimkt.expressad.video.signal.factory.IJSFactory;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class c extends d {
    private IJSFactory m0;

    public c(IJSFactory iJSFactory, com.smartdigimkt.x.d dVar, com.smartdigimkt.d3.c cVar, com.smartdigimkt.c3.c cVar2, String str, String str2, com.smartdigimkt.t2.a aVar, int i, boolean z) {
        super(dVar, cVar2, cVar, str, str2, aVar, i, z);
        this.m0 = iJSFactory;
        if (iJSFactory == null) {
            this.W = false;
        }
    }

    @Override // com.smartdigimkt.u2.d, com.smartdigimkt.u2.k, com.smartdigimkt.u2.f, com.smartdigimkt.t2.a
    public void a(int i, Object obj) {
        if (this.W) {
            if (i != 8) {
                if (i == 105) {
                    this.m0.getJSNotifyProxy().a(3, obj.toString());
                    i = -1;
                } else if (i == 107) {
                    this.m0.getJSContainerModule().showVideoClickView(-1);
                    this.m0.getJSVideoModule().setCover(false);
                    this.m0.getJSVideoModule().videoOperate(1);
                } else if (i == 112) {
                    this.m0.getJSVideoModule().setCover(true);
                    this.m0.getJSVideoModule().videoOperate(2);
                } else if (i == 115) {
                    com.smartdigimkt.x2.j jSVideoModule = this.m0.getJSVideoModule();
                    this.m0.getJSContainerModule().resizeMiniCard(jSVideoModule.getBorderViewWidth(), jSVideoModule.getBorderViewHeight(), jSVideoModule.getBorderViewRadius());
                }
            } else if (this.m0.getJSContainerModule().showAlertWebView()) {
                this.m0.getJSVideoModule().alertWebViewShowed();
            } else {
                this.m0.getJSVideoModule().showAlertView();
            }
        }
        super.a(i, obj);
    }
}
