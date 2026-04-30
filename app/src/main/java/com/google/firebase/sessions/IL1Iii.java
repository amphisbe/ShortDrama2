package com.google.firebase.sessions;

import com.smartdigimkt.f3.b;
import ii.InterfaceC3374ILl;
import ii.lIiI;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IL1Iii implements lIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final lIiI f27223IL1Iii = new IL1Iii();

    public static final class I1I implements LiiLI.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final I1I f27225IL1Iii = new I1I();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final LiiLI.I1I f27226ILil = LiiLI.I1I.m2354IL("performance");

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final LiiLI.I1I f27224I1I = LiiLI.I1I.m2354IL("crashlytics");

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final LiiLI.I1I f7593IL = LiiLI.I1I.m2354IL("sessionSamplingRate");

        @Override // LiiLI.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(DataCollectionStatus dataCollectionStatus, LiiLI.lLi1LL lli1ll) throws IOException {
            lli1ll.IL1Iii(f27226ILil, dataCollectionStatus.getPerformance());
            lli1ll.IL1Iii(f27224I1I, dataCollectionStatus.getCrashlytics());
            lli1ll.ILil(f7593IL, dataCollectionStatus.getSessionSamplingRate());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static final class C0465IL1Iii implements LiiLI.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final C0465IL1Iii f27228IL1Iii = new C0465IL1Iii();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final LiiLI.I1I f27229ILil = LiiLI.I1I.m2354IL("packageName");

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final LiiLI.I1I f27227I1I = LiiLI.I1I.m2354IL("versionName");

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final LiiLI.I1I f7594IL = LiiLI.I1I.m2354IL("appBuildVersion");

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final LiiLI.I1I f27230Ilil = LiiLI.I1I.m2354IL("deviceManufacturer");

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final LiiLI.I1I f7596lLi1LL = LiiLI.I1I.m2354IL("currentProcessDetails");

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static final LiiLI.I1I f7595iILLL1 = LiiLI.I1I.m2354IL("appProcessDetails");

        @Override // LiiLI.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(AndroidApplicationInfo androidApplicationInfo, LiiLI.lLi1LL lli1ll) throws IOException {
            lli1ll.IL1Iii(f27229ILil, androidApplicationInfo.getPackageName());
            lli1ll.IL1Iii(f27227I1I, androidApplicationInfo.getVersionName());
            lli1ll.IL1Iii(f7594IL, androidApplicationInfo.getAppBuildVersion());
            lli1ll.IL1Iii(f27230Ilil, androidApplicationInfo.getDeviceManufacturer());
            lli1ll.IL1Iii(f7596lLi1LL, androidApplicationInfo.getCurrentProcessDetails());
            lli1ll.IL1Iii(f7595iILLL1, androidApplicationInfo.getAppProcessDetails());
        }
    }

    public static final class ILil implements LiiLI.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final ILil f27232IL1Iii = new ILil();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final LiiLI.I1I f27233ILil = LiiLI.I1I.m2354IL(b.u);

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final LiiLI.I1I f27231I1I = LiiLI.I1I.m2354IL("deviceModel");

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final LiiLI.I1I f7597IL = LiiLI.I1I.m2354IL("sessionSdkVersion");

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final LiiLI.I1I f27234Ilil = LiiLI.I1I.m2354IL("osVersion");

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final LiiLI.I1I f7599lLi1LL = LiiLI.I1I.m2354IL("logEnvironment");

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static final LiiLI.I1I f7598iILLL1 = LiiLI.I1I.m2354IL("androidAppInfo");

        @Override // LiiLI.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(ApplicationInfo applicationInfo, LiiLI.lLi1LL lli1ll) throws IOException {
            lli1ll.IL1Iii(f27233ILil, applicationInfo.getAppId());
            lli1ll.IL1Iii(f27231I1I, applicationInfo.getDeviceModel());
            lli1ll.IL1Iii(f7597IL, applicationInfo.getSessionSdkVersion());
            lli1ll.IL1Iii(f27234Ilil, applicationInfo.getOsVersion());
            lli1ll.IL1Iii(f7599lLi1LL, applicationInfo.getLogEnvironment());
            lli1ll.IL1Iii(f7598iILLL1, applicationInfo.getAndroidAppInfo());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.IL1Iii$I丨L, reason: invalid class name */
    public static final class IL implements LiiLI.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final IL f27236IL1Iii = new IL();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final LiiLI.I1I f27237ILil = LiiLI.I1I.m2354IL("processName");

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final LiiLI.I1I f27235I1I = LiiLI.I1I.m2354IL(com.smartdigimkt.o1.b.B0);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final LiiLI.I1I f7600IL = LiiLI.I1I.m2354IL("importance");

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final LiiLI.I1I f27238Ilil = LiiLI.I1I.m2354IL("defaultProcess");

        @Override // LiiLI.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(ProcessDetails processDetails, LiiLI.lLi1LL lli1ll) throws IOException {
            lli1ll.IL1Iii(f27237ILil, processDetails.getProcessName());
            lli1ll.I1I(f27235I1I, processDetails.getPid());
            lli1ll.I1I(f7600IL, processDetails.getImportance());
            lli1ll.Ilil(f27238Ilil, processDetails.isDefaultProcess());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 implements LiiLI.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final iILLL1 f27240IL1Iii = new iILLL1();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final LiiLI.I1I f27241ILil = LiiLI.I1I.m2354IL("sessionId");

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final LiiLI.I1I f27239I1I = LiiLI.I1I.m2354IL("firstSessionId");

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final LiiLI.I1I f7601IL = LiiLI.I1I.m2354IL("sessionIndex");

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public static final LiiLI.I1I f27242Ilil = LiiLI.I1I.m2354IL("eventTimestampUs");

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public static final LiiLI.I1I f7604lLi1LL = LiiLI.I1I.m2354IL("dataCollectionStatus");

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public static final LiiLI.I1I f7603iILLL1 = LiiLI.I1I.m2354IL("firebaseInstallationId");

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public static final LiiLI.I1I f7602IiL = LiiLI.I1I.m2354IL("firebaseAuthenticationToken");

        @Override // LiiLI.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(SessionInfo sessionInfo, LiiLI.lLi1LL lli1ll) throws IOException {
            lli1ll.IL1Iii(f27241ILil, sessionInfo.getSessionId());
            lli1ll.IL1Iii(f27239I1I, sessionInfo.getFirstSessionId());
            lli1ll.I1I(f7601IL, sessionInfo.getSessionIndex());
            lli1ll.mo2357IL(f27242Ilil, sessionInfo.getEventTimestampUs());
            lli1ll.IL1Iii(f7604lLi1LL, sessionInfo.getDataCollectionStatus());
            lli1ll.IL1Iii(f7603iILLL1, sessionInfo.getFirebaseInstallationId());
            lli1ll.IL1Iii(f7602IiL, sessionInfo.getFirebaseAuthenticationToken());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.IL1Iii$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL implements LiiLI.IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final lLi1LL f27244IL1Iii = new lLi1LL();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final LiiLI.I1I f27245ILil = LiiLI.I1I.m2354IL("eventType");

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public static final LiiLI.I1I f27243I1I = LiiLI.I1I.m2354IL("sessionData");

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final LiiLI.I1I f7605IL = LiiLI.I1I.m2354IL("applicationInfo");

        @Override // LiiLI.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(SessionEvent sessionEvent, LiiLI.lLi1LL lli1ll) throws IOException {
            lli1ll.IL1Iii(f27245ILil, sessionEvent.getEventType());
            lli1ll.IL1Iii(f27243I1I, sessionEvent.getSessionData());
            lli1ll.IL1Iii(f7605IL, sessionEvent.getApplicationInfo());
        }
    }

    @Override // ii.lIiI
    public void IL1Iii(InterfaceC3374ILl interfaceC3374ILl) {
        interfaceC3374ILl.IL1Iii(SessionEvent.class, lLi1LL.f27244IL1Iii);
        interfaceC3374ILl.IL1Iii(SessionInfo.class, iILLL1.f27240IL1Iii);
        interfaceC3374ILl.IL1Iii(DataCollectionStatus.class, I1I.f27225IL1Iii);
        interfaceC3374ILl.IL1Iii(ApplicationInfo.class, ILil.f27232IL1Iii);
        interfaceC3374ILl.IL1Iii(AndroidApplicationInfo.class, C0465IL1Iii.f27228IL1Iii);
        interfaceC3374ILl.IL1Iii(ProcessDetails.class, IL.f27236IL1Iii);
    }
}
