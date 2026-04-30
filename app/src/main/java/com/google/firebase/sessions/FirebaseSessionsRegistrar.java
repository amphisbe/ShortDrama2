package com.google.firebase.sessions;

import I1LilL.I1I;
import I1LilL.L11I;
import I1LilL.LL1IL;
import I1LilL.iIi1;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.lLi1LL;
import com.google.firebase.sessions.settings.SessionsSettings;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import p104iLiliI.IiL;
import p123iliiL.InterfaceC3397il;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LI1LilL/I1I;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String LIBRARY_NAME = "fire-sessions";

    @NotNull
    private static final LL1IL backgroundDispatcher;

    @NotNull
    private static final LL1IL blockingDispatcher;

    @NotNull
    private static final LL1IL firebaseApp;

    @NotNull
    private static final LL1IL firebaseInstallationsApi;

    @NotNull
    private static final LL1IL sessionLifecycleServiceBinder;

    @NotNull
    private static final LL1IL sessionsSettings;

    @NotNull
    private static final LL1IL transportFactory;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\"\u0010\n\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\r0\r0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\"\u0010\u0010\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u000f0\u000f0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00110\u00110\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\"\u0010\u0014\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00130\u00130\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\"\u0010\u0016\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00150\u00150\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$Companion;", "", "<init>", "()V", "", "LIBRARY_NAME", "Ljava/lang/String;", "LI1LilL/LL1IL;", "Lkotlinx/coroutines/CoroutineDispatcher;", "kotlin.jvm.PlatformType", "backgroundDispatcher", "LI1LilL/LL1IL;", "blockingDispatcher", "Lcom/google/firebase/l丨Li1LL;", "firebaseApp", "LiLiliI丨/I丨iL;", "firebaseInstallationsApi", "Lcom/google/firebase/sessions/SessionLifecycleServiceBinder;", "sessionLifecycleServiceBinder", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "sessionsSettings", "Lil丨iiL丨/丨il;", "transportFactory", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        LL1IL ll1ilILil = LL1IL.ILil(lLi1LL.class);
        Intrinsics.checkNotNullExpressionValue(ll1ilILil, "unqualified(FirebaseApp::class.java)");
        firebaseApp = ll1ilILil;
        LL1IL ll1ilILil2 = LL1IL.ILil(IiL.class);
        Intrinsics.checkNotNullExpressionValue(ll1ilILil2, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = ll1ilILil2;
        LL1IL ll1ilIL1Iii = LL1IL.IL1Iii(p062Lii1ii.IL1Iii.class, CoroutineDispatcher.class);
        Intrinsics.checkNotNullExpressionValue(ll1ilIL1Iii, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = ll1ilIL1Iii;
        LL1IL ll1ilIL1Iii2 = LL1IL.IL1Iii(p062Lii1ii.ILil.class, CoroutineDispatcher.class);
        Intrinsics.checkNotNullExpressionValue(ll1ilIL1Iii2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = ll1ilIL1Iii2;
        LL1IL ll1ilILil3 = LL1IL.ILil(InterfaceC3397il.class);
        Intrinsics.checkNotNullExpressionValue(ll1ilILil3, "unqualified(TransportFactory::class.java)");
        transportFactory = ll1ilILil3;
        LL1IL ll1ilILil4 = LL1IL.ILil(SessionsSettings.class);
        Intrinsics.checkNotNullExpressionValue(ll1ilILil4, "unqualified(SessionsSettings::class.java)");
        sessionsSettings = ll1ilILil4;
        LL1IL ll1ilILil5 = LL1IL.ILil(SessionLifecycleServiceBinder.class);
        Intrinsics.checkNotNullExpressionValue(ll1ilILil5, "unqualified(SessionLifec…erviceBinder::class.java)");
        sessionLifecycleServiceBinder = ll1ilILil5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseSessions getComponents$lambda$0(I1LilL.lLi1LL lli1ll) {
        Object objI1I = lli1ll.I1I(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objI1I, "container[firebaseApp]");
        Object objI1I2 = lli1ll.I1I(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objI1I2, "container[sessionsSettings]");
        Object objI1I3 = lli1ll.I1I(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objI1I3, "container[backgroundDispatcher]");
        Object objI1I4 = lli1ll.I1I(sessionLifecycleServiceBinder);
        Intrinsics.checkNotNullExpressionValue(objI1I4, "container[sessionLifecycleServiceBinder]");
        return new FirebaseSessions((lLi1LL) objI1I, (SessionsSettings) objI1I2, (CoroutineContext) objI1I3, (SessionLifecycleServiceBinder) objI1I4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionGenerator getComponents$lambda$1(I1LilL.lLi1LL lli1ll) {
        return new SessionGenerator(WallClock.INSTANCE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionFirelogPublisher getComponents$lambda$2(I1LilL.lLi1LL lli1ll) {
        Object objI1I = lli1ll.I1I(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objI1I, "container[firebaseApp]");
        Object objI1I2 = lli1ll.I1I(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objI1I2, "container[firebaseInstallationsApi]");
        Object objI1I3 = lli1ll.I1I(sessionsSettings);
        Intrinsics.checkNotNullExpressionValue(objI1I3, "container[sessionsSettings]");
        Ilii.I1I i1iMo152IiL = lli1ll.mo152IiL(transportFactory);
        Intrinsics.checkNotNullExpressionValue(i1iMo152IiL, "container.getProvider(transportFactory)");
        EventGDTLogger eventGDTLogger = new EventGDTLogger(i1iMo152IiL);
        Object objI1I4 = lli1ll.I1I(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objI1I4, "container[backgroundDispatcher]");
        return new SessionFirelogPublisherImpl((lLi1LL) objI1I, (IiL) objI1I2, (SessionsSettings) objI1I3, eventGDTLogger, (CoroutineContext) objI1I4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionsSettings getComponents$lambda$3(I1LilL.lLi1LL lli1ll) {
        Object objI1I = lli1ll.I1I(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objI1I, "container[firebaseApp]");
        Object objI1I2 = lli1ll.I1I(blockingDispatcher);
        Intrinsics.checkNotNullExpressionValue(objI1I2, "container[blockingDispatcher]");
        Object objI1I3 = lli1ll.I1I(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objI1I3, "container[backgroundDispatcher]");
        Object objI1I4 = lli1ll.I1I(firebaseInstallationsApi);
        Intrinsics.checkNotNullExpressionValue(objI1I4, "container[firebaseInstallationsApi]");
        return new SessionsSettings((lLi1LL) objI1I, (CoroutineContext) objI1I2, (CoroutineContext) objI1I3, (IiL) objI1I4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionDatastore getComponents$lambda$4(I1LilL.lLi1LL lli1ll) {
        Context contextM6751Ll1 = ((lLi1LL) lli1ll.I1I(firebaseApp)).m6751Ll1();
        Intrinsics.checkNotNullExpressionValue(contextM6751Ll1, "container[firebaseApp].applicationContext");
        Object objI1I = lli1ll.I1I(backgroundDispatcher);
        Intrinsics.checkNotNullExpressionValue(objI1I, "container[backgroundDispatcher]");
        return new SessionDatastoreImpl(contextM6751Ll1, (CoroutineContext) objI1I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionLifecycleServiceBinder getComponents$lambda$5(I1LilL.lLi1LL lli1ll) {
        Object objI1I = lli1ll.I1I(firebaseApp);
        Intrinsics.checkNotNullExpressionValue(objI1I, "container[firebaseApp]");
        return new SessionLifecycleServiceBinderImpl((lLi1LL) objI1I);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<I1LilL.I1I> getComponents() {
        I1I.ILil iLilM143IiL = I1LilL.I1I.Ilil(FirebaseSessions.class).m143IiL(LIBRARY_NAME);
        LL1IL ll1il = firebaseApp;
        I1I.ILil ILil2 = iLilM143IiL.ILil(iIi1.ILL(ll1il));
        LL1IL ll1il2 = sessionsSettings;
        I1I.ILil ILil3 = ILil2.ILil(iIi1.ILL(ll1il2));
        LL1IL ll1il3 = backgroundDispatcher;
        I1LilL.I1I i1iM142IL = ILil3.ILil(iIi1.ILL(ll1il3)).ILil(iIi1.ILL(sessionLifecycleServiceBinder)).m146lLi1LL(new L11I() { // from class: com.google.firebase.sessions.I丨L
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(lli1ll);
            }
        }).Ilil().m142IL();
        I1LilL.I1I i1iM142IL2 = I1LilL.I1I.Ilil(SessionGenerator.class).m143IiL("session-generator").m146lLi1LL(new L11I() { // from class: com.google.firebase.sessions.l丨Li1LL
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(lli1ll);
            }
        }).m142IL();
        I1I.ILil ILil4 = I1LilL.I1I.Ilil(SessionFirelogPublisher.class).m143IiL("session-publisher").ILil(iIi1.ILL(ll1il));
        LL1IL ll1il4 = firebaseInstallationsApi;
        return CollectionsKt.listOf((Object[]) new I1LilL.I1I[]{i1iM142IL, i1iM142IL2, ILil4.ILil(iIi1.ILL(ll1il4)).ILil(iIi1.ILL(ll1il2)).ILil(iIi1.m171lIiI(transportFactory)).ILil(iIi1.ILL(ll1il3)).m146lLi1LL(new L11I() { // from class: com.google.firebase.sessions.iI丨LLL1
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return FirebaseSessionsRegistrar.getComponents$lambda$2(lli1ll);
            }
        }).m142IL(), I1LilL.I1I.Ilil(SessionsSettings.class).m143IiL("sessions-settings").ILil(iIi1.ILL(ll1il)).ILil(iIi1.ILL(blockingDispatcher)).ILil(iIi1.ILL(ll1il3)).ILil(iIi1.ILL(ll1il4)).m146lLi1LL(new L11I() { // from class: com.google.firebase.sessions.I丨iL
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return FirebaseSessionsRegistrar.getComponents$lambda$3(lli1ll);
            }
        }).m142IL(), I1LilL.I1I.Ilil(SessionDatastore.class).m143IiL("sessions-datastore").ILil(iIi1.ILL(ll1il)).ILil(iIi1.ILL(ll1il3)).m146lLi1LL(new L11I() { // from class: com.google.firebase.sessions.L丨1丨1丨I
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return FirebaseSessionsRegistrar.getComponents$lambda$4(lli1ll);
            }
        }).m142IL(), I1LilL.I1I.Ilil(SessionLifecycleServiceBinder.class).m143IiL("sessions-service-binder").ILil(iIi1.ILL(ll1il)).m146lLi1LL(new L11I() { // from class: com.google.firebase.sessions.丨il
            @Override // I1LilL.L11I
            public final Object create(I1LilL.lLi1LL lli1ll) {
                return FirebaseSessionsRegistrar.getComponents$lambda$5(lli1ll);
            }
        }).m142IL(), p163li.L11I.ILil(LIBRARY_NAME, "2.0.7")});
    }
}
