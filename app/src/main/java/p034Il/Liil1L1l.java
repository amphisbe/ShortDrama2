package p034Il;

import android.content.Context;
import io.adjoe.core.net.x;
import io.adjoe.sdk.internal.C3402ILl;
import io.adjoe.sdk.internal.iIi1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p139il1Li.L1l;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class Liil1L1l {

    public class IL1Iii extends iliiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ L1l f21956IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ String f21957ILil;

        public IL1Iii(L1l l1l, String str) {
            this.f21956IL1Iii = l1l;
            this.f21957ILil = str;
        }

        @Override // p034Il.iliiL
        public final void IL1Iii(x xVar) {
            try {
                super.IL1Iii(xVar);
                throw null;
            } catch (Exception e) {
                this.f21956IL1Iii.onError(e);
            }
        }

        @Override // p034Il.iliiL
        /* JADX INFO: renamed from: I丨L */
        public final void mo1182IL(JSONObject jSONObject) {
            super.mo1182IL(jSONObject);
            try {
                LI11 li11 = new LI11(jSONObject);
                L1l l1l = this.f21956IL1Iii;
                if (l1l != null) {
                    l1l.onSuccess(li11);
                }
            } catch (Exception e) {
                Intrinsics.checkNotNullParameter("s2s_tracking", "category");
                new iIi1("s2s_tracking", null).ILil("bad Response").Ilil("creativeSetUUID", this.f21957ILil).Ilil("response", jSONObject.toString()).m10883IiL();
                L1l l1l2 = this.f21956IL1Iii;
                if (l1l2 != null) {
                    l1l2.onError(e);
                }
            }
        }
    }

    public static void IL1Iii(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        if (AbstractC1215lL.I1I(str)) {
            Intrinsics.checkNotNullParameter("s2s_tracking", "category");
            new iIi1("s2s_tracking", null).ILil("s2sClickUrl is missing").Ilil("creativeSetUUID", str2).m10883IiL();
        } else {
            i11LL i11ll = new i11LL(str2, str3);
            C3402ILl.f30577IL1Iii.m10856IL().m10924LlLLL(context, str, i11ll.IL1Iii().toString(), new iliiL());
        }
    }

    public static void ILil(Context context, String str, String str2, String str3, L1l l1l) {
        if (AbstractC1215lL.I1I(str)) {
            Intrinsics.checkNotNullParameter("s2s_tracking", "category");
            new iIi1("s2s_tracking", null).ILil("s2sClickUrl is missing").Ilil("creativeSetUUID", str2).m10883IiL();
        } else {
            C3402ILl.f30577IL1Iii.m10856IL().llliI(context, str, new i11LL(str2, str3).IL1Iii().toString(), new IL1Iii(l1l, str2));
        }
    }
}
