package com.inmobi.media;

import android.content.Context;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.inmobi.media.ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2502ya {
    public static volatile Picasso b;
    public static final C2502ya a = new C2502ya();
    public static final Object c = new Object();
    public static final ArrayList d = new ArrayList();
    public static final C2486xa e = new C2486xa();

    public static final WeakReference a(C2502ya c2502ya, Context context) {
        c2502ya.getClass();
        int size = d.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = d;
            Context context2 = (Context) ((WeakReference) arrayList.get(i)).get();
            if (context2 != null && Intrinsics.areEqual(context2, context)) {
                return (WeakReference) arrayList.get(i);
            }
        }
        return null;
    }

    public static final /* synthetic */ String d() {
        return "ya";
    }

    @NotNull
    public final Picasso a(@NotNull Context context) {
        WeakReference weakReference;
        Picasso picassoBuild;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (c) {
            try {
                int size = d.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        weakReference = null;
                        break;
                    }
                    ArrayList arrayList = d;
                    Context context2 = (Context) ((WeakReference) arrayList.get(i)).get();
                    if (context2 != null && Intrinsics.areEqual(context2, context)) {
                        weakReference = (WeakReference) arrayList.get(i);
                        break;
                    }
                    i++;
                }
                if (weakReference == null) {
                    d.add(new WeakReference(context));
                }
                picassoBuild = b;
                if (picassoBuild == null) {
                    picassoBuild = new Picasso.Builder(context).build();
                    b = picassoBuild;
                    Uc.a(context, e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Intrinsics.checkNotNullExpressionValue(picassoBuild, "synchronized(...)");
        return picassoBuild;
    }

    @Nullable
    public final Object a(@NotNull InvocationHandler connectionCallbackHandler) {
        Intrinsics.checkNotNullParameter(connectionCallbackHandler, "connectionCallbackHandler");
        try {
            return Proxy.newProxyInstance(Callback.class.getClassLoader(), new Class[]{Callback.class}, connectionCallbackHandler);
        } catch (Exception unused) {
            return null;
        }
    }
}
