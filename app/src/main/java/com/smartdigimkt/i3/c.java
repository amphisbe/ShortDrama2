package com.smartdigimkt.i3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.v0.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class c {
    private static final String U = "AcquireRewardPopViewParameters";
    public com.smartdigimkt.i3.a T;
    public String a;
    public String b;
    public int c;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    public String o;
    public String p;
    public List<String> q;
    public List<String> r;
    public int d = 5;
    public int e = 0;
    public boolean f = true;
    public int s = -15750;
    public int t = -27861;
    public int u = -1054;
    public int v = -8011;
    public int w = -29952;
    public int x = 871331329;
    public int y = -1741031;
    public int z = -7772596;
    public int A = -1;
    public int B = -2988288;
    public int C = -1;
    public int D = -1;
    public int E = -939524096;
    public int F = -1043;
    public int G = -17041;
    public int H = -1280767;
    public int I = 40;
    public float J = 3.0f;
    public float K = 1.5f;
    public float L = 1.8f;
    public int M = -1;
    public int N = -7640251;
    public int O = -12898009;
    public int P = 40;
    public float Q = 3.0f;
    public float R = 1.5f;
    public float S = 1.8f;

    public static class a {
        private c a;

        private void a(String str) {
            Context contextK = com.smartdigimkt.m6.b.p().k();
            this.a.h = contextK.getString(k.a(contextK, "sdm_default_question_title_text", "string"));
            this.a.i = contextK.getString(k.a(contextK, "sdm_question_tip_text", "string"));
            this.a.j = contextK.getString(k.a(contextK, "sdm_success_title_text", "string"));
            this.a.k = contextK.getString(k.a(contextK, "sdm_success_tip_text", "string"));
            this.a.l = contextK.getString(k.a(contextK, "sdm_fail_title_text", "string"));
            this.a.m = contextK.getString(k.a(contextK, "sdm_fail_tip_text", "string"));
            this.a.n = contextK.getString(k.a(contextK, "sdm_slide_title_text", "string"));
            this.a.o = contextK.getString(k.a(contextK, "sdm_slide_tip_text", "string"));
            this.a.p = contextK.getString(k.a(contextK, "sdm_slide_success_text", "string"));
            String[] stringArray = contextK.getResources().getStringArray(k.a(contextK, "sdm_random_answers", "array"));
            this.a.r = Arrays.asList(stringArray);
        }

        public a b(String str) {
            this.a.m = str;
            return this;
        }

        public a c(String str) {
            this.a.l = str;
            return this;
        }

        public a d(String str) {
            this.a.p = str;
            return this;
        }

        public a e(String str) {
            this.a.o = str;
            return this;
        }

        public a f(String str) {
            this.a.n = str;
            return this;
        }

        public a g(String str) {
            this.a.k = str;
            return this;
        }

        public a h(String str) {
            this.a.j = str;
            return this;
        }

        public a i(String str) {
            this.a.i = str;
            return this;
        }

        public a j(String str) {
            this.a.h = str;
            return this;
        }

        public a b(ArrayList<String> arrayList) {
            this.a.r = arrayList;
            return this;
        }

        public a c(int i) {
            this.a.w = i;
            return this;
        }

        public a d(int i) {
            this.a.B = i;
            return this;
        }

        public a e(int i) {
            this.a.A = i;
            return this;
        }

        public a f(int i) {
            this.a.E = i;
            return this;
        }

        public a g(int i) {
            this.a.D = i;
            return this;
        }

        public a h(int i) {
            this.a.N = i;
            return this;
        }

        public a i(int i) {
            this.a.M = i;
            return this;
        }

        public a j(int i) {
            this.a.O = i;
            return this;
        }

        public a k(int i) {
            this.a.P = i;
            return this;
        }

        public a l(int i) {
            this.a.e = i;
            return this;
        }

        public a m(int i) {
            this.a.C = i;
            return this;
        }

        public a n(int i) {
            this.a.G = i;
            return this;
        }

        public a o(int i) {
            this.a.F = i;
            return this;
        }

        public a p(int i) {
            this.a.H = i;
            return this;
        }

        public a q(int i) {
            this.a.I = i;
            return this;
        }

        public a r(int i) {
            this.a.z = i;
            return this;
        }

        public a s(int i) {
            this.a.y = i;
            return this;
        }

        public a t(int i) {
            this.a.t = i;
            return this;
        }

        public a u(int i) {
            this.a.s = i;
            return this;
        }

        public a v(int i) {
            this.a.v = i;
            return this;
        }

        public a w(int i) {
            this.a.u = i;
            return this;
        }

        public a(String str, String str2, int i, String str3) {
            c cVar = new c();
            this.a = cVar;
            cVar.a = str;
            cVar.b = str2;
            cVar.c = i;
            cVar.g = str3;
            a(str3);
        }

        public a b(int i) {
            this.a.x = i;
            return this;
        }

        public a c(float f) {
            this.a.Q = f;
            return this;
        }

        public a d(float f) {
            this.a.K = f;
            return this;
        }

        public a e(float f) {
            this.a.L = f;
            return this;
        }

        public a f(float f) {
            this.a.J = f;
            return this;
        }

        public a b(float f) {
            this.a.S = f;
            return this;
        }

        public a a(int i) {
            this.a.d = i;
            return this;
        }

        public a a(boolean z) {
            this.a.f = z;
            return this;
        }

        public a a(ArrayList<String> arrayList) {
            this.a.q = arrayList;
            return this;
        }

        public a a(float f) {
            this.a.R = f;
            return this;
        }

        public a a(com.smartdigimkt.i3.a aVar) {
            this.a.T = aVar;
            return this;
        }

        public c a() {
            return this.a;
        }
    }

    public static a a(String str, String str2, int i, String str3) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (i == 0) {
            i = 1;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "EN";
        }
        return new a(str, str2, i, str3);
    }
}
