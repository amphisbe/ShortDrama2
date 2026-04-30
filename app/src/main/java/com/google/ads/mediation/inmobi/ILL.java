package com.google.ads.mediation.inmobi;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.inmobi.sdk.SdkInitializationListener;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ILL implements SdkInitializationListener {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static ILL f4943IL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayList f25178ILil = new ArrayList();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f25177IL1Iii = 0;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LlLI1 f25176I1I = new LlLI1();

    public interface IL1Iii {
        void onInitializeError(@NonNull AdError adError);

        void onInitializeSuccess();
    }

    public static ILL IL1Iii() {
        if (f4943IL == null) {
            f4943IL = new ILL();
        }
        return f4943IL;
    }

    public void ILil(Context context, String str, IL1Iii iL1Iii) {
        if (this.f25177IL1Iii == 2) {
            iL1Iii.onInitializeSuccess();
            return;
        }
        this.f25178ILil.add(iL1Iii);
        if (this.f25177IL1Iii == 1) {
            return;
        }
        this.f25177IL1Iii = 1;
        this.f25176I1I.I1I(context, str, iILLL1.IL1Iii(), this);
    }

    @Override // com.inmobi.sdk.SdkInitializationListener
    public void onInitializationComplete(Error error) {
        if (error == null) {
            String str = InMobiMediationAdapter.ERROR_MESSAGE_FOR_INVALID_ACCOUNTID;
            this.f25177IL1Iii = 2;
            Iterator it = this.f25178ILil.iterator();
            while (it.hasNext()) {
                ((IL1Iii) it.next()).onInitializeSuccess();
            }
        } else {
            this.f25177IL1Iii = 0;
            AdError adErrorIL1Iii = IiL.IL1Iii(101, error.getLocalizedMessage());
            Iterator it2 = this.f25178ILil.iterator();
            while (it2.hasNext()) {
                ((IL1Iii) it2.next()).onInitializeError(adErrorIL1Iii);
            }
        }
        this.f25178ILil.clear();
    }
}
