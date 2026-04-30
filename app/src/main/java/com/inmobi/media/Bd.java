package com.inmobi.media;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Bd {
    public final InterfaceC2513z5 a;
    public int b = 101;
    public final ArrayList c = CollectionsKt.arrayListOf(101);
    public final LinkedHashMap d;

    public Bd(InterfaceC2513z5 interfaceC2513z5) {
        this.a = interfaceC2513z5;
        List listListOf = CollectionsKt.listOf((Object[]) new C2394re[]{new C2394re(101, 1, 102, new C2409sd(this)), new C2394re(101, 4, 104, new C2425td(this)), new C2394re(102, 2, 103, new C2441ud(this)), new C2394re(102, 3, 104, new C2457vd(this)), new C2394re(102, 4, 104, new C2473wd(this)), new C2394re(102, 8, 107, new C2489xd(this)), new C2394re(102, 5, 105, new C2505yd(this)), new C2394re(103, 5, 105, new C2521zd(this)), new C2394re(106, 5, 105, new Ad(this)), new C2394re(106, 7, 105, new C2250id(this)), new C2394re(103, 8, 107, new C2266jd(this)), new C2394re(103, 4, 104, new C2282kd(this)), new C2394re(106, 2, 106, new C2298ld(this)), new C2394re(106, 4, 104, new C2314md(this)), new C2394re(106, 8, 107, new C2330nd(this)), new C2394re(104, 8, 107, new C2346od(this)), new C2394re(105, 7, 106, new C2362pd(this)), new C2394re(105, 4, 104, new C2378qd(this)), new C2394re(105, 2, 105, new C2393rd(this))});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            C2394re c2394re = (C2394re) obj;
            linkedHashMap.put(TuplesKt.to(Integer.valueOf(c2394re.a), Integer.valueOf(c2394re.b)), obj);
        }
        this.d = linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final Integer a(int i) {
        String str;
        C2394re c2394re = (C2394re) this.d.get(TuplesKt.to(Integer.valueOf(this.b), Integer.valueOf(i)));
        if (c2394re == null) {
            return Integer.valueOf(this.b);
        }
        c2394re.d.invoke();
        StringBuilder sb = new StringBuilder("Transition: ");
        Map map = Cd.a;
        int i2 = this.b;
        Map map2 = Cd.a;
        sb.append((String) map2.get(Integer.valueOf(i2)));
        sb.append(" --[");
        switch (i) {
            case 1:
                str = "IMRAID_LOAD_WEBVIEW";
                break;
            case 2:
                str = "FIRE_AD_READY";
                break;
            case 3:
                str = "FIRE_AD_FAILED";
                break;
            case 4:
                str = "ON_RENDER_PROCESS_GONE";
                break;
            case 5:
                str = "SHOW_WEBVIEW";
                break;
            case 6:
                str = "IMRAID_RENDERED";
                break;
            case 7:
                str = "IMRAID_FOCUS_CHANGE";
                break;
            case 8:
                str = "IMRAID_DESTROY_WEBVIEW";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        sb.append("]--> ");
        sb.append((String) map2.get(Integer.valueOf(c2394re.c)));
        System.out.println((Object) sb.toString());
        this.c.add(Integer.valueOf(c2394re.c));
        InterfaceC2513z5 interfaceC2513z5 = this.a;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).a("StateMachine", "history - " + this.c);
        }
        this.b = c2394re.c;
        return null;
    }
}
