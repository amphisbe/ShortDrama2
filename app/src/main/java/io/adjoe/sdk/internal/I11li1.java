package io.adjoe.sdk.internal;

import android.content.Context;
import io.adjoe.sdk.PlaytimeEvent;
import io.adjoe.sdk.PlaytimeEventListener;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034Il.iIlL1;
import p139il1Li.L111;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class I11li1 {

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static volatile I11li1 f30567Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final IL1Iii f15905IL = new IL1Iii(null);

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final LinkedHashMap f30568I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final llliI f30569IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public PlaytimeEventListener f30570ILil;

    public static final class IL1Iii {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ I11li1(llliI lllii, DefaultConstructorMarker defaultConstructorMarker) {
        this(lllii);
    }

    public I11li1(llliI lllii) {
        this.f30569IL1Iii = lllii;
        this.f30568I1I = new LinkedHashMap();
    }

    public final void I1I(PlaytimeEventListener playtimeEventListener) {
        this.f30570ILil = playtimeEventListener;
    }

    public final void ILil(Context context, p139il1Li.LL1IL event) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            llliI lllii = this.f30569IL1Iii;
            if (lllii != null) {
                lllii.m10920IiL(context, event);
            }
            if (!this.f30568I1I.containsKey(event.m11090IL()) || (str = (String) this.f30568I1I.get(event.m11090IL())) == null) {
                return;
            }
            Ilil(str);
        } catch (Exception e) {
            StringBuilder sbIL1Iii = L111.IL1Iii("unable to send ");
            sbIL1Iii.append(event.m11090IL());
            sbIL1Iii.append(" event");
            iIlL1.m1231il("EventManager", sbIL1Iii.toString(), e);
            StringBuilder sbIL1Iii2 = L111.IL1Iii("Unable to send event ");
            sbIL1Iii2.append(e.getMessage());
            iIlL1.ILil(sbIL1Iii2.toString());
        }
    }

    public final void Ilil(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        iIlL1.m1228L11I("EventManager", "sending " + eventName + " event to publisher");
        PlaytimeEventListener playtimeEventListener = this.f30570ILil;
        if (playtimeEventListener != null) {
            DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
            playtimeEventListener.onReceive(new PlaytimeEvent(eventName, System.currentTimeMillis()));
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m10840lLi1LL(String adjoeEvent, String publisherEvent) {
        Intrinsics.checkNotNullParameter(adjoeEvent, "adjoeEvent");
        Intrinsics.checkNotNullParameter(publisherEvent, "publisherEvent");
        this.f30568I1I.put(adjoeEvent, publisherEvent);
    }
}
