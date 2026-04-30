package com.smartdigimkt.w5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.w5.c;
import com.smartdigimkt.w5.g;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class d extends c {
    public static final int k = 2;
    public static final int l = 3;
    public static final int m = 4;
    public static final int n = 5;
    com.smartdigimkt.t5.a i;
    boolean j = false;

    public interface a {
        View a();

        void a(int i);

        void a(boolean z);

        void b();

        View c();
    }

    @Override // com.smartdigimkt.w5.c
    public void a(Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, c.a aVar2) {
        super.a(context, fVar, aVar, viewGroup, relativeLayout, view, i, aVar2);
        int iV = aVar.t.V();
        if (iV == 2) {
            this.i = new com.smartdigimkt.t5.b(context, fVar, aVar, aVar2, i, viewGroup);
            return;
        }
        if (iV == 3) {
            this.i = new com.smartdigimkt.t5.c(context, fVar, aVar, aVar2, i, viewGroup);
        } else if (iV == 4) {
            this.i = new com.smartdigimkt.t5.e(context, fVar, aVar, aVar2, i, viewGroup);
        } else {
            if (iV != 5) {
                return;
            }
            this.i = new com.smartdigimkt.t5.d(context, fVar, aVar, aVar2, i, viewGroup);
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a(int i, Map<String, Object> map) {
        com.smartdigimkt.t5.a aVar;
        Object obj;
        if (i == 102) {
            if (this.j || (aVar = this.i) == null) {
                return;
            }
            aVar.f();
            return;
        }
        if (i == 103) {
            if (!this.j) {
                com.smartdigimkt.t5.a aVar2 = this.i;
                if (aVar2 != null) {
                    aVar2.a(this.f);
                    return;
                }
                return;
            }
            if (com.smartdigimkt.m3.i.b(this.b, this.c)) {
                return;
            }
            com.smartdigimkt.i7.d.a(this.b, this.c, com.smartdigimkt.m3.i.a(this.c, this.d.getContext()));
            return;
        }
        if (i == 112) {
            a();
            return;
        }
        if (i != 113) {
            if (i == 125 && map != null && (obj = map.get(g.a.j)) != null && (obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
                a();
                return;
            }
            return;
        }
        this.j = true;
        com.smartdigimkt.t5.a aVar3 = this.i;
        if (aVar3 != null) {
            aVar3.b();
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a() {
        com.smartdigimkt.t5.a aVar = this.i;
        if (aVar != null) {
            aVar.g();
            this.i = null;
        }
    }

    public void a(a aVar) {
        com.smartdigimkt.t5.a aVar2 = this.i;
        if (aVar2 != null) {
            aVar2.a(aVar);
        }
    }
}
