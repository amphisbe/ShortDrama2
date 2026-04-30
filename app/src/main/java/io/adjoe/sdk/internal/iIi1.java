package io.adjoe.sdk.internal;

import io.adjoe.core.net.e0;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034Il.iIlL1;
import p034Il.l1IIi1;
import p139il1Li.InterfaceC3512il;
import p139il1Li.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class iIi1 {

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static final IL1Iii f15931iILLL1 = new IL1Iii(null);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final long f30605I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f30606IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final HashMap f30607ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public String f30608Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public e0 f15932IL;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Throwable f15933lLi1LL;

    public static final class IL1Iii {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void IL1Iii() {
            try {
                l1IIi1.IL1Iii();
            } catch (Exception e) {
                iIlL1.m1230lLi1LL("Pokemon", e);
            }
        }
    }

    public /* synthetic */ iIi1(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m10883IiL() {
        try {
            InterfaceC3512il interfaceC3512il = (InterfaceC3512il) iIlL1.f21962IL1Iii.get();
            if (interfaceC3512il == null) {
                iIlL1.m1226IiL(this.f30606IL1Iii, "Error Report: " + this.f30608Ilil, this.f15933lLi1LL);
                return false;
            }
            HashMap newFields = this.f30607ILil;
            Intrinsics.checkNotNullParameter(newFields, "newFields");
            llL1ii lll1ii = new llL1ii();
            for (Map.Entry entry : newFields.entrySet()) {
                lll1ii.ILil((String) entry.getKey(), entry.getValue());
            }
            interfaceC3512il.IL1Iii(lll1ii.ILil("report.timestamp", I11L.m10822lIiI(this.f30605I1I)).ILil("report.severity", this.f15932IL.toString())).ILil(this.f30606IL1Iii, "Error Report: " + this.f30608Ilil, this.f15933lLi1LL, this.f15932IL);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public iIi1(String str) {
        this.f30606IL1Iii = str;
        this.f30607ILil = new HashMap();
        this.f30605I1I = I11L.m10800IIi();
        this.f15932IL = e0.b;
        this.f15933lLi1LL = new Exception(p139il1Li.I1I.IL1Iii("Error Report: ", str));
    }

    public final iIi1 I1I(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f30607ILil.put(name, Integer.valueOf(i));
        return this;
    }

    public final iIi1 IL1Iii() {
        e0 e0Var = e0.a;
        Intrinsics.checkNotNull(e0Var);
        this.f15932IL = e0Var;
        return this;
    }

    public final iIi1 ILil(String str) {
        this.f30608Ilil = str;
        return this;
    }

    public final iIi1 Ilil(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f30607ILil.put(name, value);
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final iIi1 m10882IL(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f30607ILil.put(name, Long.valueOf(j));
        return this;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final iIi1 m10884iILLL1(Throwable th) {
        if (th != null) {
            this.f15933lLi1LL = th;
        }
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iIi1 m10885lLi1LL(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f30607ILil.put(name, Boolean.valueOf(z));
        return this;
    }
}
