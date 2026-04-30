package com.smartdigimkt.e0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b extends f {
    private static final String b = "smartdigimkt_template/";
    private static final String c = "smartdigimkt_template/res/Movies";
    private static final String d = "smartdigimkt_template/res";
    private static final String e = "smartdigimkt_template/res/.Anythink_VC";
    private static final String f = "smartdigimkt_template/res/.anythink700";
    private static final String g = "smartdigimkt_template/res/img";
    private static final String h = "smartdigimkt_template/crashinfo";
    public static final String i = "smartdigimkt_template/other";
    private static final String j = "smartdigimkt_template/res/xml";
    private static final String k = "smartdigimkt_template/anythink/config";
    private static final String l = "smartdigimkt_template/res/res";
    private static final String m = "smartdigimkt_template/res/html";

    @Override // com.smartdigimkt.e0.f
    public List<e> b() {
        ArrayList<e> arrayList = new ArrayList<>();
        a(arrayList, a.ANYTHINK_RES_MANAGER_DIR, d);
        a(arrayList, a.AD_MOVIES, c).a(a.ANYTHINK_VC, e);
        e eVarA = a(arrayList, a.AD_ANYTHINK_700, f);
        eVarA.a(a.ANYTHINK_700_IMG, g);
        eVarA.a(a.ANYTHINK_700_XML, j);
        eVarA.a(a.ANYTHINK_700_CONFIG, k);
        eVarA.a(a.ANYTHINK_700_RES, l);
        eVarA.a(a.ANYTHINK_700_HTML, m);
        a aVar = a.ANYTHINK_OTHER;
        a(arrayList, aVar, i);
        a(arrayList, a.ANYTHINK_CRASH_INFO, h);
        a(arrayList, aVar, i);
        return arrayList;
    }

    public b(String str) {
        super(str);
    }
}
