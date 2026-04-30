package p222LI;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f33402IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33403ILil;

    public ILil(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("Name");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.f33403ILil = strOptString;
            String strOptString2 = jSONObject.optString("Language");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            this.f33402IL1Iii = strOptString2;
            return;
        }
        throw new IllegalArgumentException("Null Json Object");
    }
}
