package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PendingPurchasesParams;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryPurchasesParams;
import com.inmobi.media.C2439ub;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.inmobi.media.ub, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2439ub {
    public C2133bb a;
    public BillingClient b;
    public final AtomicInteger c = new AtomicInteger(0);
    public final C2184eb d = new C2184eb();
    public final int e = 2;

    public static final void a(BillingResult billingResult, List list) {
        Intrinsics.checkNotNullParameter(billingResult, "<anonymous parameter 0>");
    }

    public static final void b(BillingResult billingResult, List list) {
        Intrinsics.checkNotNullParameter(billingResult, "<anonymous parameter 0>");
    }

    public static BillingClient b(Context context) {
        try {
            return BillingClient.newBuilder(context).enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build()).setListener(new PurchasesUpdatedListener() { // from class: i丨l.L丨i
                @Override // com.android.billingclient.api.PurchasesUpdatedListener
                public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                    C2439ub.b(billingResult, list);
                }
            }).build();
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            return null;
        } catch (NoClassDefFoundError e2) {
            S5 s52 = S5.a;
            C2191f2 event = new C2191f2(e2);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
            return null;
        }
    }

    public final void a(Context context, C2133bb onComplete) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        try {
            this.a = onComplete;
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            if (string == null) {
                a(new C2216gb((short) 2236), (C2184eb) null);
                return;
            }
            BillingClient billingClient = (BillingClient) (StringsKt.startsWith$default(string, "6", false, 2, (Object) null) ? new C2391rb(this) : StringsKt.startsWith$default(string, "7", false, 2, (Object) null) ? new C2407sb(this) : new C2423tb(this)).invoke(context);
            if (billingClient == null) {
                a(new C2216gb((short) 2233), (C2184eb) null);
                return;
            }
            this.b = billingClient;
            C2376qb onComplete2 = new C2376qb(this);
            Intrinsics.checkNotNullParameter(onComplete2, "onComplete");
            BillingClient billingClient2 = this.b;
            if (billingClient2 != null) {
                billingClient2.startConnection(new C2344ob(this, onComplete2));
            }
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            a(new C2216gb((short) 2237), (C2184eb) null);
        }
    }

    public static final void b(final C2439ub this$0, final Function1 onComplete, BillingResult billingResult, List purchasesResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onComplete, "$onComplete");
        Intrinsics.checkNotNullParameter(billingResult, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(purchasesResult, "purchasesResult");
        C2184eb c2184eb = this$0.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchasesResult) {
            Purchase purchase = (Purchase) obj;
            if (purchase.getPurchaseState() == 1 && purchase.isAcknowledged()) {
                arrayList.add(obj);
            }
        }
        c2184eb.b = arrayList.size();
        Uc.a(new Runnable() { // from class: i丨l.IllIli1
            @Override // java.lang.Runnable
            public final void run() {
                C2439ub.b(onComplete, this$0);
            }
        });
    }

    public static final void b(Function1 onComplete, C2439ub this$0) {
        Intrinsics.checkNotNullParameter(onComplete, "$onComplete");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        onComplete.invoke(this$0.d);
    }

    public final void a(AbstractC2264jb abstractC2264jb, C2184eb c2184eb) {
        AbstractC2280kb.a(abstractC2264jb);
        C2133bb c2133bb = this.a;
        if (c2133bb != null) {
            c2133bb.invoke(c2184eb);
        }
    }

    public static BillingClient a(Context context) {
        try {
            return BillingClient.newBuilder(context).enablePendingPurchases().setListener(new PurchasesUpdatedListener() { // from class: i丨l.i1l
                @Override // com.android.billingclient.api.PurchasesUpdatedListener
                public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                    C2439ub.a(billingResult, list);
                }
            }).build();
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            return null;
        } catch (NoClassDefFoundError e2) {
            S5 s52 = S5.a;
            C2191f2 event = new C2191f2(e2);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
            return null;
        }
    }

    public final void a(final C2360pb onComplete) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        QueryPurchasesParams.Builder builderNewBuilder = QueryPurchasesParams.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
        builderNewBuilder.setProductType("inapp");
        QueryPurchasesParams.Builder builderNewBuilder2 = QueryPurchasesParams.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder(...)");
        builderNewBuilder2.setProductType("subs");
        BillingClient billingClient = this.b;
        if (billingClient != null) {
            billingClient.queryPurchasesAsync(builderNewBuilder.build(), new PurchasesResponseListener() { // from class: i丨l.iilI丨l丨
                @Override // com.android.billingclient.api.PurchasesResponseListener
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    C2439ub.a(this.f30766IL1Iii, onComplete, billingResult, list);
                }
            });
        }
        BillingClient billingClient2 = this.b;
        if (billingClient2 != null) {
            billingClient2.queryPurchasesAsync(builderNewBuilder2.build(), new PurchasesResponseListener() { // from class: i丨l.L丨1ILI丨I
                @Override // com.android.billingclient.api.PurchasesResponseListener
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    C2439ub.b(this.f30759IL1Iii, onComplete, billingResult, list);
                }
            });
        }
    }

    public static final void a(final C2439ub this$0, final Function1 onComplete, BillingResult billingResult, List purchasesResult) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onComplete, "$onComplete");
        Intrinsics.checkNotNullParameter(billingResult, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(purchasesResult, "purchasesResult");
        C2184eb c2184eb = this$0.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchasesResult) {
            Purchase purchase = (Purchase) obj;
            if (purchase.getPurchaseState() == 1 && purchase.isAcknowledged()) {
                arrayList.add(obj);
            }
        }
        c2184eb.a = arrayList.size();
        Uc.a(new Runnable() { // from class: i丨l.LiI1III
            @Override // java.lang.Runnable
            public final void run() {
                C2439ub.a(onComplete, this$0);
            }
        });
    }

    public static final void a(Function1 onComplete, C2439ub this$0) {
        Intrinsics.checkNotNullParameter(onComplete, "$onComplete");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        onComplete.invoke(this$0.d);
    }
}
