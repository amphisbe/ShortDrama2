package com.smartdigimkt.f1;

import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class q {

    public interface a {
        void a(int i);
    }

    public interface b {
        void a(int i);

        void a(k kVar);

        void a(String str);

        void a(List<m> list);

        void a(List<k> list, int i);
    }

    public interface c {
        void a(int i);

        void a(k kVar);

        void a(com.smartdigimkt.x.d dVar, String str);

        void b(k kVar);

        void c(k kVar);

        boolean c();

        void d(k kVar);

        void onFinishRedirection(k kVar, String str);

        void onRedirectionFailed(k kVar, String str);
    }

    public static class d {
        private int a;
        private int b;

        public int a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }

        public void a(int i) {
            this.b = i;
        }

        public void b(int i) {
            this.a = i;
        }

        public d(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public interface e extends c {
        void onLeaveApp();
    }
}
