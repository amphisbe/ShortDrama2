package com.inmobi.media;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import androidx.work.impl.utils.ILil;
import com.inmobi.media.C2140c1;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: renamed from: com.inmobi.media.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2140c1 extends G3 {
    public final Context b;
    public final long c;
    public final int d;
    public final ActivityManager e;
    public final C6 f;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(C2140c1 this$0, ApplicationExitInfo applicationExitInfo) throws Throwable {
        StringBuilder sb;
        String string;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        H3 h3 = this$0.a;
        int reason = applicationExitInfo.getReason();
        String description = applicationExitInfo.getDescription();
        InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
        int i = this$0.d;
        Intrinsics.checkNotNullParameter("\"main\"", "startMarker");
        Intrinsics.checkNotNullParameter("ZygoteInit.java", "endMarker");
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        if (traceInputStream != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(traceInputStream));
                int i2 = i;
                boolean z = false;
                StringBuilder sb4 = sb3;
                sb = applicationExitInfo;
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                sb = sb4;
                                break;
                            }
                            if (i > 0 && !z) {
                                sb4.append(line);
                                sb4.append(IOUtils.LINE_SEPARATOR_UNIX);
                                i--;
                            }
                            int i3 = i;
                            sb = sb4;
                            try {
                                if (StringsKt.startsWith$default(line, "\"main\"", false, 2, (Object) null)) {
                                    StringsKt.clear(sb);
                                    z = true;
                                }
                                if (z) {
                                    i2--;
                                    sb2.append(line);
                                    sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
                                }
                                if (StringsKt.contains$default((CharSequence) line, (CharSequence) "ZygoteInit.java", false, 2, (Object) null) || i2 <= 0) {
                                    break;
                                }
                                i = i3;
                                sb4 = sb;
                                sb = sb;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader.close();
                                throw th;
                            }
                        } catch (IOException unused) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                bufferedReader.close();
            } catch (IOException unused2) {
                sb = sb3;
            }
        } else {
            sb = sb3;
        }
        if (sb2.length() == 0) {
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        h3.a(new C2157d1(description, reason, string));
    }

    @Override // com.inmobi.media.G3
    public final void b() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2140c1(Context context, H3 listener, long j, int i) {
        super(listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = context;
        this.c = j;
        this.d = i;
        Object systemService = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        this.e = (ActivityManager) systemService;
        ConcurrentHashMap concurrentHashMap = C6.b;
        this.f = B6.a(context, "appClose");
    }

    @Override // com.inmobi.media.G3
    public final void a() {
        Runnable runnable = new Runnable() { // from class: i丨l.ilIlIiI
            @Override // java.lang.Runnable
            public final void run() {
                C2140c1.a(this.f16352ill);
            }
        };
        ScheduledExecutorService scheduledExecutorService = Ie.a;
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Ie.a.execute(runnable);
    }

    public static final void a(final C2140c1 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List historicalProcessExitReasons = this$0.e.getHistoricalProcessExitReasons(this$0.b.getPackageName(), 0, 10);
        Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
        C6 c6 = this$0.f;
        c6.getClass();
        Intrinsics.checkNotNullParameter("exitReasonTimestamp", "key");
        long j = c6.a.getLong("exitReasonTimestamp", 0L);
        Iterator it = historicalProcessExitReasons.iterator();
        long timestamp = j;
        while (it.hasNext()) {
            final ApplicationExitInfo applicationExitInfoIL1Iii = ILil.IL1Iii(it.next());
            if (applicationExitInfoIL1Iii.getTimestamp() > j) {
                long j2 = this$0.c;
                Runnable runnable = new Runnable() { // from class: i丨l.i1IlIiLI
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        C2140c1.a(this.f16283ill, applicationExitInfoIL1Iii);
                    }
                };
                ScheduledExecutorService scheduledExecutorService = Ie.a;
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                Ie.a.schedule(runnable, j2, TimeUnit.MILLISECONDS);
                if (applicationExitInfoIL1Iii.getTimestamp() > timestamp) {
                    timestamp = applicationExitInfoIL1Iii.getTimestamp();
                }
            }
        }
        C6.a(this$0.f, "exitReasonTimestamp", timestamp, false, 4, (Object) null);
    }
}
