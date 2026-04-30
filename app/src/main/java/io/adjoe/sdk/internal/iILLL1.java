package io.adjoe.sdk.internal;

import io.adjoe.sdk.internal.b1;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ConcurrentHashMap f30610IL1Iii = new ConcurrentHashMap();

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.iI丨LLL1$IL1Iii */
    public /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f30611IL1Iii;

        static {
            int[] iArr = new int[b1.b.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f30611IL1Iii = iArr;
        }
    }

    public static final void I1I() {
        b1.b type = b1.b.a;
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap concurrentHashMap = f30610IL1Iii;
        if (concurrentHashMap.contains(type)) {
            return;
        }
        if (IL1Iii.f30611IL1Iii[0] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        concurrentHashMap.put(type, new b1.IL1Iii());
    }

    public static final void IL1Iii() {
        b1.b type = b1.b.a;
        Intrinsics.checkNotNullParameter(type, "type");
        f30610IL1Iii.remove(type);
    }

    public static final void ILil() {
        b1.b type = b1.b.a;
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap concurrentHashMap = f30610IL1Iii;
        b1 b1Var = (b1) concurrentHashMap.get(type);
        if (b1Var != null) {
            b1Var.IL1Iii();
        }
        if (IL1Iii.f30611IL1Iii[0] == 1) {
            b1 b1Var2 = (b1) concurrentHashMap.get(type);
            Object objILil = b1Var2 != null ? b1Var2.ILil() : null;
            Long l = objILil instanceof Long ? (Long) objILil : null;
            if (l != null) {
                C3402ILl.f30577IL1Iii.m10856IL().m10919IL(l.longValue());
            }
        }
        concurrentHashMap.remove(type);
    }
}
