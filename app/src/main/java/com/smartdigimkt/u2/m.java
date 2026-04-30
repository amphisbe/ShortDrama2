package com.smartdigimkt.u2;

import com.smartdigimkt.expressad.video.module.AnythinkContainerView;
import com.smartdigimkt.expressad.video.module.AnythinkVideoView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class m extends o {
    public static final long D0 = 3000;
    private int A0;
    private int B0;
    private final com.smartdigimkt.h7.b C0;
    private AnythinkVideoView u0;
    private AnythinkContainerView v0;
    private int w0;
    private final com.smartdigimkt.h7.a x0;
    private boolean y0;
    private boolean z0;

    public class a implements com.smartdigimkt.h7.b {
        @Override // com.smartdigimkt.h7.b
        public boolean a() {
            return true;
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.v0.showVideoClickView(-1);
            m.this.u0.soundOperate(0, 2);
        }
    }

    public m(AnythinkVideoView anythinkVideoView, AnythinkContainerView anythinkContainerView, com.smartdigimkt.x.d dVar, com.smartdigimkt.d3.c cVar, com.smartdigimkt.c3.c cVar2, String str, String str2, int i, int i2, com.smartdigimkt.t2.a aVar, int i3, boolean z, int i4) {
        super(dVar, cVar, cVar2, str, str2, aVar, i3, z);
        this.x0 = com.smartdigimkt.h7.e.c();
        this.y0 = false;
        this.z0 = false;
        this.A0 = 1;
        this.C0 = new a();
        this.u0 = anythinkVideoView;
        this.v0 = anythinkContainerView;
        this.B0 = i;
        this.w0 = i2;
        this.A0 = i4;
        if (anythinkVideoView != null) {
            this.y0 = anythinkVideoView.getVideoSkipTime() == 0;
        }
        if (anythinkVideoView == null || anythinkContainerView == null) {
            this.W = false;
        }
    }

    private void n() {
        this.x0.a(this.C0);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void o() {
        /*
            r4 = this;
            com.smartdigimkt.x.d r0 = r4.X
            if (r0 == 0) goto L70
            int r0 = r0.t0()
            r1 = 5
            if (r0 != r1) goto L70
            com.smartdigimkt.expressad.video.module.AnythinkVideoView r0 = r4.u0
            if (r0 == 0) goto L5c
            java.util.List<com.smartdigimkt.x.d> r0 = r0.mCampOrderViewData
            if (r0 == 0) goto L5c
            r0 = 0
            r1 = r0
        L15:
            com.smartdigimkt.expressad.video.module.AnythinkVideoView r2 = r4.u0
            java.util.List<com.smartdigimkt.x.d> r2 = r2.mCampOrderViewData
            int r2 = r2.size()
            if (r1 >= r2) goto L45
            com.smartdigimkt.expressad.video.module.AnythinkVideoView r2 = r4.u0
            java.util.List<com.smartdigimkt.x.d> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            if (r2 == 0) goto L42
            com.smartdigimkt.expressad.video.module.AnythinkVideoView r2 = r4.u0
            java.util.List<com.smartdigimkt.x.d> r2 = r2.mCampOrderViewData
            java.lang.Object r2 = r2.get(r1)
            com.smartdigimkt.x.d r2 = (com.smartdigimkt.x.d) r2
            java.lang.String r2 = r2.j()
            com.smartdigimkt.x.d r3 = r4.X
            java.lang.String r3 = r3.j()
            if (r2 != r3) goto L42
            int r0 = r1 + (-1)
            goto L45
        L42:
            int r1 = r1 + 1
            goto L15
        L45:
            if (r0 < 0) goto L5c
            com.smartdigimkt.expressad.video.module.AnythinkVideoView r1 = r4.u0
            java.util.List<com.smartdigimkt.x.d> r1 = r1.mCampOrderViewData
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L5c
            com.smartdigimkt.expressad.video.module.AnythinkVideoView r1 = r4.u0
            java.util.List<com.smartdigimkt.x.d> r1 = r1.mCampOrderViewData
            java.lang.Object r0 = r1.get(r0)
            com.smartdigimkt.x.d r0 = (com.smartdigimkt.x.d) r0
            goto L5d
        L5c:
            r0 = 0
        L5d:
            if (r0 == 0) goto L70
            com.smartdigimkt.expressad.video.module.AnythinkVideoView r1 = r4.u0
            if (r1 == 0) goto L66
            r1.setCampaign(r0)
        L66:
            com.smartdigimkt.expressad.video.module.AnythinkContainerView r1 = r4.v0
            if (r1 == 0) goto L6d
            r1.setCampaign(r0)
        L6d:
            r4.a(r0)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u2.m.o():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015e  */
    @Override // com.smartdigimkt.u2.o, com.smartdigimkt.u2.k, com.smartdigimkt.u2.f, com.smartdigimkt.t2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r8, java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 650
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.u2.m.a(int, java.lang.Object):void");
    }

    private void p() {
        n();
        this.x0.a(this.C0, 3000L);
    }

    private void a(int i, int i2) {
        com.smartdigimkt.x.d dVar;
        if (this.y0 || this.u0 == null || (dVar = this.X) == null) {
            return;
        }
        int i3 = this.w0;
        int i4 = (i3 < 0 || i < i3) ? 1 : 2;
        if (i4 != 2 && (dVar.o2() != 0 ? i > this.X.o2() : this.u0.mCurrPlayNum > 1)) {
            i4 = 2;
        }
        if (i4 != 2 && this.u0.mCurrPlayNum > 1 && i == i2) {
            i4 = 2;
        }
        if (i4 == 2) {
            this.u0.closeVideoOperate(0, i4);
            this.y0 = true;
        }
    }
}
