package p222LI;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p139il1Li.L111;

/* JADX INFO: renamed from: 丨LI丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class IL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final int f33404I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f33405IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f33406ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final String f33407Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final int f19659IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int f19660IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int f19661L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f19662iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final long f19663lLi1LL;

    public IL(@NotNull JSONObject json) throws JSONException {
        Intrinsics.checkNotNullParameter(json, "json");
        String string = json.getString("Name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.f33405IL1Iii = string;
        String string2 = json.getString("Description");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.f33406ILil = string2;
        this.f33404I1I = json.getInt("Coins");
        this.f19659IL = json.optInt("Type");
        String strOptString = json.optString("RewardedAt");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.f33407Ilil = strOptString;
        this.f19663lLi1LL = json.optLong("TimedCoinsDuration");
        this.f19662iILLL1 = json.optInt("TimedCoins");
        this.f19660IiL = json.optInt("RewardsCount");
        this.f19661L11I = json.optInt("CompletedRewards");
    }

    public String toString() {
        StringBuilder sbIL1Iii = L111.IL1Iii("PlaytimeAdvancePlusEvent{name='");
        sbIL1Iii.append(this.f33405IL1Iii);
        sbIL1Iii.append("', description='");
        sbIL1Iii.append(this.f33406ILil);
        sbIL1Iii.append("', coins=");
        sbIL1Iii.append(this.f33404I1I);
        sbIL1Iii.append(", type=");
        sbIL1Iii.append(this.f19659IL);
        sbIL1Iii.append(", rewardedAt='");
        sbIL1Iii.append(this.f33407Ilil);
        sbIL1Iii.append("', timedCoinsDuration='");
        sbIL1Iii.append(this.f19663lLi1LL);
        sbIL1Iii.append("', timedCoins='");
        sbIL1Iii.append(this.f19662iILLL1);
        sbIL1Iii.append("'rewardsCount='");
        sbIL1Iii.append(this.f19660IiL);
        sbIL1Iii.append("'completedRewards='");
        sbIL1Iii.append(this.f19661L11I);
        sbIL1Iii.append("'}");
        return sbIL1Iii.toString();
    }
}
