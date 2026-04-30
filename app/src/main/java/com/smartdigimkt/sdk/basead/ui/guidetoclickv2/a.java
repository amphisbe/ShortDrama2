package com.smartdigimkt.sdk.basead.ui.guidetoclickv2;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.f5.h;
import com.smartdigimkt.sdk.basead.ui.guidetoclickv2.BaseG2CV2View;
import com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w5.g;
import com.smartdigimkt.w6.f;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class a {
    private Context a;
    private f b;
    private com.smartdigimkt.v6.a c;
    private RelativeLayout d;
    private int e;
    private View f;
    Queue<com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b> g;
    private com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b h;
    private c.a i;
    Map<String, Object> j;
    BaseG2CV2View.c k = new C0876a();

    /* JADX INFO: renamed from: com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a$a, reason: collision with other inner class name */
    public class C0876a implements BaseG2CV2View.c {
        public C0876a() {
        }

        @Override // com.smartdigimkt.sdk.basead.ui.guidetoclickv2.BaseG2CV2View.c
        public void a() {
            Object obj;
            Map<String, Object> map = a.this.j;
            if (map != null && (obj = map.get(g.a.c)) != null && (obj instanceof h)) {
                ((h) obj).a(2);
            }
            a.this.d();
        }

        @Override // com.smartdigimkt.sdk.basead.ui.guidetoclickv2.BaseG2CV2View.c
        public void b() {
            a.this.g();
        }
    }

    public static class b {
        public static int a = 180;
        public static int b = 50;
    }

    private void a() {
        this.g = new ConcurrentLinkedQueue();
        com.smartdigimkt.w6.g gVar = this.c.t;
        int iD1 = this.e == 3 ? gVar.D1() : com.smartdigimkt.n8.c.K(this.a);
        long jX = gVar.x();
        String strV = gVar.v();
        if (TextUtils.isEmpty(strV)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(strV);
            if (jSONArray.length() > 0) {
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("cgf_type", -1);
                    if (!a(iOptInt, iD1)) {
                        long jOptLong = jSONObjectOptJSONObject.optLong("cgf_st", -1L);
                        if (iOptInt > 0 && jOptLong >= 0) {
                            this.g.add(new com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b(this.a, this.b, this.c, this.e, new b.e(i + 1, iOptInt, jX, jOptLong, gVar.w(), iD1), this.d, this.f, this.i, this.k));
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private void e() {
        com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b bVar = this.h;
        if (bVar != null) {
            bVar.b();
            this.h = null;
        }
    }

    public void b() {
        com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b bVar = this.h;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void d() {
        com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b bVar = this.h;
        if (bVar != null) {
            bVar.a();
        }
        e();
        Queue<com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b> queue = this.g;
        if (queue != null) {
            queue.clear();
        }
    }

    public void f() {
        com.smartdigimkt.sdk.basead.ui.guidetoclickv2.b bVar = this.h;
        if (bVar != null) {
            bVar.c();
        } else {
            g();
        }
    }

    public a(Context context, f fVar, com.smartdigimkt.v6.a aVar, int i, RelativeLayout relativeLayout, View view, c.a aVar2) {
        this.a = context;
        this.b = fVar;
        this.c = aVar;
        this.e = i;
        this.d = relativeLayout;
        this.f = view;
        this.i = aVar2;
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        e();
        if (this.g.size() > 0) {
            this.h = this.g.poll();
            f();
        }
    }

    public void c() {
        f();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean a(int r6, int r7) {
        /*
            r5 = this;
            r0 = 0
            r1 = 3
            r2 = 1
            switch(r6) {
                case 1: goto L8e;
                case 2: goto L7c;
                case 3: goto L75;
                case 4: goto L66;
                case 5: goto L66;
                case 6: goto L8e;
                case 7: goto L8e;
                case 8: goto L15;
                case 9: goto L15;
                case 10: goto L15;
                case 11: goto L8e;
                case 12: goto L8e;
                case 13: goto L8;
                default: goto L6;
            }
        L6:
            goto L8d
        L8:
            com.smartdigimkt.v6.a r6 = r5.c
            int r6 = r6.b
            r3 = 4
            if (r6 == r3) goto L11
            if (r6 != r1) goto L8d
        L11:
            if (r7 != r2) goto L8d
            goto L8c
        L15:
            com.smartdigimkt.v6.a r1 = r5.c
            int r1 = r1.b
            if (r1 != r2) goto L1e
            if (r7 != r2) goto L1e
            goto L1f
        L1e:
            r0 = r2
        L1f:
            if (r0 != 0) goto L65
            r7 = 9
            if (r6 != r7) goto L32
            com.smartdigimkt.j5.a r7 = com.smartdigimkt.j5.a.a()
            java.lang.String r1 = "g2c_chop"
            boolean r7 = r7.d(r1)
            if (r7 != 0) goto L32
            r0 = r2
        L32:
            r7 = 10
            r1 = 8
            if (r6 == r1) goto L3a
            if (r6 != r7) goto L47
        L3a:
            com.smartdigimkt.j5.a r3 = com.smartdigimkt.j5.a.a()
            java.lang.String r4 = "g2c_finger_icon_v2"
            boolean r3 = r3.d(r4)
            if (r3 != 0) goto L47
            r0 = r2
        L47:
            if (r6 != r7) goto L56
            com.smartdigimkt.j5.a r7 = com.smartdigimkt.j5.a.a()
            java.lang.String r3 = "g2c_lucky_bag"
            boolean r7 = r7.d(r3)
            if (r7 != 0) goto L56
            r0 = r2
        L56:
            if (r6 != r1) goto L65
            com.smartdigimkt.j5.a r6 = com.smartdigimkt.j5.a.a()
            java.lang.String r7 = "g2c_lucky_bag_v2"
            boolean r6 = r6.d(r7)
            if (r6 != 0) goto L65
            goto L9d
        L65:
            return r0
        L66:
            int r6 = r5.e
            if (r6 == r2) goto L6f
            r7 = 2
            if (r6 == r7) goto L6f
            if (r6 != r1) goto L8d
        L6f:
            android.view.View r6 = r5.f
            if (r6 != 0) goto L74
            return r2
        L74:
            return r0
        L75:
            int r6 = r5.e
            if (r6 == r2) goto L8c
            if (r6 != r1) goto L8d
            goto L8c
        L7c:
            com.smartdigimkt.w6.f r6 = r5.b
            com.smartdigimkt.v6.a r7 = r5.c
            boolean r6 = com.smartdigimkt.m3.i.g(r6, r7)
            if (r6 != 0) goto L8d
            int r6 = r5.e
            if (r6 == r2) goto L8c
            if (r6 != r1) goto L8d
        L8c:
            return r0
        L8d:
            return r2
        L8e:
            r7 = 6
            if (r6 != r7) goto L9e
            com.smartdigimkt.j5.a r6 = com.smartdigimkt.j5.a.a()
            java.lang.String r7 = "g2c_finger_icon"
            boolean r6 = r6.d(r7)
            if (r6 != 0) goto L9e
        L9d:
            return r2
        L9e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a.a(int, int):boolean");
    }

    public void a(Map<String, Object> map) {
        this.j = map;
    }
}
