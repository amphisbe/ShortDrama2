package org.htmlcleaner;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class llliI {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static String f32899Ilil = "${";

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static String f18960lLi1LL = "}";

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public String f32901IL1Iii;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Map f32900I1I = new LinkedHashMap();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public List f18961IL = new ArrayList();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f32902ILil = true;

    public Map I1I() {
        return this.f32900I1I;
    }

    public String ILil(String str, Map map) {
        if (str == null) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int iIndexOf = str.indexOf(f32899Ilil);
        int iIndexOf2 = -1;
        while (iIndexOf >= 0 && iIndexOf < str.length()) {
            stringBuffer.append(str.substring(iIndexOf2 + 1, iIndexOf));
            iIndexOf2 = str.indexOf(f18960lLi1LL, iIndexOf);
            if (iIndexOf2 > iIndexOf) {
                String str2 = map != null ? (String) map.get(str.substring(f32899Ilil.length() + iIndexOf, iIndexOf2).toLowerCase()) : "";
                stringBuffer.append(str2 != null ? str2.toString() : "");
            }
            iIndexOf = str.indexOf(f32899Ilil, Math.max(f18960lLi1LL.length() + iIndexOf2, iIndexOf + 1));
        }
        stringBuffer.append(str.substring(iIndexOf2 + 1));
        return stringBuffer.toString();
    }

    public boolean Ilil() {
        return (this.f32900I1I == null && this.f18961IL == null) ? false : true;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m15425IL() {
        return this.f32901IL1Iii;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public boolean m15426lLi1LL() {
        return this.f32902ILil;
    }

    public Map IL1Iii(Map map) {
        LinkedHashMap linkedHashMap;
        boolean zM15426lLi1LL = m15426lLi1LL();
        boolean zIlil = Ilil();
        if (!zIlil && zM15426lLi1LL) {
            return map;
        }
        if (zM15426lLi1LL) {
            linkedHashMap = new LinkedHashMap(map);
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        if (zIlil) {
            for (Map.Entry entry : I1I().entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str2 == null) {
                    linkedHashMap.remove(str);
                } else {
                    linkedHashMap.put(str, ILil(str2, map));
                }
            }
            Iterator it = this.f18961IL.iterator();
            while (it.hasNext()) {
                androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                Iterator it2 = map.entrySet().iterator();
                if (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    throw null;
                }
            }
        }
        return linkedHashMap;
    }
}
