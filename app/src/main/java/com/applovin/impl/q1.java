package com.applovin.impl;

import com.applovin.impl.b6;
import com.applovin.impl.c2;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.share.internal.ShareConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class q1 extends d2 {
    private JSONObject i;

    public void a(String str, Throwable th) {
        a(str, th, new HashMap());
    }

    public void b() {
        this.i = JsonUtils.deserialize((String) this.a.a(v4.I));
    }

    public q1(com.applovin.impl.sdk.k kVar) {
        super(kVar, c2.b.ERROR);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void a(String str, String str2, Throwable th) {
        a(str, str2, th, new HashMap());
    }

    public void a(String str, String str2, Throwable th, Map map) {
        a(str + ":" + str2, th, map);
    }

    public void b(final String str, final String str2, final Throwable th) {
        this.a.r0().a((g5) new p6(this.a, "reportCaughtException", new Runnable() { // from class: com.applovin.impl.ii丨1
            @Override // java.lang.Runnable
            public final void run() {
                this.f3960ill.a(str, str2, th);
            }
        }), b6.b.OTHER);
    }

    public void a(String str, Throwable th, Map map) {
        map.put(ShareConstants.FEED_SOURCE_PARAM, str);
        map.put("top_main_method", th.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(map);
        for (Throwable th2 : th.getSuppressed()) {
            HashMap map2 = new HashMap();
            CollectionUtils.putStringIfValid(ShareConstants.FEED_SOURCE_PARAM, str, map2);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), map2);
            CollectionUtils.putStringIfValid("suppressed_throwable", th2.toString(), map2);
            arrayList.add(map2);
        }
        a(c2.A0, arrayList, 0L);
    }

    public void a(String str, String str2, com.applovin.impl.sdk.ad.b bVar) {
        HashMap map = new HashMap();
        map.put(ShareConstants.FEED_SOURCE_PARAM, str);
        map.put(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, str2);
        if (bVar != null) {
            map.putAll(e2.a((AppLovinAdImpl) bVar));
            map.putAll(e2.a(bVar));
            boolean zO0 = bVar.O0();
            map.put("is_video_stream", String.valueOf(zO0));
            if (zO0 && (bVar instanceof com.applovin.impl.sdk.ad.a)) {
                CollectionUtils.putStringIfValid("video_url", ((com.applovin.impl.sdk.ad.a) bVar).u1(), map);
            } else {
                CollectionUtils.putStringIfValid("video_url", bVar.S(), map);
            }
        }
        d(c2.F0, map);
    }

    public void a(String str, String str2, int i, String str3) {
        List listA = a(str2);
        boolean z = listA != null;
        if (z && listA.contains(Integer.valueOf(i))) {
            return;
        }
        if (z || i >= 400) {
            HashMap map = new HashMap(4);
            map.put(ShareConstants.FEED_SOURCE_PARAM, str);
            map.put("url", StringUtils.emptyIfNull(str2));
            map.put("code", String.valueOf(i));
            map.put(AnalyticsEvents.PARAMETER_SHARE_ERROR_MESSAGE, e2.a(str3));
            d(c2.I0, map);
        }
    }

    private List a(String str) {
        List<Integer> integerList = JsonUtils.getIntegerList(this.i, StringUtils.getHost(str), null);
        return integerList == null ? JsonUtils.getIntegerList(this.i, "default", null) : integerList;
    }
}
