package p034Il;

import android.content.Context;
import io.adjoe.sdk.internal.StartupInitializer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import p139il1Li.IL1Iii;

/* JADX INFO: renamed from: I丨l.丨il, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C1213il extends Lambda implements Function0 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ StartupInitializer f915ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final /* synthetic */ Context f916;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1213il(StartupInitializer startupInitializer, Context context) {
        super(0);
        this.f915ill = startupInitializer;
        this.f916 = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!IL1Iii.f30775IL1Iii.m11079IL()) {
            StartupInitializer.IL1Iii(this.f915ill, this.f916);
        }
        return Unit.INSTANCE;
    }
}
