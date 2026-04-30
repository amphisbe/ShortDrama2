package com.inmobi.media;

import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class Od extends Lambda implements Function1 {
    public static final Od a = new Od();

    public Od() {
        super(1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2158d2 it = (C2158d2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.a;
        if (i != 1 && i != 2) {
            switch (i) {
                case 150:
                    Xd xd = Pd.i;
                    if (xd != null) {
                        Map map = it.c;
                        Object obj2 = map != null ? map.get("data") : null;
                        xd.a("CrashEventOccurred", obj2 instanceof C2304m3 ? (C2304m3) obj2 : null);
                    }
                    break;
                case 151:
                    Xd xd2 = Pd.i;
                    if (xd2 != null) {
                        Map map2 = it.c;
                        Object obj3 = map2 != null ? map2.get("data") : null;
                        mf mfVar = obj3 instanceof mf ? (mf) obj3 : null;
                        if (mfVar != null && Ie.a(mfVar) && !L3.a.z()) {
                            xd2.a("MainThreadBlockedEvent", mfVar);
                        }
                    }
                    break;
                case 152:
                    Xd xd3 = Pd.i;
                    if (xd3 != null) {
                        Map map3 = it.c;
                        Object obj4 = map3 != null ? map3.get("data") : null;
                        xd3.a(obj4 instanceof C2157d1 ? (C2157d1) obj4 : null);
                    }
                    break;
                default:
                    Pd pd = Pd.a;
                    break;
            }
        } else {
            Pd.d.set(false);
            C2416t4 c2416t4 = Pd.f;
            if (c2416t4 != null) {
                ScheduledExecutorService scheduledExecutorService = c2416t4.h;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
                c2416t4.h = null;
                c2416t4.e.set(false);
                c2416t4.f.set(true);
                c2416t4.g.clear();
                c2416t4.i = null;
            }
            Pd.f = null;
            Pd.i = null;
            Uc.f().a(Pd.h);
        }
        return Unit.INSTANCE;
    }
}
