package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.inmobi.media.r8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2388r8 extends Lambda implements Function0 {
    public final /* synthetic */ String a;
    public final /* synthetic */ C2404s8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2388r8(C2404s8 c2404s8, String str) {
        super(0);
        this.a = str;
        this.b = c2404s8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C2252j c2252jB = Nc.a().b(this.a);
        I4 i4A = null;
        if (c2252jB != null) {
            C2404s8 c2404s8 = this.b;
            try {
                String str = c2252jB.c;
                if (str != null) {
                    i4A = C2404s8.a(c2404s8, str);
                    Unit unit = Unit.INSTANCE;
                    return i4A;
                }
            } catch (Exception e) {
                Intrinsics.checkNotNullExpressionValue(c2404s8.x, "access$getTAG$p(...)");
                S5 s5 = S5.a;
                S5.d.a(AbstractC2465w5.a(e, "event"));
                Unit unit2 = Unit.INSTANCE;
            }
        }
        return i4A;
    }
}
