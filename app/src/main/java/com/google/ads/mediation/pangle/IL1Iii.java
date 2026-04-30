package com.google.ads.mediation.pangle;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.applovin.mediation.adapters.bytedance.BuildConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;
import java.util.Iterator;
import p089iI1L1Ll.IL;
import p089iI1L1Ll.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL1Iii implements PAGSdk.PAGInitCallback {

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL1Iii f4963lLi1LL;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f25202IL1Iii = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f25203ILil = false;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final ArrayList f25201I1I = new ArrayList();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final IL f4964IL = new IL();

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final ILil f25204Ilil = new ILil();

    /* JADX INFO: renamed from: com.google.ads.mediation.pangle.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public interface InterfaceC0360IL1Iii {
        void onInitializeError(@NonNull AdError adError);

        void onInitializeSuccess();
    }

    public void ILil(Context context, String str, InterfaceC0360IL1Iii interfaceC0360IL1Iii) {
        if (TextUtils.isEmpty(str)) {
            AdError adErrorIL1Iii = p089iI1L1Ll.IL1Iii.IL1Iii(101, "Failed to initialize Pangle SDK. Missing or invalid App ID.");
            String str2 = PangleMediationAdapter.TAG;
            adErrorIL1Iii.toString();
            interfaceC0360IL1Iii.onInitializeError(adErrorIL1Iii);
            return;
        }
        if (this.f25202IL1Iii) {
            this.f25201I1I.add(interfaceC0360IL1Iii);
        } else {
            if (this.f25203ILil) {
                interfaceC0360IL1Iii.onInitializeSuccess();
                return;
            }
            this.f25202IL1Iii = true;
            this.f25201I1I.add(interfaceC0360IL1Iii);
            this.f4964IL.I1I(context, this.f25204Ilil.IL1Iii().appId(str).setAdxId("207").setGDPRConsent(PangleMediationAdapter.getGDPRConsent()).setUserData(String.format("[{\"name\":\"mediation\",\"value\":\"google\"},{\"name\":\"adapter_version\",\"value\":\"%s\"}]", BuildConfig.VERSION_NAME)).build(), this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public void fail(int i, String str) {
        this.f25202IL1Iii = false;
        this.f25203ILil = false;
        AdError adErrorI1I = p089iI1L1Ll.IL1Iii.I1I(i, str);
        Iterator it = this.f25201I1I.iterator();
        while (it.hasNext()) {
            ((InterfaceC0360IL1Iii) it.next()).onInitializeError(adErrorI1I);
        }
        this.f25201I1I.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
    public void success() {
        this.f25202IL1Iii = false;
        this.f25203ILil = true;
        Iterator it = this.f25201I1I.iterator();
        while (it.hasNext()) {
            ((InterfaceC0360IL1Iii) it.next()).onInitializeSuccess();
        }
        this.f25201I1I.clear();
    }

    public static IL1Iii IL1Iii() {
        if (f4963lLi1LL == null) {
            f4963lLi1LL = new IL1Iii();
        }
        return f4963lLi1LL;
    }
}
