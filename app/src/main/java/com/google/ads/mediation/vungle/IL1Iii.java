package com.google.ads.mediation.vungle;

import android.content.Context;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VunglePrivacySettings;
import com.vungle.ads.VungleWrapperFramework;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii implements InitializationListener {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final IL1Iii f25210I1I = new IL1Iii();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final AtomicBoolean f25211IL1Iii = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final ArrayList f25212ILil = new ArrayList();

    /* JADX INFO: renamed from: com.google.ads.mediation.vungle.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public interface InterfaceC0361IL1Iii {
        void onInitializeError(AdError adError);

        void onInitializeSuccess();
    }

    public static IL1Iii IL1Iii() {
        return f25210I1I;
    }

    public void I1I(int i) {
        if (i == 0) {
            VunglePrivacySettings.setCOPPAStatus(false);
        } else {
            if (i != 1) {
                return;
            }
            VunglePrivacySettings.setCOPPAStatus(true);
        }
    }

    public void ILil(String str, Context context, InterfaceC0361IL1Iii interfaceC0361IL1Iii) {
        if (VungleSdkWrapper.delegate.isInitialized()) {
            interfaceC0361IL1Iii.onInitializeSuccess();
        } else {
            if (this.f25211IL1Iii.getAndSet(true)) {
                this.f25212ILil.add(interfaceC0361IL1Iii);
                return;
            }
            I1I(MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment());
            VungleSdkWrapper.delegate.init(context, str, this);
            this.f25212ILil.add(interfaceC0361IL1Iii);
        }
    }

    @Override // com.vungle.ads.InitializationListener
    public void onSuccess() {
        Iterator it = this.f25212ILil.iterator();
        while (it.hasNext()) {
            ((InterfaceC0361IL1Iii) it.next()).onInitializeSuccess();
        }
        this.f25212ILil.clear();
        this.f25211IL1Iii.set(false);
    }

    public IL1Iii() {
        VungleAds.setIntegrationName(VungleWrapperFramework.admob, "7.6.1.0".replace(FilenameUtils.EXTENSION_SEPARATOR, '_'));
    }

    @Override // com.vungle.ads.InitializationListener
    public void onError(VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Iterator it = this.f25212ILil.iterator();
        while (it.hasNext()) {
            ((InterfaceC0361IL1Iii) it.next()).onInitializeError(adError);
        }
        this.f25212ILil.clear();
        this.f25211IL1Iii.set(false);
    }
}
