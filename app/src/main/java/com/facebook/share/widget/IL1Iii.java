package com.facebook.share.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.FacebookCallback;
import com.facebook.appevents.InternalAppEventsLogger;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.AppCall;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.DialogFeature;
import com.facebook.internal.DialogPresenter;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.FragmentWrapper;
import com.facebook.share.Sharer;
import com.facebook.share.internal.LegacyNativeDialogParameters;
import com.facebook.share.internal.MessageDialogFeature;
import com.facebook.share.internal.NativeDialogParameters;
import com.facebook.share.internal.ShareContentValidation;
import com.facebook.share.internal.ShareInternalUtility;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.ShareLinkContent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class IL1Iii extends ShareDialog implements Sharer {

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final int f25143ILil = CallbackManagerImpl.RequestCodeOffset.Message.toRequestCode();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f25144IL1Iii;

    public class ILil extends FacebookDialogBase.ModeHandler {

        /* JADX INFO: renamed from: com.facebook.share.widget.IL1Iii$ILil$IL1Iii, reason: collision with other inner class name */
        public class C0358IL1Iii implements DialogPresenter.ParameterProvider {

            /* JADX INFO: renamed from: I1I, reason: collision with root package name */
            public final /* synthetic */ boolean f25146I1I;

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final /* synthetic */ AppCall f25147IL1Iii;

            /* JADX INFO: renamed from: ILil, reason: collision with root package name */
            public final /* synthetic */ ShareContent f25148ILil;

            public C0358IL1Iii(AppCall appCall, ShareContent shareContent, boolean z) {
                this.f25147IL1Iii = appCall;
                this.f25148ILil = shareContent;
                this.f25146I1I = z;
            }

            @Override // com.facebook.internal.DialogPresenter.ParameterProvider
            public Bundle getLegacyParameters() {
                return LegacyNativeDialogParameters.create(this.f25147IL1Iii.getCallId(), (ShareContent<?, ?>) this.f25148ILil, this.f25146I1I);
            }

            @Override // com.facebook.internal.DialogPresenter.ParameterProvider
            public Bundle getParameters() {
                return NativeDialogParameters.create(this.f25147IL1Iii.getCallId(), (ShareContent<?, ?>) this.f25148ILil, this.f25146I1I);
            }
        }

        public ILil() {
            super();
        }

        @Override // com.facebook.internal.FacebookDialogBase.ModeHandler
        public boolean canShow(ShareContent shareContent, boolean z) {
            return shareContent != null && IL1Iii.canShow((Class) shareContent.getClass());
        }

        @Override // com.facebook.internal.FacebookDialogBase.ModeHandler
        public AppCall createAppCall(ShareContent shareContent) {
            ShareContentValidation.validateForMessage(shareContent);
            AppCall appCallCreateBaseAppCall = IL1Iii.this.createBaseAppCall();
            boolean shouldFailOnDataError = IL1Iii.this.getShouldFailOnDataError();
            IL1Iii.Ilil(IL1Iii.this.getActivityContext(), shareContent, appCallCreateBaseAppCall);
            DialogPresenter.setupAppCallForNativeDialog(appCallCreateBaseAppCall, new C0358IL1Iii(appCallCreateBaseAppCall, shareContent, shouldFailOnDataError), IL1Iii.m4475IL(shareContent.getClass()));
            return appCallCreateBaseAppCall;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IL1Iii(Activity activity) {
        int i = f25143ILil;
        super(activity, i);
        this.f25144IL1Iii = false;
        ShareInternalUtility.registerStaticShareCallback(i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static DialogFeature m4475IL(Class cls) {
        if (ShareLinkContent.class.isAssignableFrom(cls)) {
            return MessageDialogFeature.MESSAGE_DIALOG;
        }
        return null;
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.internal.FacebookDialogBase
    public AppCall createBaseAppCall() {
        return new AppCall(getRequestCodeField());
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.internal.FacebookDialogBase
    public List<FacebookDialogBase<ShareContent<?, ?>, Sharer.Result>.ModeHandler> getOrderedModeHandlers() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ILil());
        return arrayList;
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.share.Sharer
    public boolean getShouldFailOnDataError() {
        return this.f25144IL1Iii;
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.share.Sharer
    public void setShouldFailOnDataError(boolean z) {
        this.f25144IL1Iii = z;
    }

    public static void Ilil(Context context, ShareContent shareContent, AppCall appCall) {
        String str;
        DialogFeature dialogFeatureM4475IL = m4475IL(shareContent.getClass());
        if (dialogFeatureM4475IL == MessageDialogFeature.MESSAGE_DIALOG) {
            str = "status";
        } else if (dialogFeatureM4475IL == MessageDialogFeature.MESSENGER_GENERIC_TEMPLATE) {
            str = AnalyticsEvents.PARAMETER_SHARE_MESSENGER_GENERIC_TEMPLATE;
        } else if (dialogFeatureM4475IL == MessageDialogFeature.MESSENGER_MEDIA_TEMPLATE) {
            str = AnalyticsEvents.PARAMETER_SHARE_MESSENGER_MEDIA_TEMPLATE;
        } else {
            str = "unknown";
        }
        InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(context);
        Bundle bundle = new Bundle();
        bundle.putString(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_TYPE, str);
        bundle.putString(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_UUID, appCall.getCallId().toString());
        bundle.putString(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PAGE_ID, shareContent.getPageId());
        internalAppEventsLogger.logEventImplicitly(AnalyticsEvents.EVENT_SHARE_MESSENGER_DIALOG_SHOW, bundle);
    }

    public static boolean canShow(Class cls) {
        DialogFeature dialogFeatureM4475IL = m4475IL(cls);
        if (dialogFeatureM4475IL != null && DialogPresenter.canPresentNativeDialogWithFeature(dialogFeatureM4475IL)) {
            return true;
        }
        return false;
    }

    @Override // com.facebook.share.widget.ShareDialog, com.facebook.internal.FacebookDialogBase
    public void registerCallbackImpl(CallbackManagerImpl callbackManagerImpl, FacebookCallback<Sharer.Result> facebookCallback) {
        ShareInternalUtility.registerSharerCallback(getRequestCodeField(), callbackManagerImpl, facebookCallback);
    }

    public IL1Iii(Activity activity, int i) {
        super(activity, i);
        this.f25144IL1Iii = false;
        ShareInternalUtility.registerStaticShareCallback(i);
    }

    public IL1Iii(Fragment fragment, int i) {
        this(new FragmentWrapper(fragment), i);
    }

    public IL1Iii(android.app.Fragment fragment, int i) {
        this(new FragmentWrapper(fragment), i);
    }

    public IL1Iii(FragmentWrapper fragmentWrapper, int i) {
        super(fragmentWrapper, i);
        this.f25144IL1Iii = false;
        ShareInternalUtility.registerStaticShareCallback(i);
    }
}
