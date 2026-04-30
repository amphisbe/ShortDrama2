package com.tapjoy;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\"\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR2\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00040#j\b\u0012\u0004\u0012\u00020\u0004`$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b\u000f\u0010)RS\u00101\u001a>\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060+0*j\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060+`,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/tapjoy/TJCurrencyParameters;", "", "<init>", "()V", "", "currencyId", "", "currencyBalance", "", "saveCurrencyBalance", "(Ljava/lang/String;I)V", "currencyAmountRequired", "saveCurrencyAmountRequired", "", "currencyIdList", "setCurrencyIdList", "(Ljava/util/List;)V", "getCurrencyAmountRequired", "(Ljava/lang/String;)I", "getCurrencyBalance", "Landroid/content/Context;", AdminPermission.CONTEXT, "fetchCurrencyParams", "(Landroid/content/Context;)V", "", "a", "Z", "isSelfManaged", "()Z", "setSelfManaged", "(Z)V", "b", "getAllowCurrencySetBalance", "setAllowCurrencySetBalance", "allowCurrencySetBalance", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "getCurrencyIdList", "()Ljava/util/ArrayList;", "(Ljava/util/ArrayList;)V", "Ljava/util/HashMap;", "Lkotlin/Pair;", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "getCurrencyMap", "()Ljava/util/HashMap;", "currencyMap", "TapjoySDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TJCurrencyParameters {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isSelfManaged;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean allowCurrencySetBalance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ArrayList currencyIdList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HashMap currencyMap = new HashMap();

    public final void setCurrencyIdList(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.currencyIdList = arrayList;
    }

    public final void fetchCurrencyParams(@Nullable Context context) {
        if (context == null) {
            return;
        }
        TJKeyValueStorage tJKeyValueStorage = new TJKeyValueStorage(context, TapjoyConstants.TJC_PREFERENCE);
        if (tJKeyValueStorage.contains(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_IDS)) {
            String string = tJKeyValueStorage.getString(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_IDS, "[]");
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String strOptString = jSONObject.optString("currency_id");
                    this.isSelfManaged = Intrinsics.areEqual(jSONObject.optString("currency_type"), TapjoyConstants.PREF_CURRENCY_SELF_MANAGED);
                    this.allowCurrencySetBalance = jSONObject.optBoolean("allow_pub_currency_set_balance");
                    arrayList.add(strOptString);
                }
            } catch (JSONException unused) {
                TapjoyLog.d("Failed to parse currency id list");
            }
            if (!arrayList.isEmpty()) {
                this.currencyIdList = arrayList;
            }
        }
        if (this.isSelfManaged || this.allowCurrencySetBalance) {
            return;
        }
        int i2 = tJKeyValueStorage.getInt(TJCurrencyParametersKt.PREF_SERVER_CURRENCY_BALANCE, -9999);
        if (this.currencyIdList.isEmpty()) {
            return;
        }
        saveCurrencyBalance((String) CollectionsKt.first((List) this.currencyIdList), i2);
    }

    public final boolean getAllowCurrencySetBalance() {
        return this.allowCurrencySetBalance;
    }

    public final int getCurrencyAmountRequired(@NotNull String currencyId) {
        Pair pair;
        Integer num;
        Intrinsics.checkNotNullParameter(currencyId, "currencyId");
        if (!this.currencyMap.containsKey(currencyId) || (pair = (Pair) this.currencyMap.get(currencyId)) == null || (num = (Integer) pair.getSecond()) == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int getCurrencyBalance(@NotNull String currencyId) {
        Pair pair;
        Integer num;
        Intrinsics.checkNotNullParameter(currencyId, "currencyId");
        if (!this.currencyMap.containsKey(currencyId) || (pair = (Pair) this.currencyMap.get(currencyId)) == null || (num = (Integer) pair.getFirst()) == null) {
            return -1;
        }
        return num.intValue();
    }

    @NotNull
    public final ArrayList<String> getCurrencyIdList() {
        return this.currencyIdList;
    }

    @NotNull
    public final HashMap<String, Pair<Integer, Integer>> getCurrencyMap() {
        return this.currencyMap;
    }

    /* JADX INFO: renamed from: isSelfManaged, reason: from getter */
    public final boolean getIsSelfManaged() {
        return this.isSelfManaged;
    }

    public final void saveCurrencyAmountRequired(@NotNull String currencyId, int currencyAmountRequired) {
        Pair pair;
        Intrinsics.checkNotNullParameter(currencyId, "currencyId");
        HashMap map = this.currencyMap;
        Pair pair2 = (Pair) map.get(currencyId);
        if (pair2 == null || (pair = Pair.copy$default(pair2, null, Integer.valueOf(currencyAmountRequired), 1, null)) == null) {
            pair = new Pair(null, Integer.valueOf(currencyAmountRequired));
        }
        map.put(currencyId, pair);
    }

    public final void saveCurrencyBalance(@NotNull String currencyId, int currencyBalance) {
        Pair pair;
        Intrinsics.checkNotNullParameter(currencyId, "currencyId");
        HashMap map = this.currencyMap;
        Pair pair2 = (Pair) map.get(currencyId);
        if (pair2 == null || (pair = Pair.copy$default(pair2, Integer.valueOf(currencyBalance), null, 2, null)) == null) {
            pair = new Pair(Integer.valueOf(currencyBalance), null);
        }
        map.put(currencyId, pair);
    }

    public final void setAllowCurrencySetBalance(boolean z) {
        this.allowCurrencySetBalance = z;
    }

    public final void setCurrencyIdList(@Nullable List<String> currencyIdList) {
        this.currencyIdList.clear();
        if (currencyIdList != null) {
            this.currencyIdList.addAll(currencyIdList);
        }
    }

    public final void setSelfManaged(boolean z) {
        this.isSelfManaged = z;
    }
}
