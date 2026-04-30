package p222LI;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f33398I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f33399IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final int f33400ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f33401Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final String f19653IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final String f19654IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List f19655L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final String f19656iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final String f19657lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean f19658il;

    public IL1Iii(@Nullable JSONObject jSONObject) {
        List listEmptyList;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("Platform");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.f33399IL1Iii = strOptString;
            this.f33400ILil = jSONObject.optInt("AndroidVersion");
            String strOptString2 = jSONObject.optString("Rating");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            this.f33398I1I = strOptString2;
            String strOptString3 = jSONObject.optString("NumOfRatings");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            this.f19653IL = strOptString3;
            String strOptString4 = jSONObject.optString("Size");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            this.f33401Ilil = strOptString4;
            String strOptString5 = jSONObject.optString("Installs");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            this.f19657lLi1LL = strOptString5;
            String strOptString6 = jSONObject.optString("AgeRating");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            this.f19656iILLL1 = strOptString6;
            String strOptString7 = jSONObject.optString("Category");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            this.f19654IiL = strOptString7;
            this.f19658il = jSONObject.optBoolean("HasInAppPurchases");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("CategoryTranslations");
            if (jSONArrayOptJSONArray != null) {
                IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(new ILil(jSONArrayOptJSONArray.getJSONObject(((IntIterator) it).nextInt())));
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            this.f19655L11I = listEmptyList;
            return;
        }
        throw new IllegalArgumentException("Null Json Object");
    }
}
