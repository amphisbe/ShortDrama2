package p235i;

import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;
import p235i.C3798ILl;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public abstract class I11li1 {
    public abstract List I1I();

    public abstract ClientInfo ILil();

    public abstract String Ilil();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public abstract Integer mo16274IL();

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public abstract long mo16275IiL();

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public abstract long mo16276iILLL1();

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract QosTier mo16277lLi1LL();

    public static abstract class IL1Iii {
        public abstract IL1Iii I1I(List list);

        public abstract I11li1 IL1Iii();

        public abstract IL1Iii ILil(ClientInfo clientInfo);

        public abstract IL1Iii Ilil(String str);

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public abstract IL1Iii mo16278IL(Integer num);

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public abstract IL1Iii mo16279IiL(long j);

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public abstract IL1Iii mo16281iILLL1(long j);

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public abstract IL1Iii mo16282lLi1LL(QosTier qosTier);

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public IL1Iii m16280L11I(int i) {
            return mo16278IL(Integer.valueOf(i));
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public IL1Iii m16283il(String str) {
            return Ilil(str);
        }
    }

    public static IL1Iii IL1Iii() {
        return new C3798ILl.ILil();
    }
}
