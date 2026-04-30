package com.inmobi.media;

import java.net.SocketTimeoutException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class He {
    public static final boolean a(Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        int iCode = response.code();
        return !(400 <= iCode && iCode < 600);
    }

    public static final Object a(ExecutorService executorService, long j, TimeUnit unit, Callable task) throws Throwable {
        Intrinsics.checkNotNullParameter(executorService, "<this>");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(task, "task");
        Future futureSubmit = executorService.submit(task);
        Intrinsics.checkNotNullExpressionValue(futureSubmit, "submit(...)");
        try {
            return futureSubmit.get(j, unit);
        } catch (InterruptedException e) {
            futureSubmit.cancel(true);
            Thread.currentThread().interrupt();
            throw e;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause == null) {
                throw e2;
            }
            throw cause;
        } catch (TimeoutException unused) {
            futureSubmit.cancel(true);
            throw new SocketTimeoutException();
        }
    }
}
