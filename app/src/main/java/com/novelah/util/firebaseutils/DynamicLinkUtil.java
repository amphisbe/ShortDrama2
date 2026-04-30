package com.novelah.util.firebaseutils;

import android.app.Activity;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import com.example.mvvm.tools.LogUtil;
import com.example.mvvm.utils.MainConstant;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.dynamiclinks.IL1Iii;
import com.google.firebase.dynamiclinks.ILil;
import com.google.firebase.dynamiclinks.ktx.FirebaseDynamicLinksKt;
import com.google.firebase.ktx.Firebase;
import com.novelah.util.firebaseutils.DynamicLinkUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/novelah/util/firebaseutils/DynamicLinkUtil;", "", "<init>", "()V", "creatDeepLink", "", "buildDeepLink", "Landroid/net/Uri;", "deepLink", "minVersion", "", "startGetDeepLinks", "activity", "Landroid/app/Activity;", "app_StoryMorphOnlineRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DynamicLinkUtil {

    @NotNull
    public static final DynamicLinkUtil INSTANCE = new DynamicLinkUtil();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildDeepLink$lambda$1(String str, Uri uri, final int i, IL1Iii.I1I dynamicLink) {
        Intrinsics.checkNotNullParameter(dynamicLink, "$this$dynamicLink");
        dynamicLink.Ilil(str);
        FirebaseDynamicLinksKt.androidParameters(dynamicLink, new Function1() { // from class: ilI丨L丨I.L丨1丨1丨I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DynamicLinkUtil.buildDeepLink$lambda$1$lambda$0(i, (IL1Iii.ILil.C0450IL1Iii) obj);
            }
        });
        dynamicLink.m6666L11I(uri);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildDeepLink$lambda$1$lambda$0(int i, IL1Iii.ILil.C0450IL1Iii androidParameters) {
        Intrinsics.checkNotNullParameter(androidParameters, "$this$androidParameters");
        androidParameters.ILil(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startGetDeepLinks$lambda$2(Activity activity, p166lilI1.IL1Iii iL1Iii) {
        Uri uriILil;
        if (iL1Iii != null) {
            uriILil = iL1Iii.ILil();
            LogUtil.INSTANCE.e(String.valueOf(uriILil));
        } else {
            uriILil = null;
        }
        if (uriILil != null) {
            LogUtil.INSTANCE.e(uriILil.toString());
            FBDeepLinkManager.INSTANCE.getInstance().saveChannelRequest(activity, uriILil.toString());
        } else {
            LogUtil.INSTANCE.e("getDynamicLink: no link found");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startGetDeepLinks$lambda$4(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        LogUtil.INSTANCE.i("getDynamicLink:onFailure", e.getMessage());
    }

    @VisibleForTesting
    @NotNull
    public final Uri buildDeepLink(@NotNull final Uri deepLink, final int minVersion) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        ILil dynamicLinks = FirebaseDynamicLinksKt.getDynamicLinks(Firebase.INSTANCE);
        final String str = MainConstant.DYNAMIC_LINKS_URI_PREFIX;
        Uri uriIL1Iii = FirebaseDynamicLinksKt.dynamicLink(dynamicLinks, new Function1() { // from class: ilI丨L丨I.I丨L
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DynamicLinkUtil.buildDeepLink$lambda$1(str, deepLink, minVersion, (IL1Iii.I1I) obj);
            }
        }).IL1Iii();
        Intrinsics.checkNotNullExpressionValue(uriIL1Iii, "getUri(...)");
        return uriIL1Iii;
    }

    public final void creatDeepLink() {
        Uri uri = Uri.parse(MainConstant.DYNAMIC_LINKS_URI_PREFIX);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        buildDeepLink(uri, 0);
    }

    public final void startGetDeepLinks(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            Task taskILil = FirebaseDynamicLinksKt.getDynamicLinks(Firebase.INSTANCE).ILil(activity.getIntent());
            final Function1 function1 = new Function1() { // from class: ilI丨L丨I.l丨Li1LL
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DynamicLinkUtil.startGetDeepLinks$lambda$2(activity, (p166lilI1.IL1Iii) obj);
                }
            };
            Intrinsics.checkNotNull(taskILil.addOnSuccessListener(activity, new OnSuccessListener() { // from class: ilI丨L丨I.iI丨LLL1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            }).addOnFailureListener(activity, new OnFailureListener() { // from class: ilI丨L丨I.I丨iL
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    DynamicLinkUtil.startGetDeepLinks$lambda$4(exc);
                }
            }));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private DynamicLinkUtil() {
    }
}
