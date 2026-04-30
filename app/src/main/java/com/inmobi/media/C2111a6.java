package com.inmobi.media;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.inmobi.media.C2111a6;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.a6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C2111a6 {
    public final long a;

    public final void a(final String message, final String exitData, final int i, final long j) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(exitData, "exitData");
        ScheduledExecutorService scheduledExecutorService = AbstractC2292l7.a;
        Runnable runnable = new Runnable() { // from class: i丨l.i丨iIiiL
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C2111a6.a(this.f16381ill, j, message, i, exitData);
            }
        };
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC2292l7.a.submit(runnable);
    }

    public C2111a6(long j) {
        this.a = j;
    }

    public static final void a(C2111a6 c2111a6, long j, String message, int i, String exitData) throws JSONException {
        Object objM11159constructorimpl;
        Object objM11159constructorimpl2;
        C2111a6 this$0 = c2111a6;
        long j2 = j;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(message, "$message");
        Intrinsics.checkNotNullParameter(exitData, "$exitData");
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = D5.a;
        ArrayList arrayList2 = new ArrayList();
        Y5 y5 = new Y5();
        ArrayList arrayList3 = new ArrayList();
        Z6 z6D = Nc.d();
        ArrayList arrayListA = T1.a(z6D, "hasLoggerFinished=0", null, null, null, null, Integer.valueOf(T1.a(z6D, null, null, 63)), 30);
        X5 action = new X5(y5, arrayList3);
        Intrinsics.checkNotNullParameter(arrayListA, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = CollectionsKt.filterNotNull(arrayListA).iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
        B5 action2 = new B5(arrayList2);
        Intrinsics.checkNotNullParameter(arrayList3, "<this>");
        Intrinsics.checkNotNullParameter(action2, "action");
        Iterator it2 = CollectionsKt.filterNotNull(arrayList3).iterator();
        while (it2.hasNext()) {
            action2.invoke(it2.next());
        }
        arrayList.addAll(arrayList2);
        Iterator it3 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next = it3.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2162d6 c2162d6 = (C2162d6) next;
            this$0.getClass();
            long j3 = c2162d6.a.c.b;
            if (j2 >= j3 && j2 - j3 <= this$0.a) {
                String message2 = "Message - " + message + ", Reason - " + i + ", Timestamp - " + j2 + ", Data - " + exitData;
                Intrinsics.checkNotNullParameter("IncompleteLogFinalizer", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter(message2, "message");
                try {
                    JSONArray jSONArray = c2162d6.a.b;
                    EnumC2112a7 logLevel = EnumC2112a7.c;
                    SimpleDateFormat simpleDateFormat = AbstractC2163d7.a;
                    Intrinsics.checkNotNullParameter(logLevel, "logLevel");
                    Intrinsics.checkNotNullParameter("IncompleteLogFinalizer", ViewHierarchyConstants.TAG_KEY);
                    Intrinsics.checkNotNullParameter(message2, "message");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scope", "ERROR");
                    jSONObject.put("timestamp", AbstractC2163d7.a.format(new Date()));
                    jSONObject.put(ViewHierarchyConstants.TAG_KEY, "IncompleteLogFinalizer");
                    jSONObject.put("data", message2);
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
                String value = String.valueOf(i);
                Intrinsics.checkNotNullParameter("IncompleteLogFinalizer", ViewHierarchyConstants.TAG_KEY);
                Intrinsics.checkNotNullParameter("exitReason", "key");
                Intrinsics.checkNotNullParameter(value, "value");
                try {
                    c2162d6.a.a.put("exitReason", value);
                } catch (Exception unused2) {
                }
                Intrinsics.checkNotNullParameter("IncompleteLogFinalizer", ViewHierarchyConstants.TAG_KEY);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    JSONObject jSONObject2 = c2162d6.a.a;
                    Intrinsics.checkNotNullParameter(jSONObject2, "<this>");
                    if (!Intrinsics.areEqual(jSONObject2.toString(), JsonUtils.EMPTY_JSON) && !B2.a(c2162d6.a.b)) {
                        ScheduledExecutorService scheduledExecutorService = AbstractC2292l7.a;
                        AbstractC2276k7.a(new C2145c6(c2162d6));
                    }
                    objM11159constructorimpl = Result.m11159constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM11159constructorimpl = Result.m11159constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM11162exceptionOrNullimpl = Result.m11162exceptionOrNullimpl(objM11159constructorimpl);
                if (thM11162exceptionOrNullimpl != null) {
                    try {
                        C2191f2 event = new C2191f2(thM11162exceptionOrNullimpl);
                        S5 s5 = S5.a;
                        Intrinsics.checkNotNullParameter(event, "event");
                        S5.d.a(event);
                        try {
                            ScheduledExecutorService scheduledExecutorService2 = AbstractC2292l7.a;
                            objM11159constructorimpl2 = Result.m11159constructorimpl(Result.m11158boximpl(AbstractC2276k7.a(new C2128b6(c2162d6))));
                        } catch (Throwable th2) {
                            Result.Companion companion3 = Result.INSTANCE;
                            objM11159constructorimpl2 = Result.m11159constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable thM11162exceptionOrNullimpl2 = Result.m11162exceptionOrNullimpl(objM11159constructorimpl2);
                        if (thM11162exceptionOrNullimpl2 != null) {
                            try {
                                C2191f2 event2 = new C2191f2(thM11162exceptionOrNullimpl2);
                                S5 s52 = S5.a;
                                Intrinsics.checkNotNullParameter(event2, "event");
                                S5.d.a(event2);
                                objM11159constructorimpl2 = Result.m11159constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM11159constructorimpl2 = Result.m11159constructorimpl(ResultKt.createFailure(th3));
                            }
                        }
                        Result.m11159constructorimpl(Result.m11158boximpl(objM11159constructorimpl2));
                    } catch (Throwable th4) {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m11159constructorimpl(ResultKt.createFailure(th4));
                    }
                }
            }
            this$0 = c2111a6;
            j2 = j;
        }
    }
}
