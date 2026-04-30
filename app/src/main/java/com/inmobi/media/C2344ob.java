package com.inmobi.media;

import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.inmobi.media.C2344ob;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ob, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2344ob implements BillingClientStateListener {
    public final /* synthetic */ C2439ub a;
    public final /* synthetic */ C2376qb b;

    public static final void a(Function1 onComplete, AbstractC2328nb result) {
        Intrinsics.checkNotNullParameter(onComplete, "$onComplete");
        Intrinsics.checkNotNullParameter(result, "$result");
        onComplete.invoke(result);
    }

    public C2344ob(C2439ub c2439ub, C2376qb c2376qb) {
        this.a = c2439ub;
        this.b = c2376qb;
    }

    public static final void a(Function1 onComplete, C2439ub this$0) {
        Intrinsics.checkNotNullParameter(onComplete, "$onComplete");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        onComplete.invoke(new C2296lb("Billing Service Disconnected", -1));
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingServiceDisconnected() {
        this.a.getClass();
        final C2376qb c2376qb = this.b;
        final C2439ub c2439ub = this.a;
        Uc.a(new Runnable() { // from class: i丨l.LLl丨lil
            @Override // java.lang.Runnable
            public final void run() {
                C2344ob.a(c2376qb, c2439ub);
            }
        });
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingSetupFinished(BillingResult billingResult) {
        final AbstractC2328nb c2296lb;
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        this.a.getClass();
        Objects.toString(billingResult);
        if (billingResult.getResponseCode() == 0) {
            c2296lb = C2312mb.a;
        } else {
            int responseCode = billingResult.getResponseCode();
            String debugMessage = billingResult.getDebugMessage();
            Intrinsics.checkNotNullExpressionValue(debugMessage, "getDebugMessage(...)");
            c2296lb = new C2296lb(debugMessage, responseCode);
        }
        final C2376qb c2376qb = this.b;
        Uc.a(new Runnable() { // from class: i丨l.ilI丨1ILI
            @Override // java.lang.Runnable
            public final void run() {
                C2344ob.a(c2376qb, c2296lb);
            }
        });
    }
}
