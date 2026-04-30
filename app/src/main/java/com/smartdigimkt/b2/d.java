package com.smartdigimkt.b2;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class d extends c {
    private static final String f = "H5ShowRewardListener";
    private com.smartdigimkt.a2.b d;
    private String e;

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void a(boolean z, com.smartdigimkt.d3.c cVar) {
        com.smartdigimkt.a2.b bVar = this.d;
        if (bVar != null) {
            bVar.a(this.e, z, cVar);
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onAdShow() {
        com.smartdigimkt.a2.b bVar = this.d;
        if (bVar != null) {
            bVar.d(this.e);
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onEndcardShow() {
        com.smartdigimkt.a2.b bVar = this.d;
        if (bVar != null) {
            bVar.a(this.e);
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onShowFail(String str) {
        com.smartdigimkt.a2.b bVar = this.d;
        if (bVar != null) {
            bVar.a(this.e, str);
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onVideoAdClicked(com.smartdigimkt.x.d dVar) {
        com.smartdigimkt.a2.b bVar = this.d;
        if (bVar != null) {
            bVar.a(this.e, dVar);
        }
    }

    @Override // com.smartdigimkt.b2.c, com.smartdigimkt.b2.h
    public void onVideoComplete() {
        com.smartdigimkt.a2.b bVar = this.d;
        if (bVar != null) {
            bVar.b(this.e);
        }
    }

    public d(com.smartdigimkt.a2.b bVar, String str) {
        this.d = bVar;
        this.e = str;
    }
}
