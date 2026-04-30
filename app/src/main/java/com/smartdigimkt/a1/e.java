package com.smartdigimkt.a1;

import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class e implements c {
    private static final String d = "e";
    private c a;
    private com.smartdigimkt.n1.c b;
    private boolean c = false;

    @Override // com.smartdigimkt.a1.c
    public void a(List<com.smartdigimkt.x.d> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    this.c = a(this.b, list.get(0).D2());
                }
            } catch (Exception unused) {
            }
        }
        c cVar = this.a;
        if (cVar != null) {
            cVar.a(list);
        }
    }

    @Override // com.smartdigimkt.a1.c
    public void closeFullScreen() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.closeFullScreen();
        }
    }

    @Override // com.smartdigimkt.a1.c
    public void onClick(com.smartdigimkt.x.d dVar) {
        c cVar = this.a;
        if (cVar == null || this.c) {
            return;
        }
        cVar.onClick(dVar);
    }

    @Override // com.smartdigimkt.a1.c
    public void onCloseBanner() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.onCloseBanner();
        }
    }

    @Override // com.smartdigimkt.a1.c
    public void onLeaveApp() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.onLeaveApp();
        }
    }

    @Override // com.smartdigimkt.a1.c
    public void onShowFailed(String str) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.onShowFailed(str);
        }
    }

    @Override // com.smartdigimkt.a1.c
    public void showFullScreen() {
        c cVar = this.a;
        if (cVar != null) {
            cVar.showFullScreen();
        }
    }

    public e(c cVar, com.smartdigimkt.n1.c cVar2) {
        this.b = cVar2;
        this.a = cVar;
    }

    @Override // com.smartdigimkt.a1.c
    public void a(com.smartdigimkt.x.d dVar, boolean z) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a(dVar, this.c);
        }
    }

    private boolean a(com.smartdigimkt.n1.c cVar, boolean z) {
        if (z || cVar == null || cVar.h() == 1.0d) {
            return false;
        }
        return new Random().nextDouble() > cVar.h();
    }

    @Override // com.smartdigimkt.a1.c
    public void a(boolean z) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.a(z);
        }
    }
}
