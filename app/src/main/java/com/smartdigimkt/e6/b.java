package com.smartdigimkt.e6;

import android.text.TextUtils;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.smartdigimkt.c6.e;
import com.smartdigimkt.c6.f;
import com.smartdigimkt.f6.h0;
import com.smartdigimkt.f6.i0;
import com.smartdigimkt.f6.k;
import com.smartdigimkt.f6.k0;
import com.smartdigimkt.f6.l;
import com.smartdigimkt.f6.p;
import com.smartdigimkt.f6.t0;
import com.smartdigimkt.f6.v0;
import com.smartdigimkt.f6.x;
import com.vungle.ads.internal.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class b extends com.smartdigimkt.e6.a {
    private static final String[] g = {"video/mp4", "video/3gpp", "video/webm", "video/mkv"};
    private static final String h = b.class.getSimpleName();
    public static final int i = 1;
    public static final int j = 3;
    public static final int k = 2;
    private boolean a;
    private volatile b b;
    private v0 f;
    private ArrayList<t0> c = new ArrayList<>();
    private ArrayList<h0> e = new ArrayList<>();
    private ArrayList<k> d = new ArrayList<>();

    public static class a {
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 2;
        public static final int f = 3;
        public static final int g = 4;
        public static final int h = 5;
        public static final int i = 6;
        public static final int j = 7;
        public static final int k = 8;
        public static final int l = 9;
        public static final int m = 10;
        public static final int n = 11;
        public static final int o = 12;
        public static final int p = 13;
        public static final int q = 14;
        public static final int r = 15;
        public static final int s = 16;
        public static final int t = 17;
        public static final int u = 18;
        public static final int v = 19;
        public static final int w = 20;
        public static final int x = 21;
        public static final String[] y = {"creativeView", "start", "firstQuartile", "midpoint", "thirdQuartile", "complete", "mute", "unmute", "pause", "rewind", "resume", Constants.TEMPLATE_TYPE_FULLSCREEN, "exitFullscreen", "expand", "collapse", "acceptInvitation", "acceptInvitationLinear", "closeLinear", "close", "skip", "error", "impression", "click"};
        private int a;
        private String b;

        private int a(String str) {
            int i2 = 0;
            while (true) {
                String[] strArr = y;
                if (i2 >= strArr.length) {
                    return -1;
                }
                if (strArr[i2].equals(str)) {
                    return i2;
                }
                i2++;
            }
        }

        public String b() {
            return this.b;
        }

        public a(String str, String str2) {
            this.a = a(str);
            this.b = str2;
        }

        public int a() {
            return this.a;
        }
    }

    private String a(String str) {
        int iIndexOf;
        if (str == null || str.isEmpty() || (iIndexOf = str.indexOf("<")) <= 0) {
            return null;
        }
        return str.substring(iIndexOf);
    }

    @VisibleForTesting
    public static boolean c(String str) {
        if (!TextUtils.isEmpty(str)) {
            int i2 = 0;
            while (true) {
                String[] strArr = g;
                if (i2 >= strArr.length) {
                    break;
                }
                if (str.equalsIgnoreCase(strArr[i2])) {
                    return true;
                }
                i2++;
            }
        }
        return false;
    }

    public ArrayList<k> b() {
        return this.d;
    }

    public List<String> d() {
        ArrayList arrayList = new ArrayList();
        if (this.b != null && this.b.d() != null) {
            arrayList.addAll(this.b.d());
        }
        return arrayList;
    }

    public ArrayList<h0> e() {
        return this.e;
    }

    public ArrayList<t0> f() {
        return this.c;
    }

    public v0 g() {
        return this.f;
    }

    public String h() {
        if (this.f.a() == null) {
            return null;
        }
        for (com.smartdigimkt.f6.a aVar : this.f.a()) {
            if (aVar.d() != null && aVar.d().h() != null) {
                return aVar.d().h().a();
            }
        }
        return null;
    }

    public String i(b bVar, int i2) {
        if (this.b != null) {
            return this.b.i(bVar, i2);
        }
        com.smartdigimkt.f6.a aVar = bVar.f.a().get(i2);
        if (aVar == null || aVar.b() == null || aVar.b().e() == null) {
            return null;
        }
        for (p pVar : aVar.b().e()) {
            if (pVar.e() != null) {
                return pVar.e().e();
            }
        }
        return null;
    }

    public String j(b bVar, int i2) {
        if (this.b != null) {
            return this.b.j(bVar, i2);
        }
        com.smartdigimkt.f6.a aVar = bVar.f.a().get(i2);
        if (aVar == null || aVar.b() == null || aVar.b().e() == null) {
            return null;
        }
        for (p pVar : aVar.b().e()) {
            if (pVar.e() != null) {
                return pVar.e().b().a();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean k() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.a     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L16
            com.smartdigimkt.e6.b r0 = r1.b     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            com.smartdigimkt.e6.b r0 = r1.b     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.k()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L16
            goto L14
        L12:
            r0 = move-exception
            goto L19
        L14:
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            monitor-exit(r1)
            return r0
        L19:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.e6.b.k():boolean");
    }

    private void b(String str) throws XmlPullParserException, IOException {
        String strA = a(str);
        if (strA != null) {
            str = strA;
        }
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.nextTag();
        this.f = new v0(xmlPullParserNewPullParser);
    }

    public ArrayList<k> e(b bVar, int i2) {
        ArrayList<k> arrayListA = a(bVar.f, i2);
        if (arrayListA != null) {
            this.d.addAll(arrayListA);
        }
        if (bVar.b != null) {
            e(bVar.b, i2);
        }
        return this.d;
    }

    public String f(b bVar, int i2) {
        com.smartdigimkt.f6.a aVar = bVar.f.a().get(i2);
        if (aVar == null || aVar.b() == null || aVar.b().f() == null) {
            return null;
        }
        return aVar.b().f().a();
    }

    public String g(b bVar, int i2) {
        com.smartdigimkt.f6.a aVar = bVar.f.a().get(i2);
        if (aVar == null || aVar.b() == null || aVar.b().g() == null) {
            return null;
        }
        return aVar.b().g().a();
    }

    public b(String str) throws com.smartdigimkt.c6.b {
        this.a = false;
        try {
            b(str);
            this.a = true;
        } catch (Throwable th) {
            throw new com.smartdigimkt.c6.b("-3", th.getLocalizedMessage());
        }
    }

    public String a(b bVar, int i2, int i3) {
        ArrayList arrayList = new ArrayList();
        if (this.b != null) {
            this.b.a(this.b, i2, i3);
            return null;
        }
        Iterator<p> it = bVar.f.a().get(i2).b().e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            p next = it.next();
            if (next.e() != null && next.e().d() != null) {
                for (k0 k0Var : next.e().d()) {
                    if (c(k0Var.j())) {
                        arrayList.add(k0Var);
                    }
                }
                if (arrayList.size() != 0) {
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        if (i4 >= arrayList.size()) {
                            i4 = i6;
                            break;
                        }
                        k0 k0Var2 = (k0) arrayList.get(i4);
                        int i7 = e.a((CharSequence) k0Var2.l()) ? 0 : Integer.parseInt(k0Var2.l());
                        if (i7 == i3) {
                            break;
                        }
                        int iAbs = Math.abs(i3 - i7);
                        if (i5 == 0 || iAbs < i5) {
                            i6 = i4;
                            i5 = iAbs;
                        }
                        i4++;
                    }
                    return ((k0) arrayList.get(i4)).k();
                }
            }
        }
        return null;
    }

    public ArrayList<t0> c(v0 v0Var, int i2) {
        com.smartdigimkt.f6.a aVar = v0Var.a().get(i2);
        if (aVar.b() != null) {
            if (aVar.b().e() == null) {
                return null;
            }
            for (p pVar : aVar.b().e()) {
                if (pVar.e() != null) {
                    return pVar.e().f();
                }
            }
            return null;
        }
        if (aVar.d() == null || aVar.d().c() == null || aVar.d().c() == null) {
            return null;
        }
        for (p pVar2 : aVar.d().c()) {
            if (pVar2.e() != null) {
                return pVar2.e().f();
            }
            if (pVar2.f() != null) {
                return pVar2.f().b();
            }
        }
        return null;
    }

    public String d(b bVar, int i2) {
        if (this.b != null) {
            return this.b.d(this.b, i2);
        }
        com.smartdigimkt.f6.a aVar = bVar.f.a().get(i2);
        if (aVar.b().e() == null) {
            return null;
        }
        for (p pVar : aVar.b().e()) {
            if (pVar.e() != null && pVar.e().g() != null && pVar.e().g().a() != null) {
                return pVar.e().g().a().b();
            }
        }
        return null;
    }

    public ArrayList<h0> h(b bVar, int i2) {
        if (b(bVar.f, i2) != null) {
            this.e.addAll(b(bVar.f, i2));
        }
        if (bVar.b != null) {
            h(bVar.b, i2);
        }
        return this.e;
    }

    public ArrayList<h0> b(v0 v0Var, int i2) {
        com.smartdigimkt.f6.a aVar = v0Var.a().get(i2);
        if (aVar.b() != null) {
            return aVar.b().i();
        }
        if (aVar.d() != null) {
            return aVar.d().g();
        }
        return null;
    }

    public int i() {
        try {
            return Integer.parseInt(this.f.a().get(0).b().e().get(0).e().d().get(0).l());
        } catch (Exception unused) {
            return 0;
        }
    }

    public b j() {
        return this.b;
    }

    public com.smartdigimkt.f6.e b(b bVar, int i2) {
        ArrayList<x> arrayListA;
        com.smartdigimkt.f6.a aVar = bVar.f.a().get(i2);
        if (aVar != null && aVar.b() != null) {
            if (aVar.b().c() != null) {
                return aVar.b().c();
            }
            if (aVar.b().h() != null && (arrayListA = aVar.b().h().a()) != null) {
                for (x xVar : arrayListA) {
                    if (xVar.a() != null) {
                        return xVar.a();
                    }
                }
            }
        }
        return null;
    }

    public ArrayList<t0> c(b bVar, int i2) {
        if (c(bVar.f, i2) != null) {
            this.c.addAll(c(bVar.f, i2));
        }
        if (bVar.b != null) {
            c(bVar.b, i2);
        }
        return this.c;
    }

    public ArrayList<String> a(f.a aVar) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (t0 t0Var : this.c) {
            if (t0Var.a().equals(a.y[aVar.ordinal()])) {
                arrayList.add(t0Var.b());
            }
        }
        return arrayList;
    }

    public int c() {
        try {
            return Integer.parseInt(this.f.a().get(0).b().e().get(0).e().d().get(0).e());
        } catch (Exception unused) {
            return 0;
        }
    }

    public String a(b bVar, int i2) {
        com.smartdigimkt.f6.a aVar = bVar.f.a().get(i2);
        if (aVar == null || aVar.b() == null || aVar.b().b() == null) {
            return null;
        }
        return aVar.b().b().a();
    }

    private ArrayList<k> a(v0 v0Var, int i2) {
        com.smartdigimkt.f6.a aVar = v0Var.a().get(i2);
        if (aVar.b() != null) {
            if (aVar.b().e() == null) {
                return null;
            }
            for (p pVar : aVar.b().e()) {
                if (pVar.e() != null && pVar.e().g() != null && pVar.e().g().b() != null) {
                    return pVar.e().g().b();
                }
            }
            return null;
        }
        if (aVar.d() == null || aVar.d().c() == null || aVar.d().c() == null) {
            return null;
        }
        for (p pVar2 : aVar.d().c()) {
            if (pVar2.e() != null && pVar2.e().g() != null && pVar2.e().g().b() != null) {
                return pVar2.e().g().b();
            }
        }
        return null;
    }

    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        if (this.b != null && this.b.a() != null) {
            arrayList.addAll(this.b.a());
        }
        return arrayList;
    }

    public static l a(@NonNull i0 i0Var) {
        l lVar = null;
        if (i0Var.e() == null) {
            return null;
        }
        Iterator<p> it = i0Var.e().iterator();
        while (it.hasNext()) {
            ArrayList<l> arrayListC = it.next().c();
            if (arrayListC != null && arrayListC.size() != 0) {
                for (int i2 = 0; i2 < arrayListC.size(); i2++) {
                    try {
                        l lVar2 = arrayListC.get(i2);
                        if (a(lVar2, lVar) == 1) {
                            lVar = lVar2;
                        }
                    } catch (IllegalArgumentException e) {
                        e.getMessage();
                    }
                }
            }
        }
        return lVar;
    }

    private static int a(l lVar, l lVar2) throws IllegalArgumentException {
        int iA;
        int iA2;
        if (lVar == null && lVar2 == null) {
            throw new IllegalArgumentException("No companions to compare");
        }
        if (lVar == null) {
            return 2;
        }
        if (lVar2 == null) {
            return 1;
        }
        Integer numA = a(lVar);
        Integer numA2 = a(lVar2);
        if (numA == null && numA2 == null) {
            throw new IllegalArgumentException("No companion resources to compare");
        }
        if (numA == null) {
            return 2;
        }
        if (numA2 == null || numA.intValue() < numA2.intValue()) {
            return 1;
        }
        if (numA.intValue() <= numA2.intValue() && (iA = a(lVar.q(), lVar.k())) >= (iA2 = a(lVar2.q(), lVar2.k()))) {
            return iA > iA2 ? 1 : 0;
        }
        return 2;
    }

    private static int a(String str, String str2) {
        return (e.a((CharSequence) str) ? 0 : Integer.parseInt(str)) * (e.a((CharSequence) str2) ? 0 : Integer.parseInt(str2));
    }

    public static Integer a(l lVar) {
        if (lVar == null) {
            return null;
        }
        if (lVar.l() != null) {
            return 1;
        }
        if (lVar.o() != null) {
            return 2;
        }
        return lVar.m() != null ? 3 : null;
    }

    public static t0 a(ArrayList<t0> arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (t0 t0Var : arrayList) {
            if (t0Var.a().equals("creativeView")) {
                return t0Var;
            }
        }
        return null;
    }

    public void a(b bVar) {
        this.b = bVar;
    }
}
