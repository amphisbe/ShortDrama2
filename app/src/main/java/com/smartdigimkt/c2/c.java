package com.smartdigimkt.c2;

import android.content.Context;
import android.view.View;
import com.smartdigimkt.x.d;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class c {
    private Context a;
    private String b;
    private int c;
    private float d;
    private float e;
    private int f;
    private int g;
    private View h;
    private List<d> i;
    private int j;
    private boolean k;
    private List<String> l;
    private int m;
    private String n;
    private int o;
    private int p;
    private String q;

    public static class b implements InterfaceC0716c {
        private Context a;
        private String b;
        private int c;
        private float d;
        private float e;
        private int f;
        private int g;
        private View h;
        private List<d> i;
        private int j;
        private boolean k;
        private List<String> l;
        private int m;
        private String n;
        private int o;
        private int p = 1;
        private String q;

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c a(Context context) {
            this.a = context.getApplicationContext();
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c b(float f) {
            this.d = f;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c c(String str) {
            this.b = str;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c d(int i) {
            this.g = i;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c e(int i) {
            this.m = i;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c f(int i) {
            this.p = i;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c g(int i) {
            this.o = i;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c a(float f) {
            this.e = f;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c b(int i) {
            this.j = i;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c c(int i) {
            this.c = i;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c a(int i) {
            this.f = i;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c b(List<String> list) {
            this.l = list;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c a(View view) {
            this.h = view;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c b(String str) {
            this.q = str;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c a(List<d> list) {
            this.i = list;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c a(boolean z) {
            this.k = z;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public InterfaceC0716c a(String str) {
            this.n = str;
            return this;
        }

        @Override // com.smartdigimkt.c2.c.InterfaceC0716c
        public c a() {
            return new c(this);
        }
    }

    /* JADX INFO: renamed from: com.smartdigimkt.c2.c$c, reason: collision with other inner class name */
    public interface InterfaceC0716c {
        InterfaceC0716c a(float f);

        InterfaceC0716c a(int i);

        InterfaceC0716c a(Context context);

        InterfaceC0716c a(View view);

        InterfaceC0716c a(String str);

        InterfaceC0716c a(List<d> list);

        InterfaceC0716c a(boolean z);

        c a();

        InterfaceC0716c b(float f);

        InterfaceC0716c b(int i);

        InterfaceC0716c b(String str);

        InterfaceC0716c b(List<String> list);

        InterfaceC0716c c(int i);

        InterfaceC0716c c(String str);

        InterfaceC0716c d(int i);

        InterfaceC0716c e(int i);

        InterfaceC0716c f(int i);

        InterfaceC0716c g(int i);
    }

    private c(b bVar) {
        this.e = bVar.e;
        this.d = bVar.d;
        this.f = bVar.f;
        this.g = bVar.g;
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
        this.m = bVar.m;
        this.n = bVar.n;
    }

    public static b a() {
        return new b();
    }

    public List<d> b() {
        return this.i;
    }

    public Context c() {
        return this.a;
    }

    public String d() {
        return this.n;
    }

    public List<String> e() {
        return this.l;
    }

    public int f() {
        return this.o;
    }

    public String g() {
        return this.b;
    }

    public int h() {
        return this.c;
    }

    public int i() {
        return this.f;
    }

    public View j() {
        return this.h;
    }

    public int k() {
        return this.g;
    }

    public float l() {
        return this.d;
    }

    public int m() {
        return this.j;
    }

    public float n() {
        return this.e;
    }

    public String o() {
        return this.q;
    }

    public int p() {
        return this.m;
    }

    public int q() {
        return this.p;
    }

    public boolean r() {
        return this.k;
    }
}
