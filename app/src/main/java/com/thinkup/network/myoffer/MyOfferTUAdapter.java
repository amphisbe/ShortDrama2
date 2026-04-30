package com.thinkup.network.myoffer;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.s8.a;
import com.smartdigimkt.sdk.api.AdError;
import com.smartdigimkt.sdk.api.SDMAdConst;
import com.smartdigimkt.sdk.api.SDMAdRequest;
import com.smartdigimkt.sdk.api.format.SDMNativeAd;
import com.smartdigimkt.sdk.api.format.SDMNativeLoadListener;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferNative;
import com.thinkup.core.api.BaseAd;
import com.thinkup.core.api.MediationInitCallback;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.core.api.TUBaseAdInternalAdapter;
import com.thinkup.core.api.TUInitMediation;
import com.thinkup.nativead.unitgroup.api.CustomNativeAdapter;
import com.thinkup.network.adx.AdxTUConst;
import com.thinkup.network.adx.AdxTUInitManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class MyOfferTUAdapter extends CustomNativeAdapter {
    String m;
    MyOfferTUNativeAd n;
    SDMMyOfferNative o;
    private String o0 = "";
    private Map<String, Object> oo = new HashMap();

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void destory() {
        SDMMyOfferNative sDMMyOfferNative = this.o;
        if (sDMMyOfferNative != null) {
            sDMMyOfferNative.destroy();
            this.o = null;
        }
        if (this.n != null) {
            this.n = null;
        }
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter
    public BaseAd getBaseAdObject(Context context) {
        MyOfferTUNativeAd myOfferTUNativeAd = this.n;
        if (myOfferTUNativeAd == null || !myOfferTUNativeAd.isValid()) {
            return null;
        }
        return this.n;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkName() {
        return "MyOffer";
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.o0;
    }

    @Override // com.thinkup.core.api.TUBaseAdAdapter, com.thinkup.core.api.ITUBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        this.oo.put(SDMAdConst.EXTRA_PARAMS.E_L_PARAMS, 1);
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public void loadCustomNetworkAd(final Context context, final Map<String, Object> map, final Map<String, Object> map2) {
        this.o0 = TUInitMediation.getStringFromMap(map, a.C0852a.e, "");
        String stringFromMap = TUInitMediation.getStringFromMap(map, TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID);
        this.m = stringFromMap;
        if (TextUtils.isEmpty(stringFromMap)) {
            notifyATLoadFail("", "placement id is empty");
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        String stringFromMap2 = TUInitMediation.getStringFromMap(map, TUAdConst.NETWORK_REQUEST_PARAMS_KEY.ADX_PLACEMENT_ID);
        this.m = stringFromMap2;
        if (TextUtils.isEmpty(stringFromMap2)) {
            notifyATLoadFail("", "placement id is empty");
        } else {
            AdxTUInitManager.getInstance().initSDK(context, map, new MediationInitCallback() { // from class: com.thinkup.network.myoffer.MyOfferTUAdapter.1
                @Override // com.thinkup.core.api.MediationInitCallback
                public final void onFail(String str) {
                    MyOfferTUAdapter.this.notifyATLoadFail("", str);
                }

                @Override // com.thinkup.core.api.MediationInitCallback
                public final void onSuccess() {
                    String stringFromMap3;
                    int i;
                    Map map3 = map2;
                    int i2 = 0;
                    if (map3 != null) {
                        int intFromMap = TUInitMediation.getIntFromMap(map3, "key_width", 0);
                        int intFromMap2 = TUInitMediation.getIntFromMap(map2, "key_height", 0);
                        stringFromMap3 = TUInitMediation.getStringFromMap(map2, AdxTUConst.NATIVE_VIDEO_AUTO_PLAY, "1");
                        i2 = intFromMap;
                        i = intFromMap2;
                    } else {
                        stringFromMap3 = "";
                        i = 0;
                    }
                    MyOfferTUAdapter myOfferTUAdapter = MyOfferTUAdapter.this;
                    myOfferTUAdapter.o = new SDMMyOfferNative(context, myOfferTUAdapter.m);
                    SDMAdRequest.Builder customEventMap = new SDMAdRequest.Builder().setExtraMap(map).setCustomEventMap(MyOfferTUAdapter.this.oo);
                    if (!TextUtils.isEmpty(stringFromMap3)) {
                        customEventMap.setNativeVideoAutoPlay(stringFromMap3);
                    }
                    if (i2 > 0) {
                        customEventMap.setAdWidth(i2);
                    }
                    if (i > 0) {
                        customEventMap.setAdHeight(i);
                    }
                    MyOfferTUAdapter.this.o.setListener(new SDMNativeLoadListener() { // from class: com.thinkup.network.myoffer.MyOfferTUAdapter.1.1
                        @Override // com.smartdigimkt.sdk.api.format.SDMNativeLoadListener
                        public final void onAdLoadFail(AdError adError) {
                            MyOfferTUAdapter.this.notifyATLoadFail(adError.getCode(), adError.getMessage());
                        }

                        @Override // com.smartdigimkt.sdk.api.format.SDMNativeLoadListener
                        public final void onAdLoaded(SDMNativeAd sDMNativeAd) {
                            if (sDMNativeAd == null) {
                                MyOfferTUAdapter.this.notifyATLoadFail("", "return empty");
                                return;
                            }
                            MyOfferTUNativeAd myOfferTUNativeAd = new MyOfferTUNativeAd(applicationContext, sDMNativeAd);
                            myOfferTUNativeAd.setNetworkInfoMap(MyOfferTUAdapter.this.o.getExtraInfoMap());
                            if (((TUBaseAdInternalAdapter) MyOfferTUAdapter.this).mLoadListener != null) {
                                ((TUBaseAdInternalAdapter) MyOfferTUAdapter.this).mLoadListener.onAdCacheLoaded(myOfferTUNativeAd);
                            } else {
                                MyOfferTUAdapter.this.n = myOfferTUNativeAd;
                            }
                        }
                    });
                    MyOfferTUAdapter.this.o.load(customEventMap.build());
                }
            });
        }
    }

    @Override // com.thinkup.core.api.ITUBaseAdAdapter
    public String getNetworkSDKVersion() {
        return AdxTUInitManager.getInstance().getNetworkVersion();
    }
}
