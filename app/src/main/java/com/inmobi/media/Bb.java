package com.inmobi.media;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Bb extends Lambda implements Function1 {
    public static final Bb a = new Bb();

    public Bb() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C2158d2 it = (C2158d2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int i = it.a;
        if (i != 1 && i != 2) {
            switch (i) {
                case 150:
                case 151:
                case 152:
                    Map map = it.c;
                    if (map != null && map.containsKey("data")) {
                        Object obj2 = it.c.get("data");
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
                        T5 incident = (T5) obj2;
                        EnumC2112a7 enumC2112a7 = Cb.a;
                        Intrinsics.checkNotNullParameter(incident, "incident");
                        if ((incident instanceof C2304m3) || (incident instanceof mf)) {
                            for (Fc fc : D5.a()) {
                                EnumC2112a7 logLevel = EnumC2112a7.c;
                                String message = "TYPE - " + incident.a + ", TIMESTAMP - " + incident.b + ", PAYLOAD - " + incident.a();
                                fc.getClass();
                                Intrinsics.checkNotNullParameter(logLevel, "logLevel");
                                Intrinsics.checkNotNullParameter("LOGGER CRASH", ViewHierarchyConstants.TAG_KEY);
                                Intrinsics.checkNotNullParameter(message, "message");
                                fc.a.a(logLevel, "LOGGER CRASH", message);
                                if (incident instanceof C2304m3) {
                                    fc.a.b();
                                }
                            }
                        } else if (Cb.e.getAnr().getAppExitReason().getReportToLogs() && (incident instanceof C2157d1)) {
                            new C2111a6(Cb.e.getAnr().getAppExitReason().getIncompleteLogThresholdTime()).a(incident.a, incident.a(), ((C2157d1) incident).g, incident.b);
                        }
                    }
                    break;
            }
        } else {
            EnumC2112a7 enumC2112a72 = Cb.a;
            for (Fc fc2 : D5.a()) {
                EnumC2112a7 logLevel2 = EnumC2112a7.c;
                String message2 = "SYSTEM SHUTDOWN RECEIVED - " + i;
                fc2.getClass();
                Intrinsics.checkNotNullParameter(logLevel2, "logLevel");
                Intrinsics.checkNotNullParameter("LOGGER CRASH", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter(message2, "message");
                fc2.a.a(logLevel2, "LOGGER CRASH", message2);
                fc2.a.b();
            }
            AtomicBoolean atomicBoolean = Cb.c;
            atomicBoolean.set(false);
            H7 h7F = Uc.f();
            Bb bb = Cb.g;
            h7F.a(bb);
            Cb.b = null;
            atomicBoolean.set(false);
            Uc.f().a(bb);
            Cb.b = null;
        }
        return Unit.INSTANCE;
    }
}
