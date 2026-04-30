package p139il1Li;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import io.adjoe.core.net.e0;
import io.adjoe.sdk.internal.C3402ILl;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i丨l1Li.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class C3510ill implements InterfaceC3512il {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30845I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final li11 f30846IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30847ILil;

    @Override // p139il1Li.InterfaceC3512il
    public final C3510ill a() {
        return this;
    }

    public C3510ill(li11 sentryDataProvider, String sentryLogLevel, String platform) {
        Intrinsics.checkNotNullParameter(sentryDataProvider, "sentryDataProvider");
        Intrinsics.checkNotNullParameter(sentryLogLevel, "sentryLogLevel");
        Intrinsics.checkNotNullParameter(platform, "platform");
        this.f30846IL1Iii = sentryDataProvider;
        this.f30847ILil = sentryLogLevel;
        this.f30845I1I = platform;
    }

    @Override // p139il1Li.InterfaceC3512il
    public final void I1I(String tag, String message, Throwable t) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(t, "t");
        ILil(tag, message, t, e0.b);
    }

    @Override // p139il1Li.InterfaceC3512il
    public final InterfaceC3512il IL1Iii(llL1ii loggerFields) {
        Intrinsics.checkNotNullParameter(loggerFields, "loggerFields");
        return new iIilII1(this, loggerFields);
    }

    @Override // p139il1Li.InterfaceC3512il
    public final void ILil(String tag, String message, Throwable th, e0 severity) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        m11100IL(tag, message, th, severity, null);
    }

    public final li11 Ilil() {
        return this.f30846IL1Iii;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m11100IL(String tag, String message, Throwable th, e0 severity, Map map) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(severity, "severity");
        if (m11101lLi1LL()) {
            if (map != null) {
                map.put(ViewHierarchyConstants.TAG_KEY, tag);
            }
            LlLiLL llLiLL = new LlLiLL(this.f30846IL1Iii, severity, new iILilI(message), th, this.f30845I1I);
            if (map == null || (mapEmptyMap = MapsKt.toMap(map)) == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            C3402ILl.f30577IL1Iii.m10856IL().iIi1(llLiLL.IL1Iii(mapEmptyMap));
        }
    }

    @Override // p139il1Li.InterfaceC3512il
    public final void a(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        ILil(tag, message, null, e0.b);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final boolean m11101lLi1LL() {
        String str = this.f30847ILil;
        return !(str == null || str.length() == 0);
    }
}
