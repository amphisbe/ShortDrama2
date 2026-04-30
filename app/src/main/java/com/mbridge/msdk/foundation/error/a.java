package com.mbridge.msdk.foundation.error;

import android.text.TextUtils;
import android.util.SparseArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class a {
    private static final SparseArray<String> a;

    public static String a(int i) {
        String str = a.get(i);
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static int b(int i) {
        if (i == 880023) {
            return 2;
        }
        if (i == 880035) {
            return 0;
        }
        if (i == 880038) {
            return 21;
        }
        if (i == 880048) {
            return 9;
        }
        switch (i) {
            case com.smartdigimkt.y.b.b /* 880001 */:
                return 0;
            case com.smartdigimkt.y.b.c /* 880002 */:
                return 1;
            case com.smartdigimkt.y.b.d /* 880003 */:
                return 3;
            case com.smartdigimkt.y.b.e /* 880004 */:
                return 4;
            case com.smartdigimkt.y.b.f /* 880005 */:
                return 5;
            case com.smartdigimkt.y.b.g /* 880006 */:
                return 6;
            case com.smartdigimkt.y.b.h /* 880007 */:
                return 7;
            case com.smartdigimkt.y.b.i /* 880008 */:
                return 8;
            case com.smartdigimkt.y.b.j /* 880009 */:
                return 9;
            case com.smartdigimkt.y.b.k /* 880010 */:
                return 10;
            default:
                switch (i) {
                    case com.smartdigimkt.y.b.l /* 880012 */:
                        return 12;
                    case com.smartdigimkt.y.b.m /* 880013 */:
                        return 13;
                    case com.smartdigimkt.y.b.n /* 880014 */:
                        return 14;
                    case com.smartdigimkt.y.b.o /* 880015 */:
                        return 15;
                    case com.smartdigimkt.y.b.p /* 880016 */:
                        return 16;
                    case com.smartdigimkt.y.b.q /* 880017 */:
                        return 17;
                    case com.smartdigimkt.y.b.r /* 880018 */:
                        return 18;
                    case com.smartdigimkt.y.b.s /* 880019 */:
                        return 19;
                    case com.smartdigimkt.y.b.t /* 880020 */:
                        return 20;
                    case com.smartdigimkt.y.b.u /* 880021 */:
                        return 11;
                    default:
                        return com.smartdigimkt.y.b.x;
                }
        }
    }

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        a = sparseArray;
        sparseArray.put(com.smartdigimkt.y.b.v, "exception when request");
        sparseArray.put(com.smartdigimkt.y.b.b, "v3 params invalid");
        sparseArray.put(com.smartdigimkt.y.b.c, "v3 request error");
        sparseArray.put(com.smartdigimkt.y.b.d, "v3 response error");
        sparseArray.put(com.smartdigimkt.y.b.e, "video download error");
        sparseArray.put(com.smartdigimkt.y.b.f, "big template download error");
        sparseArray.put(com.smartdigimkt.y.b.g, "template download error");
        sparseArray.put(com.smartdigimkt.y.b.h, "endcard template download error");
        sparseArray.put(com.smartdigimkt.y.b.M, "image download error");
        sparseArray.put(com.smartdigimkt.y.b.i, "big template render error");
        sparseArray.put(com.smartdigimkt.y.b.j, "template render error");
        sparseArray.put(com.smartdigimkt.y.b.k, "load time out error");
        sparseArray.put(com.smartdigimkt.y.b.l, "render half img fail");
        sparseArray.put(com.smartdigimkt.y.b.m, "write marid fail");
        sparseArray.put(com.smartdigimkt.y.b.n, "download js file fail");
        sparseArray.put(com.smartdigimkt.y.b.o, "isready false error");
        sparseArray.put(com.smartdigimkt.y.b.p, "current unit is loading");
        sparseArray.put(com.smartdigimkt.y.b.q, "adn no offer fill");
        sparseArray.put(com.smartdigimkt.y.b.r, "local return empty");
        sparseArray.put(com.smartdigimkt.y.b.u, "app already install");
        sparseArray.put(com.smartdigimkt.y.b.s, "ad over cap");
        sparseArray.put(com.smartdigimkt.y.b.t, "load exception");
        sparseArray.put(com.smartdigimkt.y.b.w, "v3 time out");
        sparseArray.put(com.smartdigimkt.y.b.x, "unknown error");
        sparseArray.put(com.smartdigimkt.y.b.y, com.smartdigimkt.d0.b.a);
        sparseArray.put(com.smartdigimkt.y.b.z, "auto refresh fail because unitId status is pause or stop");
        sparseArray.put(com.smartdigimkt.y.b.A, "download resource fail");
        sparseArray.put(com.smartdigimkt.y.b.a, "has exception happen : ");
        sparseArray.put(com.smartdigimkt.y.b.B, "view width or height is 0 or view size is too small");
        sparseArray.put(com.smartdigimkt.y.b.C, "AD display requires webView but current environment not included");
        sparseArray.put(com.smartdigimkt.y.b.D, "view is null");
        sparseArray.put(com.smartdigimkt.y.b.E, "webView was destroyed");
        sparseArray.put(com.smartdigimkt.y.b.F, "unitId is null");
        sparseArray.put(com.smartdigimkt.y.b.G, "campaign is filtered");
        sparseArray.put(com.smartdigimkt.y.b.H, "render dynamic view fail");
        sparseArray.put(com.smartdigimkt.y.b.I, "bid token is null");
        sparseArray.put(com.smartdigimkt.y.b.J, "view container is null");
        sparseArray.put(com.smartdigimkt.y.b.K, "AD parameter setting error");
        sparseArray.put(com.smartdigimkt.y.b.L, "cb is open");
        sparseArray.put(com.smartdigimkt.y.b.N, "db restore failed");
        sparseArray.put(com.smartdigimkt.y.b.O, "network no connection error");
        sparseArray.put(880049, "load second request error");
        sparseArray.put(880042, "Check ad init code because ad init error");
        sparseArray.put(880043, "Ad has error because campaign is null");
        sparseArray.put(880044, "Ad load or show environment error");
        sparseArray.put(880045, "Ad render timeout");
        sparseArray.put(880046, "Ad can not show because view is null");
        sparseArray.put(880047, "Campaign image url is null");
        sparseArray.put(880048, "Ad web resource render fail");
        sparseArray.put(890001, "context or unitid is null");
        sparseArray.put(890002, "load failed");
        sparseArray.put(890003, "show fail : unexpected destroy");
        sparseArray.put(890004, "play error");
        sparseArray.put(890005, "no adapter_model");
        sparseArray.put(890006, "no isReadyCampaign");
        sparseArray.put(890007, "all campaign is loading");
        sparseArray.put(890008, "dynamicBean parse Exception");
        sparseArray.put(890009, "show parse Exception");
        sparseArray.put(890010, "activityPresenter create exception");
        sparseArray.put(890011, "network is exception");
        sparseArray.put(990001, "build Exception");
    }

    public static String b(int i, String str) {
        return i + "#" + a.get(i) + "#" + str;
    }

    public static b a(int i, String str) {
        return new b(i, str);
    }
}
