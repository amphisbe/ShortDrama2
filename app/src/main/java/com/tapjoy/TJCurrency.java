package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import com.tapjoy.internal.a1;
import com.tapjoy.internal.j1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class TJCurrency {
    public Boolean a;
    public TJEarnedCurrencyListener b;
    public final SharedPreferences c;
    public final ExecutorService d = Executors.newSingleThreadExecutor();

    public final boolean a() {
        if (this.a == null) {
            if (!this.c.contains(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED)) {
                return false;
            }
            this.a = Boolean.valueOf(this.c.getBoolean(TapjoyConstants.PREF_CURRENCY_SELF_MANAGED, false));
        }
        return this.a.booleanValue();
    }

    public void awardCurrency(final int i, final TJAwardCurrencyListener tJAwardCurrencyListener) {
        if (i < 0) {
            TapjoyLog.e("Amount must be a positive number for the awardCurrency API");
            if (tJAwardCurrencyListener != null) {
                tJAwardCurrencyListener.onAwardCurrencyResponseFailure("Amount must be a positive number for the awardCurrency API");
                return;
            }
            return;
        }
        if (!a()) {
            this.d.submit(new Runnable() { // from class: iLLI丨I.IL丨丨l
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.f15337ill.a(i, tJAwardCurrencyListener);
                }
            });
            return;
        }
        TapjoyLog.e("awardCurrency is not supported with self managed currency");
        if (tJAwardCurrencyListener != null) {
            tJAwardCurrencyListener.onAwardCurrencyResponseFailure("awardCurrency is not supported with self managed currency");
        }
    }

    public void setEarnedCurrencyListener(TJEarnedCurrencyListener tJEarnedCurrencyListener) {
        this.b = tJEarnedCurrencyListener;
    }

    public void spendCurrency(final int i, final TJSpendCurrencyListener tJSpendCurrencyListener) {
        if (i < 0) {
            TapjoyLog.e("Amount must be a positive number for the spendCurrency API");
            if (tJSpendCurrencyListener != null) {
                tJSpendCurrencyListener.onSpendCurrencyResponseFailure("Amount must be a positive number for the spendCurrency API");
                return;
            }
            return;
        }
        if (!a()) {
            this.d.submit(new Runnable() { // from class: iLLI丨I.Ll丨1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15351ill.a(i, tJSpendCurrencyListener);
                }
            });
            return;
        }
        TapjoyLog.e("spendCurrency is not supported with self managed currency");
        if (tJSpendCurrencyListener != null) {
            tJSpendCurrencyListener.onSpendCurrencyResponseFailure("spendCurrency is not supported with self managed currency");
        }
    }

    public TJCurrency(Context context) {
        this.c = context.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
    }

    public void getCurrencyBalance(final TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        if (a()) {
            TapjoyLog.e("getCurrencyBalance is not supported with self managed currency");
            if (tJGetCurrencyBalanceListener != null) {
                tJGetCurrencyBalanceListener.onGetCurrencyBalanceResponseFailure("getCurrencyBalance is not supported with self managed currency");
                return;
            }
            return;
        }
        this.d.submit(new Runnable() { // from class: iLLI丨I.lIi丨I
            @Override // java.lang.Runnable
            public final void run() {
                this.f15369ill.a(tJGetCurrencyBalanceListener);
            }
        });
    }

    public final /* synthetic */ void a(TJGetCurrencyBalanceListener tJGetCurrencyBalanceListener) {
        new a1().a(tJGetCurrencyBalanceListener, this.b, this.c);
    }

    public final /* synthetic */ void a(int i, TJSpendCurrencyListener tJSpendCurrencyListener) {
        new j1(Integer.valueOf(i)).a(tJSpendCurrencyListener, this.c);
    }

    public final /* synthetic */ void a(int i, TJAwardCurrencyListener tJAwardCurrencyListener) throws JSONException {
        new com.tapjoy.internal.s0(Integer.valueOf(i)).a(tJAwardCurrencyListener, this.c, TJVerifier.INSTANCE.getTapjoyAwardCurrencyVerifierAndTimeStampParams(i));
    }
}
