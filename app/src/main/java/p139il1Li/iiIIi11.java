package p139il1Li;

import android.util.Pair;
import java.util.ArrayDeque;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: i丨l1Li.iiIIi丨11, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class iiIIi11 implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ArrayDeque f30841IL1Iii;

    /* JADX INFO: renamed from: i丨l1Li.iiIIi丨11$IL1Iii */
    public static final class IL1Iii implements iILLL1 {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final String f30842I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f30843IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f30844ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final IL f16610IL;

        public IL1Iii(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            String name = throwable.getClass().getName();
            C3509Lil c3509Lil = C3509Lil.f30820IL1Iii;
            Intrinsics.checkNotNull(name);
            Pair pairIlil = c3509Lil.Ilil(name);
            Object first = pairIlil.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            this.f30842I1I = (String) first;
            Object second = pairIlil.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            this.f30843IL1Iii = (String) second;
            this.f30844ILil = throwable.getMessage();
            this.f16610IL = new IL(throwable);
        }

        @Override // p139il1Li.iILLL1
        public final JSONObject a() throws JSONException {
            JSONObject jSONObjectPut = new JSONObject().put("type", this.f30843IL1Iii).put("value", this.f30844ILil).put("stacktrace", this.f16610IL.a());
            String str = this.f30842I1I;
            if (str != null && str.length() != 0) {
                jSONObjectPut.put("module", this.f30842I1I);
            }
            Intrinsics.checkNotNull(jSONObjectPut);
            return jSONObjectPut;
        }
    }

    public iiIIi11(Throwable t) {
        Intrinsics.checkNotNullParameter(t, "t");
        this.f30841IL1Iii = new ArrayDeque();
        HashSet hashSet = new HashSet();
        while (t != null && !hashSet.contains(t)) {
            this.f30841IL1Iii.add(new IL1Iii(t));
            hashSet.add(t);
            t = t.getCause();
        }
    }

    @Override // p139il1Li.iILLL1
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("values", C3509Lil.f30820IL1Iii.IL1Iii(this.f30841IL1Iii));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
