package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import android.util.Pair;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import com.safedk.android.utils.n;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class h extends e {
    private static final String q = "VastAdParser";
    private static final CharSequence r = "acao/yes";
    public static final LinkedHashSetWithItemLimit<i> p = new LinkedHashSetWithItemLimit<>(50);

    public static class a {
        private boolean a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private List<Pair<String, String>> i;
        private List<String> j;
        private List<String> k;
        private List<String> l;
        private List<String> m;
        private List<String> n;
        private List<String> o;
        private List<String> p;
        private List<String> q;
        private List<String> r;
        private List<String> s;
        private String t;

        a(String str, String str2, String str3, String str4, ArrayList<String> arrayList, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7, List<String> list8, boolean z, String str5, List<String> list9, String str6, List<Pair<String, String>> list10, String str7) {
            this.a = false;
            this.k = new ArrayList();
            this.l = new ArrayList();
            this.m = new ArrayList();
            this.n = new ArrayList();
            this.o = new ArrayList();
            this.d = str;
            this.e = str2;
            this.b = str3;
            this.c = str4;
            this.k = arrayList;
            this.l = list;
            this.m = list2;
            this.n = list3;
            this.o = list4;
            this.p = list5;
            this.q = list6;
            this.r = list7;
            this.s = list8;
            this.a = z;
            this.g = z ? str5 : null;
            this.j = list9;
            this.h = str6;
            this.i = list10;
            this.t = str7;
            Logger.v(h.q, "Vast ad created: vastAdId=", str, " adSystem=", str2);
            Logger.v(h.q, "clickUrl=", str3);
            Logger.v(h.q, "videoUrl=", str4);
            Object[] objArr = new Object[2];
            objArr[0] = "prefetchResourceUrls=";
            String str8 = AbstractJsonLexerKt.NULL;
            objArr[1] = arrayList != null ? arrayList.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr);
            Object[] objArr2 = new Object[2];
            objArr2[0] = "staticResourceUrls=";
            objArr2[1] = list != null ? list.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr2);
            Object[] objArr3 = new Object[2];
            objArr3[0] = "scriptResourceUrls=";
            objArr3[1] = list2 != null ? list2.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr3);
            Object[] objArr4 = new Object[2];
            objArr4[0] = "htmlResourceUrls=";
            objArr4[1] = list3 != null ? list3.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr4);
            Object[] objArr5 = new Object[2];
            objArr5[0] = "videoCompletedUrls=";
            objArr5[1] = list5 != null ? list5.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr5);
            Object[] objArr6 = new Object[2];
            objArr6[0] = "videoTrackingEventUrls=";
            objArr6[1] = list6 != null ? list6.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr6);
            Object[] objArr7 = new Object[2];
            objArr7[0] = "clickTrackingUrls=";
            objArr7[1] = list7 != null ? list7.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr7);
            Object[] objArr8 = new Object[2];
            objArr8[0] = "companionClickTrackingUrls=";
            objArr8[1] = list8 != null ? list8.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr8);
            Logger.v(h.q, "containsMediaFileWithJsAppAttribute=", Boolean.valueOf(z));
            Logger.v(h.q, "adParameters=", str5);
            Object[] objArr9 = new Object[2];
            objArr9[0] = "impressionUrls=";
            objArr9[1] = list9 != null ? list9.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr9);
            Object[] objArr10 = new Object[2];
            objArr10[0] = "mediaUrlList=";
            objArr10[1] = list10 != null ? list10.toString() : str8;
            Logger.v(h.q, objArr10);
            Logger.v(h.q, "vastDocVersion=", str7);
        }

        a(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String str4) {
            this.a = false;
            this.k = new ArrayList();
            this.l = new ArrayList();
            this.m = new ArrayList();
            this.n = new ArrayList();
            this.o = new ArrayList();
            this.d = str;
            this.e = str2;
            this.f = str3;
            this.j = list;
            this.p = list2;
            this.q = list3;
            this.r = list4;
            this.s = list5;
            this.t = str4;
            Logger.v(h.q, "Vast ad created: vastAdId=", str, " adSystem=", str2);
            Logger.v(h.q, "vastAdUri=", str3);
            Object[] objArr = new Object[2];
            objArr[0] = "videoCompletedUrls=";
            String str5 = AbstractJsonLexerKt.NULL;
            objArr[1] = list2 != null ? list2.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr);
            Object[] objArr2 = new Object[2];
            objArr2[0] = "videoTrackingEventUrls=";
            objArr2[1] = list3 != null ? list3.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr2);
            Object[] objArr3 = new Object[2];
            objArr3[0] = "clickTrackingUrls=";
            objArr3[1] = list4 != null ? list4.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr3);
            Object[] objArr4 = new Object[2];
            objArr4[0] = "companionClickTrackingUrls=";
            objArr4[1] = list5 != null ? list5.toString() : AbstractJsonLexerKt.NULL;
            Logger.v(h.q, objArr4);
            Object[] objArr5 = new Object[2];
            objArr5[0] = "impressionUrls=";
            objArr5[1] = list != null ? list.toString() : str5;
            Logger.v(h.q, objArr5);
            Logger.v(h.q, "vastDocVersion=", str4);
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.d;
        }

        public void a(String str) {
            this.d = str;
        }

        public String d() {
            return this.e;
        }

        public void b(String str) {
            this.e = str;
        }

        public String e() {
            return this.f;
        }

        public void c(String str) {
            this.f = str;
        }

        public String f() {
            return this.g;
        }

        public String g() {
            return this.h;
        }

        public List<String> h() {
            ArrayList arrayList = new ArrayList();
            List<Pair<String, String>> list = this.i;
            if (list != null) {
                Iterator<Pair<String, String>> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().second);
                }
            }
            return arrayList;
        }

        public List<String> i() {
            return this.j;
        }

        public void a(List<String> list) {
            this.j = list;
        }

        public List<String> j() {
            return this.k;
        }

        public List<String> k() {
            return this.l;
        }

        public List<String> l() {
            return this.m;
        }

        public List<String> m() {
            return this.n;
        }

        public List<String> n() {
            return this.o;
        }

        public List<String> o() {
            return this.p;
        }

        public void b(List<String> list) {
            this.p = list;
        }

        public List<String> p() {
            return this.q;
        }

        public void c(List<String> list) {
            this.q = list;
        }

        public List<String> q() {
            return this.r;
        }

        public void d(List<String> list) {
            this.r = list;
        }

        public List<String> r() {
            return this.s;
        }

        public void e(List<String> list) {
            this.s = list;
        }

        public boolean s() {
            return this.a && !u();
        }

        public String t() {
            return this.t;
        }

        public void d(String str) {
            this.t = str;
        }

        private boolean u() {
            for (Pair<String, String> pair : this.i) {
                String str = (String) pair.first;
                String str2 = (String) pair.second;
                if (str.startsWith("video")) {
                    Logger.d(h.q, "video file exists: ", str2);
                    return true;
                }
            }
            Logger.printFullVerboseLog(h.q, "video file doesn't exist: ", this.i);
            return false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("vastAdId=");
            String str = this.d;
            String string = AbstractJsonLexerKt.NULL;
            if (str == null) {
                str = AbstractJsonLexerKt.NULL;
            }
            sb.append(str);
            sb.append(", adSystem=");
            String str2 = this.e;
            if (str2 == null) {
                str2 = AbstractJsonLexerKt.NULL;
            }
            sb.append(str2);
            sb.append(", clickUrl=");
            String str3 = this.b;
            if (str3 == null) {
                str3 = AbstractJsonLexerKt.NULL;
            }
            sb.append(str3);
            sb.append(", videoUrl=");
            String str4 = this.c;
            if (str4 == null) {
                str4 = AbstractJsonLexerKt.NULL;
            }
            sb.append(str4);
            sb.append(", vastAdUri=");
            String str5 = this.f;
            if (str5 == null) {
                str5 = AbstractJsonLexerKt.NULL;
            }
            sb.append(str5);
            sb.append(", mediaUrlList=");
            List<Pair<String, String>> list = this.i;
            if (list != null) {
                string = list.toString();
            }
            sb.append(string);
            return sb.toString();
        }
    }

    public static ArrayList<a> a(String str, boolean z, String str2, boolean z2) {
        ArrayList<a> arrayList = new ArrayList<>();
        List<String> listA = n.a(com.safedk.android.utils.g.a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Ad(?:(?: +|%20)id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)[\\s\\S]*?(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Ad(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34), str);
        if (listA.isEmpty()) {
            Logger.d(q, "No ad blocks detected, exiting");
            return arrayList;
        }
        String strC = c(str);
        Iterator<String> it = listA.iterator();
        while (it.hasNext()) {
            a aVarA = a(it.next(), z, str2);
            if (aVarA != null) {
                arrayList.add(aVarA);
                if (TextUtils.isEmpty(aVarA.t()) && z2) {
                    aVarA.d(strC);
                    Logger.d(q, "parse multiple - updating vast doc version to= ", strC);
                }
            }
        }
        return arrayList;
    }

    private static String c(String str) {
        return n.e(com.safedk.android.utils.g.a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)VAST[^>]*version(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([0-9.]+)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)"), str);
    }

    private static String a(String str, String str2) throws UnsupportedEncodingException {
        if (CreativeInfoManager.a(str2, AdNetworkConfiguration.SHOULD_DECODE_AD_TAG_TWICE, false) && str.contains("%25")) {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            Logger.d(q, "Decoding URL - url was decoded once");
            if (strDecode.contains("%25")) {
                String strDecode2 = URLDecoder.decode(strDecode, "UTF-8");
                Logger.d(q, "Decoding URL - url was decoded twice");
                return strDecode2;
            }
            return strDecode;
        }
        return str;
    }

    public static a a(String str, boolean z, String str2) {
        int i;
        String str3;
        String strA;
        String str4;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strC = c(str);
            Logger.d(q, "Vast document version: ", strC);
            if (a(com.safedk.android.utils.g.a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)((.*?)(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34), str, -1, z).isEmpty()) {
                Logger.d(q, "No ad blocks detected, exiting");
                return null;
            }
            List<String> listA = a(com.safedk.android.utils.g.a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(Creative|Ad)(?:(?: +|%20)id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(.*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:(?: +|%20).*?)?)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 34), str, 2, z);
            if (listA.isEmpty()) {
                str3 = null;
            } else {
                String strA2 = a(listA.get(0), false);
                Logger.d(q, "Ad ID detected: ", strA2);
                str3 = strA2;
            }
            List<String> listA2 = a(com.safedk.android.utils.g.a(a("VASTAdTagURI"), 2), str, 1, z);
            if (listA2.isEmpty()) {
                strA = null;
            } else {
                strA = a(CreativeInfoManager.e(str2), a(k.g(a(listA2.get(0), z)), str2));
                Logger.printFullVerboseLog(q, "Vast ad uri added to followed urls : ", strA);
                a(new f(strA));
            }
            List<String> listA3 = a(com.safedk.android.utils.g.a(a("AdSystem"), 2), str, 1, z);
            if (listA3.isEmpty()) {
                str4 = null;
            } else {
                String strA3 = a(listA3.get(0), false);
                Logger.d(q, "Ad system detected : ", strA3);
                str4 = strA3;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = a(com.safedk.android.utils.g.a(a("Impression"), 2), str, 1, z).iterator();
            while (it.hasNext()) {
                String strReplace = k.g(a(it.next(), z)).replace("\\/", "/");
                arrayList.add(strReplace);
                Logger.d(q, "impression url identified : ", strReplace);
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            List<String> listA4 = a(com.safedk.android.utils.g.a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Tracking(?:[\\s]|%20)event(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?([\\s\\S]*?)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)([\\s\\S]*?)(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Tracking(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 2), str, 1, 2, z);
            for (int i2 = 0; i2 < listA4.size(); i2 += 2) {
                listA4.get(i2);
                arrayList2.add(k.g(a(listA4.get(i2 + 1), z)));
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator<String> it2 = a(com.safedk.android.utils.g.a(a("ClickTracking"), 2), str, 1, z).iterator();
            while (it2.hasNext()) {
                arrayList4.add(k.g(a(it2.next(), z)));
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator<String> it3 = a(com.safedk.android.utils.g.a(a("CompanionClickTracking"), 2), str, 1, z).iterator();
            while (it3.hasNext()) {
                arrayList5.add(k.g(a(it3.next(), z)));
            }
            if (strA != null) {
                return a(strA, str3, str4, arrayList, arrayList3, arrayList2, arrayList4, arrayList5, strC);
            }
            i = 2;
            try {
                return a(str, z, str, str3, str4, arrayList, arrayList3, arrayList2, arrayList4, arrayList5, strC);
            } catch (Throwable th) {
                th = th;
                new CrashReporter().caughtException(th);
                Object[] objArr = new Object[i];
                objArr[0] = "failed to parse vast data";
                objArr[1] = th;
                Logger.e(q, objArr);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            i = 2;
        }
    }

    private static a a(String str, String str2, String str3, List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, String str4) {
        if (str != null) {
            Logger.d(q, "vast ad uri detected: ", str);
            return new a(str2, str3, str, list, list2, list3, list4, list5, str4);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03c2  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.safedk.android.analytics.brandsafety.creatives.h.a a(java.lang.String r33, boolean r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.util.List<java.lang.String> r38, java.util.List<java.lang.String> r39, java.util.List<java.lang.String> r40, java.util.List<java.lang.String> r41, java.util.List<java.lang.String> r42, java.lang.String r43) {
        /*
            Method dump skipped, instruction units count: 1116
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.h.a(java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.lang.String):com.safedk.android.analytics.brandsafety.creatives.h$a");
    }

    private static void a(String str, boolean z, List<String> list, Pattern pattern) {
        Iterator<String> it = a(pattern, str, 1, z).iterator();
        while (it.hasNext()) {
            String strZ = n.z(it.next());
            List<String> listA = a(a(), strZ, 1, z);
            if (!listA.isEmpty()) {
                strZ = listA.get(0);
            }
            try {
                new URL(strZ);
                list.add(strZ);
            } catch (MalformedURLException e) {
                Logger.d(q, "resources inner text is malformed. cannot add this url to the resources list");
            }
        }
    }

    public static boolean b(String str) {
        return com.safedk.android.utils.g.a("VAST.*/VAST", 34).matcher(str).find();
    }

    public static void a(String str, String[] strArr, String str2) {
        List<String> listA = a(com.safedk.android.utils.g.a(a("VASTAdTagURI"), 2), str, 1, true);
        if (!listA.isEmpty()) {
            String strG = k.g(a(listA.get(0), true));
            Logger.printFullVerboseLog(q, "Vast ad uri added to followed urls : ", strG);
            a(new f(a(strArr, strG)));
        }
    }

    private static String a(String[] strArr, String str) {
        if (strArr != null && strArr.length > 0) {
            String strA = k.a(str, strArr);
            Logger.d(q, "Vast ad uri, query params removed : ", strArr);
            return strA;
        }
        return str;
    }

    protected static void a(i iVar) {
        p.add(iVar);
    }

    protected static String a(Pair<String, String> pair) {
        String[] strArrSplit = ((String) pair.first).split("/");
        if (strArrSplit.length > 1 && "video".equals(strArrSplit[0])) {
            return strArrSplit[1];
        }
        return null;
    }

    public static Pattern j() {
        return com.safedk.android.utils.g.a(a("VAST"), 2);
    }

    public static Pattern k() {
        return com.safedk.android.utils.g.a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)Creative[^s]?(?:id(?:\\\\+x3D|%3d|=)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)([0-9]+)(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;))?.*?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)[\\s\\S]*?(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)Creative(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)", 2);
    }
}
