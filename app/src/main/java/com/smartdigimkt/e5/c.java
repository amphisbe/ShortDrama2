package com.smartdigimkt.e5;

import android.content.Context;
import com.smartdigimkt.g8.b;
import com.smartdigimkt.n8.p;
import com.smartdigimkt.w6.f;
import com.smartdigimkt.w6.g;
import com.smartdigimkt.w6.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class c {
    private static volatile c c;
    private Object b = new Object();
    ConcurrentHashMap<String, ArrayList<String>> a = new ConcurrentHashMap<>();

    public class a implements Runnable {
        final /* synthetic */ g X;
        final /* synthetic */ String Y;
        final /* synthetic */ Context Z;
        final /* synthetic */ f e0;

        public a(g gVar, String str, Context context, f fVar) {
            this.X = gVar;
            this.Y = str;
            this.Z = context;
            this.e0 = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.this.b) {
                m mVar = (m) this.X;
                ArrayList<String> arrayList = c.this.a.get(this.Y);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    try {
                        JSONArray jSONArray = new JSONArray(p.a(this.Z, b.C0763b.i, this.Y, ""));
                        if (jSONArray.length() > 0) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                arrayList.add(jSONArray.optString(i));
                            }
                        }
                    } catch (Exception unused) {
                    }
                    c.this.a.put(this.Y, arrayList);
                }
                if (arrayList.size() >= mVar.T1()) {
                    arrayList.remove(arrayList.size() - 1);
                }
                arrayList.add(0, this.e0.L());
                p.b(this.Z, b.C0763b.i, this.Y, new JSONArray((Collection) arrayList).toString());
            }
        }
    }

    public static c a() {
        if (c == null) {
            synchronized (c.class) {
                try {
                    if (c == null) {
                        c = new c();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    private c() {
    }

    public void a(Context context, String str, f fVar, g gVar) {
        if (fVar.O() == 3 && (gVar instanceof m) && ((m) gVar).T1() > 0) {
            com.smartdigimkt.l7.b.a().g(new a(gVar, str, context, fVar));
        }
    }

    public String[] a(Context context, String str) {
        ArrayList<String> arrayList = this.a.get(str);
        if (arrayList == null) {
            try {
                JSONArray jSONArray = new JSONArray(p.a(context, b.C0763b.i, str, ""));
                if (jSONArray.length() > 0) {
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            arrayList2.add(jSONArray.optString(i));
                        } catch (Exception unused) {
                        }
                    }
                    arrayList = arrayList2;
                }
            } catch (Exception unused2) {
            }
        }
        if (arrayList == null) {
            return null;
        }
        this.a.put(str, arrayList);
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }

    public static String a(String str, String str2) {
        return str + str2;
    }
}
