package com.novelah.util;

import android.app.Activity;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.tools.LogUtil;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.ConsentRequestParameters;
import com.google.android.ump.FormError;
import com.google.android.ump.UserMessagingPlatform;
import com.novelah.key.SpKeyConstantKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bJ\"\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0002J\"\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000bH\u0002J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/novelah/util/UserMessagingPlatformManager;", "", "<init>", "()V", "consentForm", "Lcom/google/android/ump/ConsentForm;", "initConsent", "", "activity", "Landroid/app/Activity;", "onComplete", "Lkotlin/Function0;", "loadConsentForm", "showFormIfRequired", "canInitAdSDK", "", "saveShowedGDPR", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserMessagingPlatformManager {

    @NotNull
    public static final UserMessagingPlatformManager INSTANCE = new UserMessagingPlatformManager();

    @Nullable
    private static ConsentForm consentForm;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void initConsent$default(UserMessagingPlatformManager userMessagingPlatformManager, Activity activity, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        userMessagingPlatformManager.initConsent(activity, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initConsent$lambda$1(Function0 function0, FormError formError) {
        LogUtil.INSTANCE.e("ConsentManager", "Consent info update failed: " + formError.getMessage());
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void loadConsentForm(final Activity activity, final Function0<Unit> onComplete) {
        UserMessagingPlatform.loadConsentForm(activity, new UserMessagingPlatform.OnConsentFormLoadSuccessListener() { // from class: com.novelah.util.LI丨l
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadSuccessListener
            public final void onConsentFormLoadSuccess(ConsentForm consentForm2) {
                UserMessagingPlatformManager.loadConsentForm$lambda$2(activity, onComplete, consentForm2);
            }
        }, new UserMessagingPlatform.OnConsentFormLoadFailureListener() { // from class: com.novelah.util.iI
            @Override // com.google.android.ump.UserMessagingPlatform.OnConsentFormLoadFailureListener
            public final void onConsentFormLoadFailure(FormError formError) {
                UserMessagingPlatformManager.loadConsentForm$lambda$3(onComplete, formError);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadConsentForm$default(UserMessagingPlatformManager userMessagingPlatformManager, Activity activity, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        userMessagingPlatformManager.loadConsentForm(activity, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadConsentForm$lambda$2(Activity activity, Function0 function0, ConsentForm consentForm2) {
        consentForm = consentForm2;
        INSTANCE.showFormIfRequired(activity, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadConsentForm$lambda$3(Function0 function0, FormError formError) {
        LogUtil.INSTANCE.e("ConsentManager", "Consent form load error: " + formError.getMessage());
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showFormIfRequired$default(UserMessagingPlatformManager userMessagingPlatformManager, Activity activity, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        userMessagingPlatformManager.showFormIfRequired(activity, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFormIfRequired$lambda$4(Function0 function0, FormError formError) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean canInitAdSDK() {
        return MMKVUtils.INSTANCE.getBoolean(SpKeyConstantKt.AD_GDPR_SHOW, false);
    }

    public final void initConsent(@NotNull final Activity activity, @Nullable final Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final ConsentInformation consentInformation = UserMessagingPlatform.getConsentInformation(activity);
        if (consentInformation.canRequestAds() && onComplete != null) {
            onComplete.invoke();
        }
        consentInformation.requestConsentInfoUpdate(activity, new ConsentRequestParameters.Builder().setTagForUnderAgeOfConsent(false).build(), new ConsentInformation.OnConsentInfoUpdateSuccessListener() { // from class: com.novelah.util.i1
            @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateSuccessListener
            public final void onConsentInfoUpdateSuccess() {
                UserMessagingPlatformManager.initConsent$lambda$0(consentInformation, activity, onComplete);
            }
        }, new ConsentInformation.OnConsentInfoUpdateFailureListener() { // from class: com.novelah.util.ili丨11
            @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
            public final void onConsentInfoUpdateFailure(FormError formError) {
                UserMessagingPlatformManager.initConsent$lambda$1(onComplete, formError);
            }
        });
    }

    public final void saveShowedGDPR() {
        MMKVUtils.INSTANCE.putBoolean(SpKeyConstantKt.AD_GDPR_SHOW, true);
    }

    private UserMessagingPlatformManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initConsent$lambda$0(ConsentInformation consentInformation, Activity activity, Function0 function0) {
        if (consentInformation.isConsentFormAvailable()) {
            INSTANCE.loadConsentForm(activity, function0);
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    private final void showFormIfRequired(Activity activity, final Function0<Unit> onComplete) {
        if (UserMessagingPlatform.getConsentInformation(activity).getConsentStatus() == 2) {
            ConsentForm consentForm2 = consentForm;
            if (consentForm2 != null) {
                consentForm2.show(activity, new ConsentForm.OnConsentFormDismissedListener() { // from class: com.novelah.util.iIilII1
                    @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
                    public final void onConsentFormDismissed(FormError formError) {
                        UserMessagingPlatformManager.showFormIfRequired$lambda$4(onComplete, formError);
                    }
                });
                return;
            }
            return;
        }
        if (onComplete != null) {
            onComplete.invoke();
        }
    }
}
