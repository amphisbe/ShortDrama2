package com.smartdigimkt.w6;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class l extends f<m> {
    public static final int V0 = 1;
    public static final int W0 = 2;
    public static final int X0 = 3;
    public static final int Y0 = 4;
    public static final int Z0 = 5;
    public static final int a1 = 6;
    int A0;
    String B0;
    String C0;
    n D0;
    int E0;
    String F0;
    private int G0;
    private int H0;
    private int I0;
    private int J0;
    private String K0;
    private String L0;
    private String M0;
    private String N0;
    private String O0;
    private int P0;
    private int Q0;
    long R0;
    long S0;
    long T0;
    long x0;
    String y0;
    String z0;
    private final String w0 = getClass().getSimpleName();
    String U0 = "";

    public void b(long j) {
        this.R0 = j;
        this.T0 = this.S0 + j;
    }

    public String A0() {
        return this.C0;
    }

    @Override // com.smartdigimkt.w6.f
    public String B() {
        return this.U0;
    }

    public int B0() {
        return this.A0;
    }

    public int C0() {
        return this.J0;
    }

    public int D0() {
        return this.I0;
    }

    public int E0() {
        return this.H0;
    }

    public int F0() {
        return this.G0;
    }

    public String G0() {
        return this.K0;
    }

    public String H0() {
        return this.L0;
    }

    public String I0() {
        return this.N0;
    }

    public int J0() {
        return this.Q0;
    }

    public String K0() {
        return this.O0;
    }

    public int L0() {
        return this.P0;
    }

    public String M0() {
        return this.M0;
    }

    public String N0() {
        return this.z0;
    }

    public String O0() {
        return this.B0;
    }

    public long P0() {
        return this.R0;
    }

    public long Q0() {
        return this.T0;
    }

    public n R0() {
        return this.D0;
    }

    public long S0() {
        return this.x0;
    }

    public String T0() {
        return this.y0;
    }

    public void W(String str) {
        this.F0 = str;
    }

    public void X(String str) {
        this.C0 = str;
    }

    public void Y(String str) {
        this.K0 = str;
    }

    public void Z(String str) {
        this.L0 = str;
    }

    public void a(n nVar) {
        this.D0 = nVar;
    }

    public void a0(String str) {
        this.N0 = str;
    }

    public void b0(String str) {
        this.O0 = str;
    }

    public void c(long j) {
        this.T0 = j;
    }

    public void c0(String str) {
        this.M0 = str;
    }

    public void d(long j) {
        this.S0 = j;
    }

    public void d0(String str) {
        this.z0 = str;
    }

    public void e(long j) {
        this.x0 = j;
    }

    public void e0(String str) {
        this.B0 = str;
    }

    public void f0(String str) {
        this.y0 = str;
    }

    public void p(int i) {
        this.E0 = i;
    }

    public void q(int i) {
        this.A0 = i;
    }

    public void r(int i) {
        this.J0 = i;
    }

    public void s(int i) {
        this.I0 = i;
    }

    public void t(int i) {
        this.H0 = i;
    }

    public void u(int i) {
        this.G0 = i;
    }

    public void v(int i) {
        this.Q0 = i;
    }

    public void w(int i) {
        this.P0 = i;
    }

    public int y0() {
        return this.E0;
    }

    public String z0() {
        return this.F0;
    }

    public boolean U0() {
        if (System.currentTimeMillis() >= this.T0) {
            return true;
        }
        return false;
    }

    @Override // com.smartdigimkt.w6.f
    public List<String> a(m mVar, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(mVar.Z() + "", "2") && B0() == 3 && !TextUtils.isEmpty(this.e)) {
            arrayList.add(this.e);
        }
        if (TextUtils.equals(String.valueOf(mVar.Z()), "4") && 1 != B0() && !TextUtils.isEmpty(this.e)) {
            arrayList.add(this.e);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0145  */
    @Override // com.smartdigimkt.w6.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<java.lang.String> c(com.smartdigimkt.w6.m r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.w6.l.c(com.smartdigimkt.w6.m, boolean):java.util.List");
    }

    public boolean a(boolean z, boolean z2) {
        return z ? z2 ? F0() == 1 : E0() == 1 : z2 ? D0() == 1 : C0() == 1;
    }
}
