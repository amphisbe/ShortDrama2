package p222LI;

import com.facebook.internal.AnalyticsEvents;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: 丨LI丨.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class iILLL1 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ArrayList f33408I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f33409IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final boolean f33410ILil;

    public iILLL1(@NotNull JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f33409IL1Iii = json.getInt("LastAchievedDay");
        this.f33410ILil = json.getBoolean(AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_FAILED);
        this.f33408I1I = new ArrayList();
        JSONArray jSONArray = json.getJSONArray("CoinSettings");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Intrinsics.checkNotNull(jSONObject);
            this.f33408I1I.add(new lLi1LL(jSONObject));
        }
    }
}
