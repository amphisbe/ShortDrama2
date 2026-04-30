package com.novelah.net.request;

import com.example.mvvm.baseNet.BaseRequest;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.Lil;
import com.example.mvvm.utils.MainConstant;
import com.novelah.App;
import com.novelah.util.AbstractC3166Lil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class AdEventRequest extends BaseRequest {
    private String action;
    private String adId;
    private String appId;
    private String planId;
    private Map<String, String> properties;
    private String sourceId;

    public AdEventRequest(String str, String str2, String str3) {
        super("adEvent", "1.0");
        this.appId = AbstractC3166Lil.ILil(App.instance);
        this.sourceId = MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, "");
        this.action = str;
        this.planId = str2;
        this.adId = str3;
        HashMap map = new HashMap();
        this.properties = map;
        map.put("_os", "android");
        this.properties.put("_userId", Lil.m4426IL());
        this.properties.put(" _appVerson", AppUtils.INSTANCE.appVersionName(App.instance));
    }
}
