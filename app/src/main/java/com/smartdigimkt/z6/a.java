package com.smartdigimkt.z6;

import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.smartdigimkt.w6.f;
import com.smartdigimkt.w6.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class a extends f<c> {
    public static final int Q0 = 1;
    public static final int R0 = 2;
    private String A0;
    private String B0;
    private String C0;
    private String D0;
    private String E0;
    private String F0;
    public int G0;
    public long H0;
    private long I0;
    private int J0;
    private String K0;
    private String L0;
    private String M0;
    private String N0;
    private String O0;
    String P0 = "";
    private String w0;
    private String x0;
    private String y0;
    private String z0;

    @Override // com.smartdigimkt.w6.f
    public int O() {
        return 1;
    }

    public void b(long j) {
        this.H0 = j;
    }

    public String A0() {
        return this.L0;
    }

    @Override // com.smartdigimkt.w6.f
    public String B() {
        return this.P0;
    }

    public String B0() {
        return this.N0;
    }

    public int C0() {
        return this.J0;
    }

    public String D0() {
        return this.F0;
    }

    public String E0() {
        return this.D0;
    }

    public String F0() {
        return this.C0;
    }

    public String G0() {
        return this.E0;
    }

    public String H0() {
        return this.w0;
    }

    public int I0() {
        return this.G0;
    }

    public long J0() {
        return this.H0;
    }

    public String K0() {
        return this.O0;
    }

    public long L0() {
        return this.I0;
    }

    public String M0() {
        return this.B0;
    }

    public String N0() {
        return this.y0;
    }

    public String O0() {
        return this.z0;
    }

    public String P0() {
        return this.A0;
    }

    public String Q0() {
        return this.x0;
    }

    public String W(String str) {
        try {
            JSONObject jSONObject = new JSONObject(this.O0);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                str = str.replaceAll("\\{" + next + "\\}", jSONObject.optString(next));
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    public void X(String str) {
        this.M0 = str;
    }

    public void Y(String str) {
        this.K0 = str;
    }

    public void Z(String str) {
        this.L0 = str;
    }

    public void a0(String str) {
        this.N0 = str;
    }

    public boolean b(c cVar) {
        return cVar == null || System.currentTimeMillis() - this.I0 > cVar.B0();
    }

    public void b0(String str) {
        this.F0 = str;
    }

    public void c(long j) {
        this.I0 = j;
    }

    public void c0(String str) {
        this.D0 = str;
    }

    public void d0(String str) {
        this.C0 = str;
    }

    public void e0(String str) {
        this.E0 = str;
    }

    public void f0(String str) {
        this.w0 = str;
    }

    public void g0(String str) {
        this.O0 = str;
    }

    public void h0(String str) {
        this.B0 = str;
    }

    public void i0(String str) {
        this.y0 = str;
    }

    public void j0(String str) {
        this.z0 = str;
    }

    public void k0(String str) {
        this.A0 = str;
    }

    public void l0(String str) {
        this.x0 = str;
    }

    public void p(int i) {
        this.J0 = i;
    }

    public void q(int i) {
        this.G0 = i;
    }

    public String y0() {
        return this.M0;
    }

    public String z0() {
        return this.K0;
    }

    @Override // com.smartdigimkt.w6.f
    public List<String> a(c cVar, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(String.valueOf(cVar.Z()), "2")) {
            String strA = a(cVar);
            if (!TextUtils.isEmpty(strA) && TextUtils.equals(strA, this.g) && !TextUtils.isEmpty(this.e)) {
                arrayList.add(this.e);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0149 A[RETURN] */
    @Override // com.smartdigimkt.w6.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<java.lang.String> c(com.smartdigimkt.z6.c r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.z6.a.c(com.smartdigimkt.z6.c, boolean):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    @Override // com.smartdigimkt.w6.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(com.smartdigimkt.z6.c r5) {
        /*
            r4 = this;
            int r0 = r5.Z()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "2"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L8d
            java.lang.String r5 = r5.q()
            int r0 = r5.hashCode()
            r1 = -559799608(0xffffffffdea222c8, float:-5.8415601E18)
            r2 = 1
            r3 = 2
            if (r0 == r1) goto L4d
            r1 = 1507809730(0x59df59c2, float:7.8584512E15)
            if (r0 == r1) goto L43
            r1 = 1507809854(0x59df5a3e, float:7.8585178E15)
            if (r0 == r1) goto L39
            r1 = 1622564786(0x60b65fb2, float:1.0513134E20)
            if (r0 == r1) goto L2f
            goto L57
        L2f:
            java.lang.String r0 = "728x90"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L57
            r5 = r3
            goto L58
        L39:
            java.lang.String r0 = "320x90"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L57
            r5 = 0
            goto L58
        L43:
            java.lang.String r0 = "320x50"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L57
            r5 = 3
            goto L58
        L4d:
            java.lang.String r0 = "300x250"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L57
            r5 = r2
            goto L58
        L57:
            r5 = -1
        L58:
            if (r5 == 0) goto L7f
            if (r5 == r2) goto L74
            if (r5 == r3) goto L69
            java.lang.String r5 = r4.K0
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L8a
            java.lang.String r5 = r4.K0
            return r5
        L69:
            java.lang.String r5 = r4.N0
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L8a
            java.lang.String r5 = r4.N0
            return r5
        L74:
            java.lang.String r5 = r4.M0
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L8a
            java.lang.String r5 = r4.M0
            return r5
        L7f:
            java.lang.String r5 = r4.L0
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L8a
            java.lang.String r5 = r4.L0
            return r5
        L8a:
            java.lang.String r5 = r4.g
            return r5
        L8d:
            java.lang.String r5 = ""
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.z6.a.a(com.smartdigimkt.z6.c):java.lang.String");
    }

    public static List<a> a(String str, String str2, long j, c cVar) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                a aVar = new a();
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                aVar.C(jSONObjectOptJSONObject.optString("o_id"));
                aVar.i(jSONObjectOptJSONObject.optString("c_id"));
                aVar.P(jSONObjectOptJSONObject.optString("t"));
                aVar.J(jSONObjectOptJSONObject.optString("p_g"));
                aVar.m(jSONObjectOptJSONObject.optString("d"));
                aVar.s(jSONObjectOptJSONObject.optString("ic_u"));
                aVar.y(jSONObjectOptJSONObject.optString("im_u"));
                aVar.p(jSONObjectOptJSONObject.optString("f_i_u"));
                aVar.c(jSONObjectOptJSONObject.optString("a_c_u"));
                aVar.j(jSONObjectOptJSONObject.optString("c_t"));
                aVar.Q(jSONObjectOptJSONObject.optString("v_u"));
                aVar.b(jSONObjectOptJSONObject.optInt("l_t"));
                aVar.K(jSONObjectOptJSONObject.optString("p_u"));
                aVar.l(jSONObjectOptJSONObject.optString(CmcdConfiguration.KEY_DEADLINE));
                aVar.h(jSONObjectOptJSONObject.optString("c_u"));
                aVar.f0(jSONObjectOptJSONObject.optString("ip_u"));
                aVar.l0(jSONObjectOptJSONObject.optString("t_u"));
                aVar.i0(jSONObjectOptJSONObject.optString("t_u_25"));
                aVar.j0(jSONObjectOptJSONObject.optString("t_u_50"));
                aVar.k0(jSONObjectOptJSONObject.optString("t_u_75"));
                aVar.h0(jSONObjectOptJSONObject.optString("t_u_100"));
                aVar.d0(jSONObjectOptJSONObject.optString("s_e_c_t_u"));
                aVar.c0(jSONObjectOptJSONObject.optString("c_t_u"));
                aVar.e0(jSONObjectOptJSONObject.optString("ip_n_u"));
                aVar.b0(jSONObjectOptJSONObject.optString("c_n_u"));
                aVar.q(jSONObjectOptJSONObject.optInt("o_a_d_c"));
                aVar.b(jSONObjectOptJSONObject.optLong("o_a_p"));
                aVar.c(j);
                aVar.m(jSONObjectOptJSONObject.optInt("unit_type"));
                aVar.p(jSONObjectOptJSONObject.optInt("c_m"));
                aVar.Y(jSONObjectOptJSONObject.optString("ext_h_pic"));
                aVar.Z(jSONObjectOptJSONObject.optString("ext_big_h_pic"));
                aVar.X(jSONObjectOptJSONObject.optString("ext_rect_h_pic"));
                aVar.a0(jSONObjectOptJSONObject.optString("ext_home_h_pic"));
                aVar.g0(str2);
                aVar.M(jSONObjectOptJSONObject.optString("pub"));
                aVar.g(jSONObjectOptJSONObject.optString("app_vc"));
                aVar.L(jSONObjectOptJSONObject.optString("pvc"));
                aVar.I(jSONObjectOptJSONObject.optString("pms"));
                aVar.b((g) cVar);
                arrayList.add(aVar);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }
}
