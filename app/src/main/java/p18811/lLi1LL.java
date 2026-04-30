package p18811;

/* JADX INFO: renamed from: 丨11.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class lLi1LL implements Comparable {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public long f19171L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public long f19172LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public long f19173ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public long f19174;

    public long IL1Iii() {
        return this.f19174 - this.f19173ill;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long jIL1Iii = IL1Iii();
        long jIL1Iii2 = ((lLi1LL) obj).IL1Iii();
        if (jIL1Iii < jIL1Iii2) {
            return -1;
        }
        return jIL1Iii == jIL1Iii2 ? 0 : 1;
    }
}
