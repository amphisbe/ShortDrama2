package com.smartdigimkt.w5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.sdk.basead.ui.improveclick.ambience.BaseAmbienceView;
import com.smartdigimkt.sdk.basead.ui.improveclick.ambience.BubbleDropAnimView;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w5.g;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class b extends c {
    public static final int p = 1;
    public static final int q = 2;
    public static final int r = 3;
    private BaseAmbienceView i;
    private com.smartdigimkt.x5.a j;
    private boolean k;
    private int l;
    private int m;
    private boolean n;
    private boolean o;

    @Override // com.smartdigimkt.w5.c
    public void a(Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, c.a aVar2) {
        super.a(context, fVar, aVar, viewGroup, relativeLayout, view, i, aVar2);
        this.k = false;
        this.l = 1;
        if (this.e == 3) {
            this.l = this.c.t.D1();
        } else {
            this.l = com.smartdigimkt.n8.c.K(this.a);
        }
        this.m = 1;
        this.n = false;
        this.o = false;
    }

    private boolean b() {
        int iF = this.c.t.f();
        if (iF != 2) {
            if (iF != 3 || this.e != 2) {
                return false;
            }
            com.smartdigimkt.x5.a aVar = new com.smartdigimkt.x5.a();
            this.j = aVar;
            aVar.a(this.d, this.l);
            return true;
        }
        if (this.i == null) {
            BubbleDropAnimView bubbleDropAnimView = new BubbleDropAnimView(this.a);
            this.i = bubbleDropAnimView;
            bubbleDropAnimView.initSetting(this.c, this.h);
            if (this.c.t.f() == 2) {
                if (this.e != 2) {
                    this.d.addView(this.i, -1, -1);
                } else if (this.d.getParent() != null && (this.d.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) this.d.getParent()).addView(this.i, -1, -1);
                }
            }
        }
        return true;
    }

    @Override // com.smartdigimkt.w5.c
    public void a(int i, Map<String, Object> map) {
        switch (i) {
            case 110:
                BaseAmbienceView baseAmbienceView = this.i;
                if (baseAmbienceView != null) {
                    baseAmbienceView.onResume();
                }
                break;
            case 111:
                BaseAmbienceView baseAmbienceView2 = this.i;
                if (baseAmbienceView2 != null) {
                    baseAmbienceView2.onPause();
                }
                break;
            case 112:
            case 115:
                a();
                break;
            case 113:
                Object obj = map.get("click_type");
                Object obj2 = map.get(g.a.g);
                if (obj != null && (obj instanceof Integer) && obj2 != null && (obj2 instanceof Integer)) {
                    int iIntValue = ((Integer) obj).intValue();
                    int iIntValue2 = ((Integer) obj2).intValue();
                    if (iIntValue != 5 && iIntValue != 6 && iIntValue != 7) {
                        int iB = com.smartdigimkt.a6.c.b(iIntValue, iIntValue2);
                        if (iB == 0 || iB == 1) {
                            this.o = true;
                            break;
                        } else if (iB == 2) {
                            this.n = true;
                            break;
                        }
                    }
                }
                break;
            case 114:
                Object obj3 = map.get(g.a.e);
                if (obj3 != null && (obj3 instanceof Integer)) {
                    this.m = ((Integer) obj3).intValue();
                }
                this.k = b();
                break;
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a() {
        if (this.k) {
            com.smartdigimkt.v6.a aVar = this.c;
            com.smartdigimkt.i7.d.a(aVar, this.b, com.smartdigimkt.m3.i.a(aVar), this.l, this.m, this.c.t.f() == 2 ? 3 : 4, this.n, this.o);
        }
        BaseAmbienceView baseAmbienceView = this.i;
        if (baseAmbienceView != null) {
            baseAmbienceView.release();
            com.smartdigimkt.j7.c.a(this.i);
        }
    }
}
