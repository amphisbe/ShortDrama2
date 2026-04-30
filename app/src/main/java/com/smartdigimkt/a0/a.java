package com.smartdigimkt.a0;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.smartdigimkt.expressad.widget.FeedBackButton;
import com.smartdigimkt.expressad.widget.FeedbackRadioGroup;
import com.smartdigimkt.n1.a;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.v0.v;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a {
    private static int r = -1;
    private static String s;
    private String a;
    private com.smartdigimkt.x.d b;
    private FeedBackButton c;
    private int d;
    private int e;
    private String j;
    private String k;
    private com.smartdigimkt.h3.c o;
    private List<f> p;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private float l = 1.0f;
    private int m = v.a(com.smartdigimkt.m6.b.p().k(), 20.0f);
    private int n = r;
    private com.smartdigimkt.h3.b q = new C0695a();

    /* JADX INFO: renamed from: com.smartdigimkt.a0.a$a, reason: collision with other inner class name */
    public class C0695a implements com.smartdigimkt.h3.b {
        public C0695a() {
        }

        @Override // com.smartdigimkt.h3.b
        public void a() {
            a.this.o();
        }

        @Override // com.smartdigimkt.h3.b
        public void b() {
            a.this.n();
        }

        @Override // com.smartdigimkt.h3.b
        public void c() {
            a.this.m();
        }
    }

    public class b implements com.smartdigimkt.h3.b {
        public b() {
        }

        @Override // com.smartdigimkt.h3.b
        public void a() {
            a.this.o();
        }

        @Override // com.smartdigimkt.h3.b
        public void b() {
            a.this.n();
        }

        @Override // com.smartdigimkt.h3.b
        public void c() {
            a.this.m();
        }
    }

    public class c implements CompoundButton.OnCheckedChangeListener {
        public c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                String unused = a.s = (String) compoundButton.getText();
            }
            if (a.this.o != null) {
                a.this.o.a(!TextUtils.isEmpty(a.s));
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.p();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.p();
        }
    }

    public static class f implements com.smartdigimkt.h3.b {
        private com.smartdigimkt.z.a a;
        private String b;

        @Override // com.smartdigimkt.h3.b
        public void a() {
            com.smartdigimkt.z.b.f = false;
            com.smartdigimkt.z.a aVar = this.a;
            if (aVar != null) {
                aVar.close();
            }
        }

        @Override // com.smartdigimkt.h3.b
        public void b() {
        }

        @Override // com.smartdigimkt.h3.b
        public void c() {
            com.smartdigimkt.z.b.f = false;
            com.smartdigimkt.z.a aVar = this.a;
            if (aVar != null) {
                aVar.a(a.s);
            }
        }

        public f(String str, com.smartdigimkt.z.a aVar) {
            this.a = aVar;
            this.b = str;
        }

        public void a(boolean z) {
            com.smartdigimkt.z.b.f = true;
            com.smartdigimkt.z.a aVar = this.a;
            if (aVar == null || !z) {
                return;
            }
            aVar.a();
        }
    }

    private void c() {
        try {
            if (com.smartdigimkt.z.b.b().a(com.smartdigimkt.m6.b.p().k()) != null) {
                com.smartdigimkt.n1.a aVarC = com.smartdigimkt.n1.b.b().c(com.smartdigimkt.u.a.f().a());
                if (aVarC == null) {
                    aVarC = com.smartdigimkt.n1.b.b().a();
                }
                a.b bVarL = aVarC.L();
                if (bVarL == null) {
                    return;
                }
                d();
                this.o = new com.smartdigimkt.h3.c(com.smartdigimkt.z.b.b().a(com.smartdigimkt.m6.b.p().k()), this.q);
                FeedbackRadioGroup feedbackRadioGroupA = a(bVarL);
                this.o.a(bVarL.c());
                this.o.b(bVarL.a());
                this.o.c(bVarL.d());
                this.o.a(feedbackRadioGroupA);
                this.o.a(!TextUtils.isEmpty(s));
                a(feedbackRadioGroupA, bVarL);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void d() {
        if (this.q == null) {
            this.q = new b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        List<f> list = this.p;
        if (list != null) {
            for (f fVar : list) {
                if (fVar != null) {
                    fVar.c();
                }
            }
        }
        s = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        List<f> list = this.p;
        if (list != null) {
            for (f fVar : list) {
                if (fVar != null) {
                    fVar.b();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        List<f> list = this.p;
        if (list != null) {
            for (f fVar : list) {
                if (fVar != null) {
                    fVar.a();
                }
            }
        }
        s = "";
    }

    public void b(f fVar) {
        List<f> list = this.p;
        if (list != null) {
            list.remove(fVar);
        }
    }

    public void f() {
        FeedBackButton feedBackButton = this.c;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener(null);
            this.c.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.c.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.c);
            }
        }
        com.smartdigimkt.h3.c cVar = this.o;
        if (cVar != null) {
            cVar.a((com.smartdigimkt.h3.b) null);
        }
        this.o = null;
        this.p = null;
        this.c = null;
        this.q = null;
    }

    public void g() {
        com.smartdigimkt.h3.c cVar = this.o;
        if (cVar == null || !cVar.isShowing()) {
            return;
        }
        this.o.cancel();
    }

    public com.smartdigimkt.x.d h() {
        return this.b;
    }

    public FeedBackButton i() {
        if (this.c == null) {
            e();
        }
        return this.c;
    }

    public String j() {
        return this.a;
    }

    public int k() {
        return this.e;
    }

    public int l() {
        return this.d;
    }

    public a(String str) {
        this.p = new ArrayList();
        this.a = str;
        if (this.p == null) {
            this.p = new ArrayList();
        }
        d();
        e();
        c();
    }

    private void e() {
        Context contextK = com.smartdigimkt.m6.b.p().k();
        if (contextK != null) {
            try {
                FeedBackButton feedBackButton = new FeedBackButton(contextK);
                this.c = feedBackButton;
                int i = 8;
                if (this.n != 8) {
                    i = 0;
                }
                feedBackButton.setVisibility(i);
                this.c.setOnClickListener(new d());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void p() {
        Activity activityA = com.smartdigimkt.z.b.b().a(com.smartdigimkt.m6.b.p().k());
        com.smartdigimkt.h3.c cVar = this.o;
        if (cVar == null || cVar.getContext() != activityA) {
            c();
        }
        Context contextK = com.smartdigimkt.m6.b.p().k();
        FeedBackButton feedBackButton = this.c;
        if (feedBackButton != null) {
            contextK = feedBackButton.getContext();
        }
        a(com.smartdigimkt.z.b.b().a(this.a, contextK, this.o));
    }

    private void a(FeedbackRadioGroup feedbackRadioGroup, a.b bVar) {
        ColorStateList colorStateList;
        JSONArray jSONArrayB = bVar.b();
        Context contextK = com.smartdigimkt.m6.b.p().k();
        if (jSONArrayB == null || jSONArrayB.length() <= 0 || contextK == null) {
            return;
        }
        int iA = k.a(contextK, "sdm_cm_feedback_choice_btn_bg", k.d);
        Resources resourcesA = k.a(contextK);
        int iA2 = k.a(contextK, "sdm_cm_feedback_rb_text_color_color_list", "color");
        if (resourcesA != null) {
            try {
                colorStateList = resourcesA.getColorStateList(iA2);
            } catch (Exception e2) {
                e2.printStackTrace();
                colorStateList = null;
            }
        } else {
            colorStateList = null;
        }
        int iA3 = v.a(contextK, 14.0f);
        int iA4 = v.a(contextK, 7.0f);
        int iA5 = v.a(contextK, 6.0f);
        for (int i = 0; i < jSONArrayB.length(); i++) {
            String strOptString = jSONArrayB.optString(i);
            RadioButton radioButton = new RadioButton(contextK);
            radioButton.setButtonDrawable((Drawable) null);
            radioButton.setBackgroundResource(iA);
            radioButton.setText(strOptString);
            if (colorStateList != null) {
                radioButton.setTextColor(colorStateList);
            }
            radioButton.setPadding(iA3, iA4, iA3, iA4);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-2, -2);
            int i2 = iA5 / 4;
            layoutParams.setMargins(iA5, i2, iA5, i2);
            a(radioButton);
            feedbackRadioGroup.addView(radioButton, layoutParams);
        }
    }

    private void b() {
        FeedBackButton feedBackButton = this.c;
        if (feedBackButton != null) {
            int i = this.f;
            if (i > -1) {
                feedBackButton.setX(i);
            }
            int i2 = this.g;
            if (i2 > -1) {
                this.c.setY(i2);
            }
            float f2 = this.l;
            if (f2 >= 0.0f) {
                this.c.setAlpha(f2);
                this.c.setEnabled(this.l != 0.0f);
            }
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            int i3 = this.h;
            if (i3 > 0) {
                this.c.setWidth(i3);
                if (layoutParams != null) {
                    layoutParams.width = this.h;
                }
            }
            int i4 = this.i;
            if (i4 > 0) {
                this.c.setHeight(i4);
                if (layoutParams != null) {
                    layoutParams.height = this.i;
                }
            }
            if (layoutParams != null) {
                this.c.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty(this.j)) {
                    this.c.setTextColor(Color.parseColor(this.j));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i5 = this.m;
            if (i5 > 0) {
                gradientDrawable.setCornerRadius(i5);
            }
            if (!TextUtils.isEmpty(this.k)) {
                gradientDrawable.setColor(Color.parseColor(this.k));
            } else {
                gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            }
            try {
                this.c.setBackgroundDrawable(gradientDrawable);
            } catch (Throwable unused) {
            }
        }
    }

    public void c(int i) {
        this.n = i;
        FeedBackButton feedBackButton = this.c;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(i);
        }
    }

    private FeedbackRadioGroup a(a.b bVar) {
        JSONArray jSONArrayB = bVar.b();
        Context contextK = com.smartdigimkt.m6.b.p().k();
        if (jSONArrayB == null || jSONArrayB.length() <= 0 || contextK == null) {
            return null;
        }
        FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(contextK);
        feedbackRadioGroup.setOrientation(0);
        return feedbackRadioGroup;
    }

    public void b(int i) {
        this.d = i;
    }

    private void a(RadioButton radioButton) {
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new c());
        }
    }

    public void a(f fVar) {
        if (this.p == null) {
            this.p = new ArrayList();
        }
        this.p.add(fVar);
    }

    private void a(boolean z) {
        List<f> list = this.p;
        if (list != null) {
            for (f fVar : list) {
                if (fVar != null) {
                    fVar.a(z);
                }
            }
        }
    }

    public void a(int i, int i2, int i3, int i4, int i5, float f2, String str, String str2) {
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = str;
        this.k = str2;
        this.l = f2;
        this.m = i5;
        b();
    }

    public void a(com.smartdigimkt.x.d dVar) {
        this.b = dVar;
    }

    public void a(int i) {
        this.e = i;
    }

    public void a(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.c;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(8);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.l);
            feedBackButton.setEnabled(this.l != 0.0f);
            feedBackButton.setVisibility(this.n != 8 ? 0 : 8);
            this.c = feedBackButton;
            com.smartdigimkt.x.d dVar = this.b;
            if (dVar != null && !dVar.H2()) {
                b();
            }
            feedBackButton.setOnClickListener(new e());
        }
    }
}
