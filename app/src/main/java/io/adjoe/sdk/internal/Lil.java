package io.adjoe.sdk.internal;

import android.content.Context;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeInitialisationListener;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.internal.b1;
import kotlin.jvm.internal.Intrinsics;
import p034Il.IIiI;
import p034Il.iIlL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public final class Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final Lil f30588IL1Iii = new Lil();

    public static /* synthetic */ void IL1Iii(Context context, String str, PlaytimeOptions playtimeOptions, PlaytimeInitialisationListener playtimeInitialisationListener, int i) {
        Lil lil = f30588IL1Iii;
        if ((i & 4) != 0) {
            playtimeOptions = new PlaytimeOptions();
        }
        PlaytimeOptions playtimeOptions2 = playtimeOptions;
        if ((i & 8) != 0) {
            playtimeInitialisationListener = null;
        }
        lil.ILil(context, str, playtimeOptions2, playtimeInitialisationListener, false);
    }

    public final void ILil(Context context, String sdkHash, PlaytimeOptions playtimeOptions, PlaytimeInitialisationListener playtimeInitialisationListener, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sdkHash, "sdkHash");
        p139il1Li.IL1Iii iL1Iii = p139il1Li.IL1Iii.f30775IL1Iii;
        if (iL1Iii.m11082lLi1LL()) {
            iIlL1.ILil("Already initializing.");
            return;
        }
        if (sdkHash.length() == 0) {
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(new PlaytimeException("sdk hash is empty"));
                return;
            }
            return;
        }
        b1.b bVar = b1.b.a;
        iILLL1.I1I();
        C3402ILl.ILil(context);
        iIlL1.IL1Iii(context);
        IIiI.IL1Iii(context, context.getPackageName());
        if (IIiI.ILil()) {
            if (playtimeInitialisationListener != null) {
                iL1Iii.ILil(playtimeInitialisationListener);
            }
            new LlLLL(context, C3402ILl.m10855lLi1LL(), z).m10876iILLL1(sdkHash, playtimeOptions);
        } else {
            iIlL1.ILil("Init() Method should only run on the main process");
            iILLL1.IL1Iii();
            if (playtimeInitialisationListener != null) {
                playtimeInitialisationListener.onInitialisationError(new PlaytimeException("init() method should only run on the main process. Please check documentation on adding processName to Adjoe.Options."));
            }
        }
    }
}
