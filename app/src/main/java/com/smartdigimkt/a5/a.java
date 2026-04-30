package com.smartdigimkt.a5;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.smartdigimkt.f5.b;
import com.smartdigimkt.f5.e;
import com.smartdigimkt.f5.j;
import com.smartdigimkt.sdk.basead.ui.BaseATActivity;
import com.smartdigimkt.sdk.basead.ui.BaseBannerATView;
import com.smartdigimkt.sdk.basead.ui.BaseSplashATView;
import com.smartdigimkt.sdk.basead.ui.MraidBannerATView;
import com.smartdigimkt.sdk.basead.ui.SdkBannerATView;
import com.smartdigimkt.v3.h;
import com.smartdigimkt.w6.l;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class a implements c {
    l a;
    com.smartdigimkt.v6.a b;
    com.smartdigimkt.f5.a c;
    BaseSplashATView d;
    BaseBannerATView e;

    /* JADX INFO: renamed from: com.smartdigimkt.a5.a$a, reason: collision with other inner class name */
    public class C0701a extends b.c {
        final /* synthetic */ String d;

        @Override // com.smartdigimkt.f5.b.c
        public void a(h hVar) {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onShowFailed(hVar);
            }
            a.this.a = null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0701a(Map map, String str, String str2) {
            super(map, str);
            this.d = str2;
        }

        @Override // com.smartdigimkt.f5.b.c
        public void b(j jVar) {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onAdShow(jVar);
            }
            a.this.a = null;
        }

        @Override // com.smartdigimkt.f5.b.c
        public void d() {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar == null || !(aVar instanceof e)) {
                return;
            }
            ((e) aVar).onRewarded();
        }

        @Override // com.smartdigimkt.f5.b.c
        public void e() {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar == null || !(aVar instanceof e)) {
                return;
            }
            ((e) aVar).onVideoAdPlayEnd();
        }

        @Override // com.smartdigimkt.f5.b.c
        public void f() {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar == null || !(aVar instanceof e)) {
                return;
            }
            ((e) aVar).onVideoAdPlayStart();
        }

        @Override // com.smartdigimkt.f5.b.c
        public void c() {
            super.c();
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onAdClosed();
            }
            com.smartdigimkt.f5.b.a().b(this.d);
        }

        @Override // com.smartdigimkt.f5.b.c
        public void a(j jVar) {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onAdClick(jVar);
            }
        }

        @Override // com.smartdigimkt.f5.b.c
        public void a(boolean z) {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onDeeplinkCallback(z);
            }
        }
    }

    public class b extends b.c {
        final /* synthetic */ String d;

        @Override // com.smartdigimkt.f5.b.c
        public void a(h hVar) {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onShowFailed(hVar);
            }
            a.this.a = null;
        }

        @Override // com.smartdigimkt.f5.b.c
        public void d() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Map map, String str, String str2) {
            super(map, str);
            this.d = str2;
        }

        @Override // com.smartdigimkt.f5.b.c
        public void b(j jVar) {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onAdShow(jVar);
            }
            a.this.a = null;
        }

        @Override // com.smartdigimkt.f5.b.c
        public void e() {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar == null || !(aVar instanceof e)) {
                return;
            }
            ((e) aVar).onVideoAdPlayEnd();
        }

        @Override // com.smartdigimkt.f5.b.c
        public void f() {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar == null || !(aVar instanceof e)) {
                return;
            }
            ((e) aVar).onVideoAdPlayStart();
        }

        @Override // com.smartdigimkt.f5.b.c
        public void c() {
            super.c();
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onAdClosed();
            }
            com.smartdigimkt.f5.b.a().b(this.d);
        }

        @Override // com.smartdigimkt.f5.b.c
        public void a(j jVar) {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onAdClick(jVar);
            }
        }

        @Override // com.smartdigimkt.f5.b.c
        public void a(boolean z) {
            com.smartdigimkt.f5.a aVar = a.this.c;
            if (aVar != null) {
                aVar.onDeeplinkCallback(z);
            }
        }
    }

    @Override // com.smartdigimkt.a5.c
    public void a(com.smartdigimkt.f5.a aVar) {
        this.c = aVar;
    }

    @Override // com.smartdigimkt.a5.c
    public void a(Activity activity, Map<String, Object> map, String str, String str2, String str3) {
        com.smartdigimkt.f5.b.a().a(str, new C0701a(map, str3, str));
        com.smartdigimkt.w6.c cVar = new com.smartdigimkt.w6.c();
        cVar.c = this.a;
        cVar.d = str;
        cVar.a = 1;
        cVar.h = this.b;
        cVar.e = com.smartdigimkt.n8.c.K(activity);
        cVar.b = str2;
        BaseATActivity.a(activity, cVar);
    }

    @Override // com.smartdigimkt.a5.c
    public void destroy() {
        BaseSplashATView baseSplashATView = this.d;
        if (baseSplashATView != null) {
            baseSplashATView.destroy();
            this.d = null;
        }
        BaseBannerATView baseBannerATView = this.e;
        if (baseBannerATView != null) {
            baseBannerATView.destroy();
            this.e = null;
        }
    }

    @Override // com.smartdigimkt.a5.c
    public boolean isAdReady() {
        l lVar = this.a;
        if (lVar == null) {
            return false;
        }
        if (lVar.a0() != 2 || this.a.x0()) {
            return com.smartdigimkt.r3.d.a(this.a, this.b);
        }
        return false;
    }

    public a(l lVar, com.smartdigimkt.v6.a aVar) {
        this.a = lVar;
        this.b = aVar;
    }

    @Override // com.smartdigimkt.a5.c
    public void b(Activity activity, Map<String, Object> map, String str, String str2, String str3) {
        com.smartdigimkt.f5.b.a().a(str, new b(map, str3, str));
        com.smartdigimkt.w6.c cVar = new com.smartdigimkt.w6.c();
        cVar.c = this.a;
        cVar.d = str;
        cVar.a = 3;
        cVar.h = this.b;
        cVar.e = com.smartdigimkt.n8.c.K(activity);
        cVar.b = str2;
        BaseATActivity.a(activity, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    @Override // com.smartdigimkt.a5.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.view.ViewGroup r6, java.util.Map<java.lang.String, java.lang.Object> r7, boolean r8) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.a5.a.a(android.view.ViewGroup, java.util.Map, boolean):void");
    }

    @Override // com.smartdigimkt.a5.c
    public View a(Context context) {
        if (this.e == null && isAdReady()) {
            if (this.a.v0()) {
                this.e = new MraidBannerATView(context, this.b, this.a, this.c);
            } else {
                this.e = new SdkBannerATView(context, this.b, this.a, this.c);
            }
        }
        return this.e;
    }

    @Override // com.smartdigimkt.a5.c
    public com.smartdigimkt.b5.d a(Context context, l lVar, com.smartdigimkt.v6.a aVar, boolean z) {
        if (z) {
            return new com.smartdigimkt.b5.c(context, lVar, aVar, z);
        }
        return new com.smartdigimkt.b5.b(context, lVar, aVar, z);
    }
}
