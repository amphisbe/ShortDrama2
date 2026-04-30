package com.smartdigimkt.w5;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.sdk.basead.ui.specialnote.BaseSpecialNoteView;
import com.smartdigimkt.sdk.basead.ui.specialnote.ScreenSpecialNoteView;
import com.smartdigimkt.sdk.basead.ui.specialnote.SimpleSpecialNoteView;
import com.smartdigimkt.w5.c;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class k extends c {
    BaseSpecialNoteView i;
    private long j;
    private boolean k = false;
    private boolean l = false;

    public class a implements Runnable {
        final /* synthetic */ int X;
        final /* synthetic */ long Y;
        final /* synthetic */ long Z;

        /* JADX INFO: renamed from: com.smartdigimkt.w5.k$a$a, reason: collision with other inner class name */
        public class C0905a implements BaseSpecialNoteView.g {
            public C0905a() {
            }

            @Override // com.smartdigimkt.sdk.basead.ui.specialnote.BaseSpecialNoteView.g
            public void a(int i) {
                c.a aVar = k.this.h;
                if (aVar != null) {
                    aVar.a(i, 4);
                }
            }
        }

        public a(int i, long j, long j2) {
            this.X = i;
            this.Y = j;
            this.Z = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSpecialNoteView baseSpecialNoteView = k.this.i;
            if (baseSpecialNoteView != null) {
                if (baseSpecialNoteView.getParent() == null) {
                    k kVar = k.this;
                    kVar.i.initSetting(kVar.d, this.X, new C0905a(), this.Y, this.Z);
                    k kVar2 = k.this;
                    kVar2.d.addView(kVar2.i);
                    return;
                }
                if (this.X == 7) {
                    k kVar3 = k.this;
                    if (!com.smartdigimkt.m3.i.g(kVar3.b, kVar3.c) || k.this.i.hasBeenShow()) {
                        return;
                    }
                    k.this.i.pause();
                    k.this.i.reset(this.X, this.Y, this.Z);
                    k.this.i.resume();
                }
            }
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a(Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, c.a aVar2) {
        com.smartdigimkt.w6.g gVar;
        super.a(context, fVar, aVar, viewGroup, relativeLayout, view, i, aVar2);
        int i2 = this.e;
        if (i2 == 4 || i2 == 5 || i2 == 6) {
            this.i = new SimpleSpecialNoteView(this.a);
        } else {
            this.i = new ScreenSpecialNoteView(this.a);
        }
        com.smartdigimkt.v6.a aVar3 = this.c;
        if (aVar3 == null || !String.valueOf(aVar3.b).equals("4") || (gVar = this.c.t) == null) {
            return;
        }
        this.j = gVar.z1();
    }

    @Override // com.smartdigimkt.w5.c
    public void a(int i, Map<String, Object> map) {
        if (i == 102) {
            this.l = true;
            return;
        }
        if (i == 103) {
            if (!a(map) && com.smartdigimkt.m3.i.g(this.b, this.c)) {
                a(7);
                return;
            }
            return;
        }
        if (i != 119) {
            switch (i) {
                case 112:
                    break;
                case 113:
                    this.k = true;
                    break;
                case 114:
                    if (com.smartdigimkt.m3.i.g(this.b, this.c)) {
                        if (this.e != 1) {
                            a(6);
                            return;
                        } else {
                            if (this.l) {
                                return;
                            }
                            a(6);
                            return;
                        }
                    }
                    a(5);
                    return;
                default:
                    return;
            }
            a();
            return;
        }
        a();
    }

    @Override // com.smartdigimkt.w5.c
    public void a() {
        BaseSpecialNoteView baseSpecialNoteView = this.i;
        if (baseSpecialNoteView != null) {
            baseSpecialNoteView.release();
        }
    }

    public void a(int i) {
        long jX1;
        long jW1;
        k kVar;
        int i2;
        if (this.b.w0() || this.k || this.i == null) {
            return;
        }
        if (i != 5) {
            if (i != 6) {
                if (i != 7 || !this.c.t.u1()) {
                    return;
                }
                jX1 = this.c.t.t1();
                jW1 = this.c.t.s1();
            } else {
                if (!this.c.t.y1()) {
                    return;
                }
                jX1 = this.c.t.x1();
                jW1 = this.c.t.w1();
            }
        } else {
            if (!this.c.t.v1()) {
                return;
            }
            jX1 = this.c.t.x1();
            jW1 = this.c.t.w1();
        }
        long j = this.j;
        long j2 = 0;
        if (j <= 0 || j >= jX1 + jW1 + 1000) {
            kVar = this;
            i2 = i;
            j2 = jX1;
        } else if (jW1 + 1000 >= j) {
            jW1 = j - 1000;
            kVar = this;
            i2 = i;
        } else {
            jX1 = (j - jW1) - 1000;
            kVar = this;
            i2 = i;
            j2 = jX1;
        }
        kVar.a(i2, j2, jW1);
    }

    private void a(int i, long j, long j2) {
        if (j >= 0 && j2 >= 0) {
            com.smartdigimkt.l7.b.a().e(new a(i, j, j2));
        }
    }

    public void a(ViewGroup.LayoutParams layoutParams) {
        BaseSpecialNoteView baseSpecialNoteView = this.i;
        if (baseSpecialNoteView != null) {
            baseSpecialNoteView.setLayoutParams(layoutParams);
        }
    }

    public void a(long j) {
        com.smartdigimkt.v6.a aVar = this.c;
        if (aVar == null || TextUtils.equals(String.valueOf(aVar.b), "4")) {
            return;
        }
        this.j = j;
    }
}
