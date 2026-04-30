package p222LI;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ArrayList f33394I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final int f33395IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayList f33396ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final int f33397Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f19652IL;

    public I1I(JSONObject json, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        this.f33395IL1Iii = json.optInt("TotalCoins");
        this.f33396ILil = new ArrayList();
        this.f33394I1I = new ArrayList();
        JSONArray jSONArrayOptJSONArray = json.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                this.f33396ILil.add(new IL(jSONObject));
            }
        }
        JSONArray jSONArrayOptJSONArray2 = json.optJSONArray(str2);
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i2);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                this.f33394I1I.add(new IL(jSONObject2));
            }
        }
        this.f33397Ilil = json.optInt("HighestBonusEventCoins");
        this.f19652IL = json.optInt("HighestSequentialEventCoins");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PlaytimeAdvancePlusConfig{");
        sb.append("\n\ttotalCoins=");
        sb.append(this.f33395IL1Iii);
        sb.append("\n\tsequentialEvents=[ ");
        if (this.f33396ILil.isEmpty()) {
            sb.append("\n\tEmpty");
        }
        Iterator it = this.f33396ILil.iterator();
        while (it.hasNext()) {
            sb.append(((IL) it.next()).toString());
            sb.append(",");
        }
        sb.append("\n\t],");
        sb.append("\n\t bonusEvents=[ ");
        if (this.f33394I1I.isEmpty()) {
            sb.append("\n\tEmpty");
        }
        Iterator it2 = this.f33394I1I.iterator();
        while (it2.hasNext()) {
            sb.append(((IL) it2.next()).toString());
            sb.append(",");
        }
        sb.append("\n\t],");
        sb.append("\n\t highestBonusEventCoins=");
        sb.append(this.f33397Ilil);
        sb.append("\n\t highestSequentialEventCoins=");
        sb.append(this.f19652IL);
        sb.append("\n\t}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
