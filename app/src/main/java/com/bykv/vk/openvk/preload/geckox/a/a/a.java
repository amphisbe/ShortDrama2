package com.bykv.vk.openvk.preload.geckox.a.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class a {
    final int a;
    final c b;
    private final b c;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    public static final class C0189a {
        private int a;
        private b b = b.a;
        private c c;

        public final C0189a a() {
            this.a = 20;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0189a a(b bVar) {
            if (bVar == null) {
                bVar = b.a;
            }
            this.b = bVar;
            return this;
        }
    }

    public /* synthetic */ a(C0189a c0189a, byte b) {
        this(c0189a);
    }

    private a(C0189a c0189a) {
        this.a = c0189a.a;
        this.c = c0189a.b;
        this.b = c0189a.c;
    }

    public final b a() {
        return this.c;
    }
}
