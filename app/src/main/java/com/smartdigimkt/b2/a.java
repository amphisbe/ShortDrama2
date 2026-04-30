package com.smartdigimkt.b2;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a implements com.smartdigimkt.e3.a {
    private g a;

    @Override // com.smartdigimkt.e3.a
    public void onAdCloseWithIVReward(boolean z, int i) {
    }

    @Override // com.smartdigimkt.e3.a
    public void onAdClose(boolean z, String str, float f) {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onAdClose(z, str, f);
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onAdShow() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onAdShow();
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onEndcardShow() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onEndcardShow();
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onLoadSuccess() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onLoadSuccess();
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onShowFail(String str) {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onShowFail(str);
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onVideoAdClicked(com.smartdigimkt.x.d dVar) {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onVideoAdClicked(dVar);
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onVideoComplete() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onVideoComplete();
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onVideoLoadFail(String str) {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onVideoLoadFail(str);
        }
    }

    @Override // com.smartdigimkt.e3.a
    public void onVideoLoadSuccess() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.onVideoLoadSuccess();
        }
    }

    public a(g gVar) {
        this.a = gVar;
    }
}
