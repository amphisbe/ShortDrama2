package com.inmobi.media;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.inmobi.media.k5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2274k5 extends ObservableProperty {
    public final /* synthetic */ C2290l5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2274k5(EnumC2359pa enumC2359pa, C2290l5 c2290l5) {
        super(enumC2359pa);
        this.a = c2290l5;
    }

    @Override // kotlin.properties.ObservableProperty
    public final void afterChange(KProperty property, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(property, "property");
        EnumC2359pa enumC2359pa = (EnumC2359pa) obj2;
        if (AbstractC2375qa.a((EnumC2359pa) obj) == AbstractC2375qa.a(enumC2359pa)) {
            return;
        }
        Iterator it = this.a.b.iterator();
        while (it.hasNext()) {
            ((InterfaceC2406sa) it.next()).a(enumC2359pa);
        }
    }
}
