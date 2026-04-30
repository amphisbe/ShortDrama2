package io.adjoe.sdk.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p139il1Li.iI1iI;
import p222LI.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class IL1Iii extends l1IIi1 {

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C1068IL1Iii implements Comparable {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final long f15906L11;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final String f15907LlIl;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final int f15908ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final long f15909;

        public int I1I() {
            return this.f15908ill;
        }

        public final String IL1Iii() {
            return this.f15907LlIl;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public int compareTo(C1068IL1Iii c1068IL1Iii) {
            return I11L.m10802IiL(this.f15908ill, c1068IL1Iii.f15908ill);
        }

        public long Ilil() {
            return this.f15906L11;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public long m10854IL() {
            return this.f15909;
        }

        public C1068IL1Iii(int i, long j, long j2, String str) {
            this.f15908ill = i;
            this.f15909 = j;
            this.f15906L11 = j2;
            this.f15907LlIl = str;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static List m10852iILLL1(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObject3 = jSONObject;
        JSONObject jSONObject4 = jSONObject3.getJSONObject("Apps");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject4.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObject5 = jSONObject4.getJSONObject(next);
            jSONObject5.optJSONObject("IntervalReward");
            Date dateM10828li11 = I11L.m10828li11(jSONObject5.getString("InstalledAt"));
            Date dateM10828li112 = I11L.m10828li11(jSONObject5.getString("UnInstalledAt"));
            if (dateM10828li11 == null || !(dateM10828li112 == null || dateM10828li11.after(dateM10828li112))) {
                jSONObject2 = jSONObject4;
            } else {
                String strOptString = jSONObject5.optString("CampaignType");
                String string = jSONObject5.getString("AppTitle");
                String string2 = jSONObject5.getString("AppIconURL");
                String string3 = jSONObject5.getString("AppImageURL");
                String strOptString2 = jSONObject5.optString("AppDescription", null);
                String strOptString3 = jSONObject5.optString("AppVideoURL", null);
                boolean zOptBoolean = jSONObject5.optBoolean("InAppPurchaseEnabled", false);
                Date dateM10828li113 = I11L.m10828li11(jSONObject5.optString("CampaignCreatedAt", null));
                double dOptDouble = jSONObject5.optDouble("Multiplier", 1.0d);
                String strOptString4 = jSONObject5.optString("AppCategory", null);
                String strOptString5 = jSONObject5.optString("PortraitImageURL", null);
                String strOptString6 = jSONObject5.optString("PortraitVideoURL", null);
                int iOptInt = jSONObject5.optInt("AdvanceRewardCoins", 0);
                int iOptInt2 = jSONObject5.optInt("Position", -1);
                int iOptInt3 = jSONObject5.optInt("AdvanceDailyLimit");
                int iOptInt4 = jSONObject5.optInt("AdvanceTotalLimit");
                int iOptInt5 = jSONObject5.optInt("AdvancePlusCoins");
                String strOptString7 = jSONObject5.optString("AdvancePlusRewardedAction");
                String strOptString8 = jSONObject5.optString("AdvancePlusActionDescription");
                JSONObject jSONObjectOptJSONObject = jSONObject5.optJSONObject("AdvancePlus");
                p222LI.I1I i1i = jSONObjectOptJSONObject != null ? new p222LI.I1I(jSONObjectOptJSONObject, "SequentialActions", "BonusActions") : null;
                JSONObject jSONObjectOptJSONObject2 = jSONObject5.optJSONObject("TimeRewardMultiplier");
                ILil iLilIL1Iii = jSONObjectOptJSONObject2 != null ? ILil.IL1Iii(jSONObjectOptJSONObject2) : null;
                List list = Collections.EMPTY_LIST;
                if ("offerwall".equals(strOptString)) {
                    JSONArray jSONArray = jSONObject3.getJSONObject("RewardConfigs").getJSONArray(next);
                    ArrayList arrayList2 = new ArrayList(jSONArray.length());
                    jSONObject2 = jSONObject4;
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject6 = jSONArray.getJSONObject(i);
                        arrayList2.add(new C1068IL1Iii(jSONObject6.getInt("Level"), jSONObject6.getLong("Seconds"), jSONObject6.getLong("Coins"), jSONObject6.optString("Currency")));
                    }
                    list = arrayList2;
                } else {
                    jSONObject2 = jSONObject4;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject5.optJSONObject("StreakInfo");
                iILLL1 iilll1 = jSONObjectOptJSONObject3 != null ? new iILLL1(jSONObjectOptJSONObject3) : null;
                IL1Iii iL1Iii = new IL1Iii(next, string, strOptString2, string2, string3, strOptString3, dateM10828li11, list, new iI1iI(iLilIL1Iii), false, null, null, zOptBoolean, dateM10828li113, dOptDouble, strOptString4, strOptString5, strOptString6, iOptInt, iOptInt2, null);
                iL1Iii.ILil(strOptString);
                iL1Iii.IL1Iii(iOptInt3, iOptInt4, iOptInt5, strOptString7, strOptString8);
                iL1Iii.I1I(i1i);
                iL1Iii.m10888IL(iilll1);
                arrayList.add(iL1Iii);
            }
            jSONObject3 = jSONObject;
            jSONObject4 = jSONObject2;
        }
        return arrayList;
    }

    public IL1Iii(String str, String str2, String str3, String str4, String str5, String str6, Date date, List list, iI1iI ii1ii, boolean z, String str7, String str8, boolean z2, Date date2, double d, String str9, String str10, String str11, int i, int i2, p222LI.IL1Iii iL1Iii) {
        super(str, str2, str3, str4, str5, str6, date, list, ii1ii, z, str7, str8, z2, date2, d, str9, str10, str11, i, i2, iL1Iii);
    }

    @Override // io.adjoe.sdk.internal.l1IIi1
    public /* bridge */ /* synthetic */ String Ilil() {
        return super.Ilil();
    }

    @Override // io.adjoe.sdk.internal.l1IIi1
    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ List mo10853lLi1LL() {
        return super.mo10853lLi1LL();
    }
}
