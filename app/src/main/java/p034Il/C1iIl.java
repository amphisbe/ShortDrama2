package p034Il;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import io.adjoe.sdk.internal.I11L;
import io.adjoe.sdk.internal.LlLLL;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I丨l.丨1丨iIl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class C1iIl extends Lambda implements Function0 {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final /* synthetic */ LlLLL f910ill;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1iIl(LlLLL llLLL) {
        super(0);
        this.f910ill = llLLL;
    }

    public static final void ILil(LlLLL this$0, AppSetIdInfo appSetIdInfo) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(appSetIdInfo, "appSetIdInfo");
        this$0.f30597ILil.m10916lLi1LL("ADJOE_APP_SET_IO", appSetIdInfo.getId());
        this$0.f30597ILil.m10916lLi1LL("ADJOE_APP_SET_SCOPE", appSetIdInfo.getScope() == 1 ? "app" : "developer");
    }

    public final void a() {
        Context context = this.f910ill.f30596IL1Iii;
        final LlLLL llLLL = this.f910ill;
        I11L.iIi1(context, new OnSuccessListener() { // from class: I丨l.l丨
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                C1iIl.ILil(llLLL, (AppSetIdInfo) obj);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
