package com.bytedance.adsdk.gb.pFY.gq;

import androidx.webkit.ProxyConfig;
import com.safedk.android.analytics.brandsafety.m;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum ax implements jK {
    QUESTION("?", 0),
    COLON(":", 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR(m.ac, 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS("-", 3),
    MULTI(ProxyConfig.MATCH_ALL_SCHEMES, 4),
    DIVISION("/", 4),
    MOD("%", 4);

    private static final Map<String, ax> YM = new HashMap(128);
    private static final Set<ax> ZMn = new HashSet();
    private final int BPf;
    private final String fw;

    public static ax gb(String str) {
        return YM.get(str);
    }

    static {
        for (ax axVar : values()) {
            YM.put(axVar.gb(), axVar);
            ZMn.add(axVar);
        }
    }

    public static boolean gb(jK jKVar) {
        return jKVar instanceof ax;
    }

    public int pFY() {
        return this.BPf;
    }

    ax(String str, int i) {
        this.fw = str;
        this.BPf = i;
    }

    public String gb() {
        return this.fw;
    }
}
