package com.smartdigimkt.k3;

import android.content.Context;
import com.smartdigimkt.sdk.api.IExHandlerBaseAd;
import com.smartdigimkt.w6.f;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b implements IExHandlerBaseAd {
    private static volatile b b;
    private IExHandlerBaseAd a;

    public static abstract class a implements IExHandlerBaseAd.DataFetchListener {
        private f a;

        @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd.DataFetchListener
        public f getBaseAdContent() {
            return this.a;
        }

        public a(f fVar) {
            this.a = fVar;
        }
    }

    public static b a() {
        if (b == null) {
            synchronized (b.class) {
                try {
                    if (b == null) {
                        b = new b();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void addDataFetchListener(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        IExHandlerBaseAd iExHandlerBaseAd = this.a;
        if (iExHandlerBaseAd == null || dataFetchListener == null) {
            return;
        }
        iExHandlerBaseAd.addDataFetchListener(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void onAdxAdDestroy(Context context) {
        IExHandlerBaseAd iExHandlerBaseAd = this.a;
        if (iExHandlerBaseAd != null) {
            iExHandlerBaseAd.onAdxAdDestroy(context);
        }
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void pause(f fVar) {
        IExHandlerBaseAd iExHandlerBaseAd = this.a;
        if (iExHandlerBaseAd == null || fVar == null) {
            return;
        }
        iExHandlerBaseAd.pause(fVar);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void removeDataFetchListener(IExHandlerBaseAd.DataFetchListener dataFetchListener) {
        IExHandlerBaseAd iExHandlerBaseAd = this.a;
        if (iExHandlerBaseAd == null || dataFetchListener == null) {
            return;
        }
        iExHandlerBaseAd.removeDataFetchListener(dataFetchListener);
    }

    @Override // com.smartdigimkt.sdk.api.IExHandlerBaseAd
    public void updateOfferInfoWithDataInfo(f fVar) {
        IExHandlerBaseAd iExHandlerBaseAd = this.a;
        if (iExHandlerBaseAd == null || fVar == null) {
            return;
        }
        iExHandlerBaseAd.updateOfferInfoWithDataInfo(fVar);
    }

    private b() {
        com.smartdigimkt.s6.c cVarB = com.smartdigimkt.m6.b.p().b();
        if (cVarB != null) {
            this.a = cVarB.getBaseAdHandler();
        }
    }
}
