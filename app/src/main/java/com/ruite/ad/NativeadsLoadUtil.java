package com.ruite.ad;

import android.content.Context;
import android.text.TextUtils;
import com.ruite.ad.nativeMopub.NativeMoPubAdUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class NativeadsLoadUtil {
    private static NativeadsLoadUtil mNativeadsUtil;

    private void initFacebookNativeAd(Context context, AdListPositionResponse adListPositionResponse) {
    }

    private void initHyBidNativeAd(Context context, AdListPositionResponse adListPositionResponse) {
    }

    public void setHyBidAdTimeOut(int i) {
    }

    public void setTimeOut(int i) {
    }

    private List getAdData(Context context, AdListPositionResponse adListPositionResponse) {
        ArrayList arrayList = new ArrayList();
        if (adListPositionResponse.getAdresourceid().equals("2")) {
            arrayList.addAll(getFaceBookAds(context, adListPositionResponse));
            return arrayList;
        }
        if (adListPositionResponse.getAdresourceid().equals("6")) {
            arrayList.addAll(getAdproperAds(context));
            return arrayList;
        }
        adListPositionResponse.getAdresourceid().equals("7");
        return arrayList;
    }

    private List getAdproperAds(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(NativeadsAdproperUtil.getInstance().getNativeAds(true, context));
        return arrayList;
    }

    private List getFaceBookAds(Context context, AdListPositionResponse adListPositionResponse) {
        return new ArrayList();
    }

    private List getHyBidAds(Context context, AdListPositionResponse adListPositionResponse) {
        return new ArrayList();
    }

    public static NativeadsLoadUtil getInstance() {
        if (mNativeadsUtil == null) {
            synchronized (NativeadsLoadUtil.class) {
                try {
                    if (mNativeadsUtil == null) {
                        mNativeadsUtil = new NativeadsLoadUtil();
                    }
                } finally {
                }
            }
        }
        return mNativeadsUtil;
    }

    public List getNativeAdData(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        AdListPositionResponse adListPositionResponse = ADUtil.getAdListPositionResponse(str);
        if (adListPositionResponse != null) {
            if (str != GoogleADConstant.ARTICLELIST_INNER && adListPositionResponse.getUsedMainFlowState() == 1) {
                adListPositionResponse = ADUtil.getAdListPositionResponse(GoogleADConstant.ARTICLELIST_INNER);
            }
            if (adListPositionResponse != null) {
                String enableflag = adListPositionResponse.getEnableflag();
                if (!TextUtils.isEmpty(enableflag) && enableflag.equals("1") && !TextUtils.isEmpty(adListPositionResponse.getAdresourceid())) {
                    if (adListPositionResponse.getAdresourceid().equals("8")) {
                        arrayList.addAll(getAdData(context, adListPositionResponse));
                        if (adListPositionResponse.getItem() != null && adListPositionResponse.getItem().size() > 0) {
                            for (AdListPositionResponse adListPositionResponse2 : adListPositionResponse.getItem()) {
                                if (!TextUtils.isEmpty(adListPositionResponse2.getAdresourceid()) && adListPositionResponse2.getAdresourceid().equals("6")) {
                                    arrayList.addAll(getAdData(context, adListPositionResponse2));
                                    return arrayList;
                                }
                            }
                        }
                    } else {
                        arrayList.addAll(getAdData(context, adListPositionResponse));
                        if (adListPositionResponse.getItem() != null && adListPositionResponse.getItem().size() > 0) {
                            for (AdListPositionResponse adListPositionResponse3 : adListPositionResponse.getItem()) {
                                if (!TextUtils.isEmpty(adListPositionResponse3.getAdresourceid())) {
                                    arrayList.addAll(getAdData(context, adListPositionResponse3));
                                }
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private void initAd(Context context, AdListPositionResponse adListPositionResponse) {
        if (adListPositionResponse.getAdresourceid().equals("2")) {
            initFacebookNativeAd(context, adListPositionResponse);
        } else if (adListPositionResponse.getAdresourceid().equals("6")) {
            initAdproperAd(context);
        } else {
            adListPositionResponse.getAdresourceid().equals("7");
        }
    }

    private void initAdproperAd(Context context) {
        NativeadsAdproperUtil.getInstance().getNativeads(context);
    }

    public void setAdproperAdTimeOut(int i) {
        NativeadsAdproperUtil.getInstance().setTimeOut(i);
    }

    public void setMoPubTimeOut(int i) {
        NativeMoPubAdUtil.getInstance().setTimeOut(i);
    }

    public void setNumberOfAds(int i) {
        NativeMoPubAdUtil.getInstance().setMinNum(i);
    }
}
