package p142iLl;

import com.google.android.exoplayer2.source.rtsp.RtpPacket;
import java.util.Comparator;
import java.util.TreeSet;
import p142iLl.lLi1LL;

/* JADX INFO: renamed from: i丨丨Ll.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f30895I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final TreeSet f30896IL1Iii = new TreeSet(new Comparator() { // from class: i丨丨Ll.I丨L
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return lLi1LL.I1I(((lLi1LL.IL1Iii) obj).f30898IL1Iii.sequenceNumber, ((lLi1LL.IL1Iii) obj2).f30898IL1Iii.sequenceNumber);
        }
    });

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public int f30897ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f16642IL;

    public final synchronized void ILil(IL1Iii iL1Iii) {
        this.f30897ILil = iL1Iii.f30898IL1Iii.sequenceNumber;
        this.f30896IL1Iii.add(iL1Iii);
    }

    public synchronized boolean Ilil(RtpPacket rtpPacket, long j) {
        if (this.f30896IL1Iii.size() >= 5000) {
            throw new IllegalStateException("Queue size limit of 5000 reached.");
        }
        int i = rtpPacket.sequenceNumber;
        if (!this.f16642IL) {
            m11148IiL();
            this.f30895I1I = m11147iILLL1(i);
            this.f16642IL = true;
            ILil(new IL1Iii(rtpPacket, j));
            return true;
        }
        if (Math.abs(I1I(i, m11146IL(this.f30897ILil))) < 1000) {
            if (I1I(i, this.f30895I1I) <= 0) {
                return false;
            }
            ILil(new IL1Iii(rtpPacket, j));
            return true;
        }
        this.f30895I1I = m11147iILLL1(i);
        this.f30896IL1Iii.clear();
        ILil(new IL1Iii(rtpPacket, j));
        return true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized void m11148IiL() {
        this.f30896IL1Iii.clear();
        this.f16642IL = false;
        this.f30895I1I = -1;
        this.f30897ILil = -1;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized RtpPacket m11149lLi1LL(long j) {
        if (this.f30896IL1Iii.isEmpty()) {
            return null;
        }
        IL1Iii iL1Iii = (IL1Iii) this.f30896IL1Iii.first();
        int i = iL1Iii.f30898IL1Iii.sequenceNumber;
        if (i != m11146IL(this.f30895I1I) && j < iL1Iii.f30899ILil) {
            return null;
        }
        this.f30896IL1Iii.pollFirst();
        this.f30895I1I = i;
        return iL1Iii.f30898IL1Iii;
    }

    /* JADX INFO: renamed from: i丨丨Ll.l丨Li1LL$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final RtpPacket f30898IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final long f30899ILil;

        public IL1Iii(RtpPacket rtpPacket, long j) {
            this.f30898IL1Iii = rtpPacket;
            this.f30899ILil = j;
        }
    }

    public static int I1I(int i, int i2) {
        int iMin;
        int i3 = i - i2;
        return (Math.abs(i3) <= 1000 || (iMin = (Math.min(i, i2) - Math.max(i, i2)) + 65535) >= 1000) ? i3 : i < i2 ? iMin : -iMin;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static int m11146IL(int i) {
        return (i + 1) % 65535;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static int m11147iILLL1(int i) {
        if (i == 0) {
            return 65534;
        }
        return (i - 1) % 65535;
    }

    public lLi1LL() {
        m11148IiL();
    }
}
