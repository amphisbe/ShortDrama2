package com.smartdigimkt.w5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.w5.c;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class f extends c {
    boolean i = false;
    boolean j = false;
    com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a k;

    @Override // com.smartdigimkt.w5.c
    public void a(Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, c.a aVar2) {
        super.a(context, fVar, aVar, viewGroup, relativeLayout, view, i, aVar2);
        this.k = new com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a(context, fVar, aVar, i, relativeLayout, view, aVar2);
    }

    @Override // com.smartdigimkt.w5.c
    public void a(int i, Map<String, Object> map) {
        int i2;
        int i3;
        if (i == 107 || i == 108) {
            if (this.e == 1) {
                a();
                return;
            }
            return;
        }
        if (i == 110) {
            com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a aVar = this.k;
            if (aVar != null) {
                if (this.j || (i2 = this.e) == 1 || i2 == 2) {
                    aVar.c();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 111) {
            com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a aVar2 = this.k;
            if (aVar2 != null) {
                if (this.j || (i3 = this.e) == 1 || i3 == 2) {
                    aVar2.b();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 113) {
            this.i = true;
            a();
            return;
        }
        if (i != 114) {
            if (i != 119) {
                return;
            }
            a();
        } else {
            this.j = true;
            com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a aVar3 = this.k;
            if (aVar3 != null) {
                aVar3.a(map);
                this.k.c();
            }
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a() {
        com.smartdigimkt.sdk.basead.ui.guidetoclickv2.a aVar = this.k;
        if (aVar != null) {
            aVar.d();
            this.k = null;
        }
    }
}
