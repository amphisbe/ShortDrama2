package io.adjoe.sdk.internal;

import android.content.Context;
import android.graphics.Point;
import io.adjoe.sdk.internal.I11li1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import p139il1Li.iILLl;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.IL丨丨l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class C3402ILl {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static volatile Context f30578ILil;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final C3402ILl f30577IL1Iii = new C3402ILl();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Lazy f30576I1I = LazyKt.lazy(IL1Iii.f15911ill);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final Lazy f15910IL = LazyKt.lazy(ILil.f15912ill);

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.IL丨丨l$ILil */
    public static final class ILil extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final ILil f15912ill = new ILil();

        public ILil() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return llI.f30634ILil.IL1Iii(C3402ILl.IL1Iii());
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.IL丨丨l$IL1Iii */
    public static final class IL1Iii extends Lambda implements Function0 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public static final IL1Iii f15911ill = new IL1Iii();

        public IL1Iii() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Point pointI1 = I11L.I1(C3402ILl.IL1Iii());
            String packageName = C3402ILl.IL1Iii().getPackageName();
            long jM10817iiIIi11 = I11L.m10817iiIIi11(C3402ILl.IL1Iii());
            int iL1iI1 = I11L.L1iI1(C3402ILl.IL1Iii());
            String strM10797ILLIi = I11L.m10797ILLIi(C3402ILl.IL1Iii());
            Intrinsics.checkNotNull(pointI1);
            Intrinsics.checkNotNull(packageName);
            Intrinsics.checkNotNull(strM10797ILLIi);
            return llliI.ILil(C3402ILl.m10855lLi1LL(), new iILLl(pointI1, jM10817iiIIi11, packageName, strM10797ILLIi, iL1iI1));
        }
    }

    public static final llliI I1I() {
        return f30577IL1Iii.m10856IL();
    }

    public static final Context IL1Iii() {
        Context context = f30578ILil;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appContext");
        return null;
    }

    public static final void ILil(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C3402ILl c3402ILl = f30577IL1Iii;
        if (f30578ILil != null) {
            return;
        }
        synchronized (c3402ILl) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            f30578ILil = applicationContext;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final I11li1 Ilil() {
        I11li1 i11li1;
        I11li1.IL1Iii iL1Iii = I11li1.f15905IL;
        llliI backend = f30577IL1Iii.m10856IL();
        Intrinsics.checkNotNullParameter(backend, "backend");
        I11li1 i11li12 = I11li1.f30567Ilil;
        if (i11li12 != null) {
            return i11li12;
        }
        synchronized (iL1Iii) {
            i11li1 = new I11li1(backend, null);
            I11li1.f30567Ilil = i11li1;
        }
        return i11li1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static final llI m10855lLi1LL() {
        return (llI) f15910IL.getValue();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final llliI m10856IL() {
        Object value = f30576I1I.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (llliI) value;
    }
}
