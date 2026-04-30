package com.smartdigimkt.w5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.sdk.basead.ui.GuideToClickView;
import com.smartdigimkt.w5.c;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class e extends c {
    GuideToClickView i;
    boolean j = false;
    boolean k = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.a aVar = e.this.h;
            if (aVar != null) {
                aVar.a(1, 12);
            }
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a() {
    }

    private void b() {
        GuideToClickView guideToClickView;
        if (this.f == null || (guideToClickView = this.i) == null) {
            return;
        }
        com.smartdigimkt.j7.c.a(guideToClickView);
        this.f.addView(this.i, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void c() {
        GuideToClickView guideToClickView = this.i;
        if (guideToClickView != null) {
            guideToClickView.setVisibility(8);
        }
    }

    @Override // com.smartdigimkt.w5.c
    public void a(Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, c.a aVar2) {
        super.a(context, fVar, aVar, viewGroup, relativeLayout, view, i, aVar2);
        GuideToClickView guideToClickView = new GuideToClickView(this.a);
        this.i = guideToClickView;
        guideToClickView.setOnClickListener(new a());
    }

    @Override // com.smartdigimkt.w5.c
    public void a(int i, Map<String, Object> map) {
        if (i == 103) {
            if (a(map) || this.e != 1 || this.j || !this.k || this.i == null) {
                return;
            }
            b();
            return;
        }
        if (i == 113) {
            this.j = true;
            c();
            return;
        }
        if (i != 116) {
            switch (i) {
                case 106:
                    if (this.e == 3 && com.smartdigimkt.m3.i.c(this.b)) {
                        b();
                        break;
                    }
                    break;
                case 107:
                case 108:
                    this.k = true;
                    break;
            }
            return;
        }
        if (this.e != 3 || com.smartdigimkt.m3.i.c(this.b)) {
            return;
        }
        b();
    }
}
