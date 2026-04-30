package com.google.firebase.installations.local;

import com.google.firebase.installations.local.IL1Iii;
import com.google.firebase.installations.local.PersistedInstallation;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static ILil f27157IL1Iii = IL1Iii().IL1Iii();

    public static abstract class IL1Iii {
        public abstract IL1Iii I1I(long j);

        public abstract ILil IL1Iii();

        public abstract IL1Iii ILil(String str);

        public abstract IL1Iii Ilil(String str);

        /* JADX INFO: renamed from: I丨L */
        public abstract IL1Iii mo6718IL(String str);

        /* JADX INFO: renamed from: I丨iL */
        public abstract IL1Iii mo6719IiL(long j);

        /* JADX INFO: renamed from: iI丨LLL1 */
        public abstract IL1Iii mo6720iILLL1(PersistedInstallation.RegistrationStatus registrationStatus);

        /* JADX INFO: renamed from: l丨Li1LL */
        public abstract IL1Iii mo6721lLi1LL(String str);
    }

    public abstract long I1I();

    public abstract String ILil();

    /* JADX INFO: renamed from: IL丨丨l */
    public abstract IL1Iii mo6713ILl();

    public abstract String Ilil();

    /* JADX INFO: renamed from: I丨L */
    public abstract String mo6714IL();

    /* JADX INFO: renamed from: I丨iL */
    public abstract long mo6715IiL();

    /* JADX INFO: renamed from: iI丨LLL1 */
    public abstract PersistedInstallation.RegistrationStatus mo6716iILLL1();

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract String mo6717lLi1LL();

    public static IL1Iii IL1Iii() {
        return new IL1Iii.ILil().mo6719IiL(0L).mo6720iILLL1(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION).I1I(0L);
    }

    public boolean ILL() {
        if (mo6716iILLL1() == PersistedInstallation.RegistrationStatus.REGISTERED) {
            return true;
        }
        return false;
    }

    public ILil Lil(String str, long j, long j2) {
        return mo6713ILl().ILil(str).I1I(j).mo6719IiL(j2).IL1Iii();
    }

    public ILil LlLI1() {
        return mo6713ILl().ILil(null).IL1Iii();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m6722Ll1() {
        if (mo6716iILLL1() == PersistedInstallation.RegistrationStatus.UNREGISTERED) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m6723L11I() {
        if (mo6716iILLL1() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR) {
            return true;
        }
        return false;
    }

    public ILil iIi1(String str, String str2, long j, String str3, long j2) {
        return mo6713ILl().mo6718IL(str).mo6720iILLL1(PersistedInstallation.RegistrationStatus.REGISTERED).ILil(str3).mo6721lLi1LL(str2).I1I(j2).mo6719IiL(j).IL1Iii();
    }

    public ILil iIlLiL(String str) {
        return mo6713ILl().mo6718IL(str).mo6720iILLL1(PersistedInstallation.RegistrationStatus.UNREGISTERED).IL1Iii();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m6724lIiI() {
        if (mo6716iILLL1() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public ILil m6725lIlii() {
        return mo6713ILl().mo6720iILLL1(PersistedInstallation.RegistrationStatus.NOT_GENERATED).IL1Iii();
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public ILil m6726llL1ii(String str) {
        return mo6713ILl().Ilil(str).mo6720iILLL1(PersistedInstallation.RegistrationStatus.REGISTER_ERROR).IL1Iii();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m6727il() {
        if (mo6716iILLL1() != PersistedInstallation.RegistrationStatus.NOT_GENERATED && mo6716iILLL1() != PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
            return false;
        }
        return true;
    }
}
