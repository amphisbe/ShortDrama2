package IlILI;

import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.MediaClock;

/* JADX INFO: renamed from: IlILI.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lIiI extends BaseRenderer {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public long f553IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final C1195il f554L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean f555LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final com.google.android.exoplayer2.transformer.IL1Iii f556ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final C1194ILl f557;

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStarted() {
        this.f555LlIl = true;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public final void onStopped() {
        this.f555LlIl = false;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    public final MediaClock getMediaClock() {
        return this.f557;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public final void onEnabled(boolean z, boolean z2) {
        this.f556ill.Ilil();
        this.f557.IL1Iii(getTrackType(), 0L);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    public void onStreamChanged(Format[] formatArr, long j, long j2) {
        this.f553IIiI = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (r0.m5389iILLL1(r3) != false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // com.google.android.exoplayer2.RendererCapabilities
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int supportsFormat(com.google.android.exoplayer2.Format r3) {
        /*
            r2 = this;
            java.lang.String r3 = r3.sampleMimeType
            int r0 = com.google.android.exoplayer2.util.MimeTypes.getTrackType(r3)
            int r1 = r2.getTrackType()
            if (r0 == r1) goto L12
            r3 = 0
            int r3 = com.google.android.exoplayer2.iI1L1Ll.IL1Iii(r3)
            return r3
        L12:
            boolean r0 = com.google.android.exoplayer2.util.MimeTypes.isAudio(r3)
            if (r0 == 0) goto L27
            com.google.android.exoplayer2.transformer.IL1Iii r0 = r2.f556ill
            IlILI.丨il r1 = r2.f554L11
            java.lang.String r1 = r1.f21754Ilil
            if (r1 != 0) goto L21
            r1 = r3
        L21:
            boolean r0 = r0.m5389iILLL1(r1)
            if (r0 != 0) goto L3d
        L27:
            boolean r0 = com.google.android.exoplayer2.util.MimeTypes.isVideo(r3)
            if (r0 == 0) goto L43
            com.google.android.exoplayer2.transformer.IL1Iii r0 = r2.f556ill
            IlILI.丨il r1 = r2.f554L11
            java.lang.String r1 = r1.f579lLi1LL
            if (r1 != 0) goto L36
            goto L37
        L36:
            r3 = r1
        L37:
            boolean r3 = r0.m5389iILLL1(r3)
            if (r3 == 0) goto L43
        L3d:
            r3 = 4
            int r3 = com.google.android.exoplayer2.iI1L1Ll.IL1Iii(r3)
            return r3
        L43:
            r3 = 1
            int r3 = com.google.android.exoplayer2.iI1L1Ll.IL1Iii(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: IlILI.lIiI.supportsFormat(com.google.android.exoplayer2.Format):int");
    }

    public lIiI(int i, com.google.android.exoplayer2.transformer.IL1Iii iL1Iii, C1194ILl c1194ILl, C1195il c1195il) {
        super(i);
        this.f556ill = iL1Iii;
        this.f557 = c1194ILl;
        this.f554L11 = c1195il;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public final boolean isReady() {
        return isSourceReady();
    }
}
