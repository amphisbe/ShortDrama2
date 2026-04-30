package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.C2196f7;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.f7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class C2196f7 {
    public final String a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final WeakReference f;
    public final AtomicBoolean g;

    public final void a() {
        final Context context = (Context) this.f.get();
        if (context != null) {
            ScheduledExecutorService scheduledExecutorService = AbstractC2292l7.a;
            Runnable runnable = new Runnable() { // from class: i丨l.丨Lii
                @Override // java.lang.Runnable
                public final void run() {
                    C2196f7.a(this.f16497ill, context);
                }
            };
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            AbstractC2292l7.a.submit(runnable);
        }
    }

    public C2196f7(Context context, String url, long j, long j2, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.a = url;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
        this.f = new WeakReference(context);
        this.g = new AtomicBoolean(false);
        a();
    }

    public static final void a(C2196f7 this$0, Context context) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        if (this$0.g.get()) {
            return;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this$0.g.get()) {
            int iA = T1.a(Nc.d(), null, null, 63);
            Z6 z6D = Nc.d();
            z6D.getClass();
            ArrayList arrayListA = T1.a(z6D, "hasLoggerFinished=1", null, null, null, null, Integer.valueOf(iA), 30);
            C2180e7 action = new C2180e7(this$0, context);
            Intrinsics.checkNotNullParameter(arrayListA, "<this>");
            Intrinsics.checkNotNullParameter(action, "action");
            Iterator it = CollectionsKt.filterNotNull(arrayListA).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
        }
        ScheduledExecutorService scheduledExecutorService = AbstractC2292l7.a;
        AbstractC2276k7.a(Nc.d(), Calendar.getInstance().getTimeInMillis() - this$0.c, this$0.e);
    }

    public final void a(final Context context, final String str, Y6 y6) {
        List<String> listEmptyList;
        String[] list;
        int i;
        if (this.g.get()) {
            return;
        }
        if (y6.d == 0 || System.currentTimeMillis() - y6.d >= this.b) {
            P9 p9B = new C2212g7(str, y6).b();
            if (p9B.b() && (i = y6.c + 1) < this.d) {
                I9 i9 = p9B.d;
                if ((i9 != null ? i9.a : null) != EnumC2337o4.s) {
                    final Y6 y62 = new Y6(y6.a, y6.b, i, System.currentTimeMillis(), false, 0, 48);
                    Nc.d().b(y62);
                    ScheduledExecutorService scheduledExecutorService = AbstractC2292l7.a;
                    long j = this.b;
                    Runnable runnable = new Runnable() { // from class: i丨l.Ll11LL11
                        @Override // java.lang.Runnable
                        public final void run() {
                            C2196f7.a(this.f16262ill, context, str, y62);
                        }
                    };
                    Intrinsics.checkNotNullParameter(runnable, "runnable");
                    AbstractC2292l7.a.schedule(runnable, j, TimeUnit.MILLISECONDS);
                    return;
                }
            }
            AbstractC2308m7.a(y6.a);
            Nc.d().a(y6);
            Context context2 = (Context) this.f.get();
            if (context2 != null) {
                ScheduledExecutorService scheduledExecutorService2 = AbstractC2292l7.a;
                Intrinsics.checkNotNullParameter(context2, "context");
                String directoryPath = context2.getFilesDir() + "/logging";
                Intrinsics.checkNotNullParameter(directoryPath, "directoryPath");
                File file = new File(directoryPath);
                if (!file.exists() || !file.isDirectory() || (list = file.list()) == null || (listEmptyList = ArraysKt.toList(list)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                for (String fileName : listEmptyList) {
                    Z6 z6D = Nc.d();
                    z6D.getClass();
                    Intrinsics.checkNotNullParameter(fileName, "fileName");
                    if (T1.a(z6D, "filename=\"" + fileName + '\"', null, null, null, null, null, 62).isEmpty()) {
                        AbstractC2308m7.a(fileName);
                    }
                }
            }
        }
    }

    public static final void a(C2196f7 this$0, Context context, String url, Y6 updatedData) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(url, "$url");
        Intrinsics.checkNotNullParameter(updatedData, "$updatedData");
        this$0.a(context, url, updatedData);
    }
}
