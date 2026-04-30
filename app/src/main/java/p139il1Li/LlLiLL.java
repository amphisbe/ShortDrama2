package p139il1Li;

import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.internal.ServerProtocol;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.smartdigimkt.x.g;
import io.adjoe.core.net.e0;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: i丨l1Li.LlLiL丨L丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class LlLiLL implements iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final UUID f30823I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final e0 f30824IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final String f30825ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30826ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Collection f16589ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final ILil f30827Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final long f16590IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f16591IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public iiIIi11 f30828Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final iILilI f30829LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final Map f16592Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final HashMap f16593L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f16594iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final Map f16595lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final I1L11L f16596lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final IiL f16597llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f16598lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final String f16599il;

    public LlLiLL(li11 provider, e0 e0Var, iILilI iilili, Throwable th, String platform) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.f30824IL1Iii = e0Var;
        this.f30826ILil = platform;
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        this.f30823I1I = uuidRandomUUID;
        this.f16590IL = System.currentTimeMillis() / 1000;
        this.f30827Ilil = new ILil();
        this.f16598lLi1LL = provider.iIlLiL();
        provider.iIi1();
        this.f16594iILLL1 = "3.3.2";
        provider.f();
        this.f16591IiL = null;
        this.f16593L11I = new HashMap();
        provider.q();
        this.f16599il = "https://prod.adjoe.zone";
        provider.e();
        this.f30825ILL = "production";
        provider.mo10972il();
        this.f16592Ll1 = null;
        provider.mo10965Ll1();
        this.f16595lIiI = null;
        provider.l();
        this.f16589ILl = null;
        this.f16597llL1ii = new IiL(provider);
        this.f16596lIlii = new I1L11L(provider);
        if (th != null) {
            this.f30828Lil = new iiIIi11(th);
        }
        this.f30829LlLI1 = iilili;
        ILil(provider);
    }

    public final LlLiLL IL1Iii(Map extraTags) {
        Intrinsics.checkNotNullParameter(extraTags, "extraTags");
        this.f16593L11I.putAll(extraTags);
        return this;
    }

    public final void ILil(li11 li11Var) {
        this.f16593L11I.put("platform", this.f30826ILil);
        this.f16593L11I.put("app.build_id", li11Var.g());
        li11Var.G();
    }

    @Override // p139il1Li.iILLL1
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        String string = this.f30823I1I.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject jSONObjectPut = jSONObject.put("event_id", StringsKt.replace$default(string, "-", "", false, 4, (Object) null)).put("timestamp", this.f16590IL).put("debug_meta", new i1().a()).put("platform", this.f30826ILil);
        e0 e0Var = this.f30824IL1Iii;
        if (e0Var != null) {
            jSONObjectPut.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, e0Var.toString());
        }
        C3509Lil c3509Lil = C3509Lil.f30820IL1Iii;
        if (!c3509Lil.I1I(this.f16598lLi1LL)) {
            jSONObjectPut.put("logger", this.f16598lLi1LL);
        }
        if (!c3509Lil.I1I(null)) {
            jSONObjectPut.put("transaction", (Object) null);
        }
        if (!c3509Lil.I1I(this.f16599il)) {
            jSONObjectPut.put("server_name", this.f16599il);
        }
        if (!c3509Lil.I1I(this.f16594iILLL1)) {
            jSONObjectPut.put("release", this.f16594iILLL1);
        }
        if (!c3509Lil.I1I(this.f16591IiL)) {
            jSONObjectPut.put("dist", this.f16591IiL);
        }
        if (!this.f16593L11I.isEmpty()) {
            jSONObjectPut.put("tags", c3509Lil.ILil(this.f16593L11I));
        }
        if (!c3509Lil.I1I(this.f30825ILL)) {
            jSONObjectPut.put("environment", this.f30825ILL);
        }
        Map map = this.f16592Ll1;
        if (map != null && !map.isEmpty()) {
            jSONObjectPut.put("modules", c3509Lil.ILil(this.f16592Ll1));
        }
        Map map2 = this.f16595lIiI;
        if (map2 != null && !map2.isEmpty()) {
            jSONObjectPut.put("extra", c3509Lil.ILil(this.f16595lIiI));
        }
        Collection collection = this.f16589ILl;
        if (collection != null && !collection.isEmpty()) {
            jSONObjectPut.put(FileUploadManager.c, c3509Lil.IL1Iii(this.f16589ILl));
        }
        jSONObjectPut.put(ServerProtocol.DIALOG_PARAM_SDK_VERSION, this.f30827Ilil.a());
        iiIIi11 iiiii11 = this.f30828Lil;
        if (iiiii11 != null) {
            jSONObjectPut.put(g.A, iiiii11.a());
        }
        iILilI iilili = this.f30829LlLI1;
        if (iilili != null) {
            jSONObjectPut.put("message", iilili.a());
        }
        jSONObjectPut.put("user", this.f16597llL1ii.a());
        jSONObjectPut.put("contexts", this.f16596lIlii.a());
        Intrinsics.checkNotNull(jSONObjectPut);
        return jSONObjectPut;
    }
}
