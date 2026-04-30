package com.google.firebase.dynamiclinks;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.d;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Bundle f27075IL1Iii;

    public static final class I1I {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final Bundle f27076I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final p008II1LL.iILLL1 f27077IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Bundle f27078ILil;

        public IL1Iii IL1Iii() {
            p008II1LL.iILLL1.m272L11I(this.f27078ILil);
            return new IL1Iii(this.f27078ILil);
        }

        public I1I ILL(L11I l11i) {
            this.f27076I1I.putAll(l11i.f27085IL1Iii);
            return this;
        }

        public I1I Ilil(String str) {
            if (str.matches("(https:\\/\\/)?[a-z0-9]{3,}\\.app\\.goo\\.gl$") || str.matches("(https:\\/\\/)?[a-z0-9]{3,}\\.page\\.link$")) {
                this.f27078ILil.putString("domain", str.replace(d.u, ""));
            }
            this.f27078ILil.putString("domainUriPrefix", str);
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public I1I m6663IL(ILil iLil) {
            this.f27076I1I.putAll(iLil.f27079IL1Iii);
            return this;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public I1I m6664IiL(iILLL1 iilll1) {
            this.f27076I1I.putAll(iilll1.f27087IL1Iii);
            return this;
        }

        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
        public final void m6665Ll1() {
            if (this.f27078ILil.getString("apiKey") == null) {
                throw new IllegalArgumentException("Missing API key. Set with setApiKey().");
            }
        }

        /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
        public I1I m6666L11I(Uri uri) {
            this.f27076I1I.putParcelable("link", uri);
            return this;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public I1I m6667iILLL1(lLi1LL lli1ll) {
            this.f27076I1I.putAll(lli1ll.f27089IL1Iii);
            return this;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public I1I m6668lLi1LL(IL il2) {
            this.f27076I1I.putAll(il2.f27081IL1Iii);
            return this;
        }

        /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
        public I1I m6669il(IiL iiL) {
            this.f27076I1I.putAll(iiL.f27083IL1Iii);
            return this;
        }

        public I1I(p008II1LL.iILLL1 iilll1) {
            this.f27077IL1Iii = iilll1;
            Bundle bundle = new Bundle();
            this.f27078ILil = bundle;
            bundle.putString("apiKey", iilll1.m274iILLL1().LlLI1().ILil());
            Bundle bundle2 = new Bundle();
            this.f27076I1I = bundle2;
            bundle.putBundle("parameters", bundle2);
        }

        public Task I1I(int i) {
            m6665Ll1();
            this.f27078ILil.putInt("suffix", i);
            return this.f27077IL1Iii.m275lLi1LL(this.f27078ILil);
        }

        public Task ILil() {
            m6665Ll1();
            return this.f27077IL1Iii.m275lLi1LL(this.f27078ILil);
        }
    }

    public static final class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Bundle f27079IL1Iii;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$ILil$IL1Iii, reason: collision with other inner class name */
        public static final class C0450IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final Bundle f27080IL1Iii;

            public C0450IL1Iii() {
                if (com.google.firebase.lLi1LL.m6748lIiI() == null) {
                    throw new IllegalStateException("FirebaseApp not initialized.");
                }
                Bundle bundle = new Bundle();
                this.f27080IL1Iii = bundle;
                bundle.putString("apn", com.google.firebase.lLi1LL.m6748lIiI().m6751Ll1().getPackageName());
            }

            public ILil IL1Iii() {
                return new ILil(this.f27080IL1Iii);
            }

            public C0450IL1Iii ILil(int i) {
                this.f27080IL1Iii.putInt("amv", i);
                return this;
            }

            public C0450IL1Iii(String str) {
                Bundle bundle = new Bundle();
                this.f27080IL1Iii = bundle;
                bundle.putString("apn", str);
            }
        }

        public ILil(Bundle bundle) {
            this.f27079IL1Iii = bundle;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$I丨L, reason: invalid class name */
    public static final class IL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Bundle f27081IL1Iii;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$I丨L$IL1Iii, reason: collision with other inner class name */
        public static final class C0451IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final Bundle f27082IL1Iii;

            public C0451IL1Iii() {
                this.f27082IL1Iii = new Bundle();
            }

            public IL IL1Iii() {
                return new IL(this.f27082IL1Iii);
            }

            public C0451IL1Iii(String str, String str2, String str3) {
                Bundle bundle = new Bundle();
                this.f27082IL1Iii = bundle;
                bundle.putString("utm_source", str);
                bundle.putString("utm_medium", str2);
                bundle.putString("utm_campaign", str3);
            }
        }

        public IL(Bundle bundle) {
            this.f27081IL1Iii = bundle;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$I丨iL, reason: invalid class name */
    public static final class IiL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Bundle f27083IL1Iii;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$I丨iL$IL1Iii, reason: collision with other inner class name */
        public static final class C0452IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final Bundle f27084IL1Iii = new Bundle();

            public IiL IL1Iii() {
                return new IiL(this.f27084IL1Iii);
            }
        }

        public IiL(Bundle bundle) {
            this.f27083IL1Iii = bundle;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$L丨1丨1丨I, reason: invalid class name */
    public static final class L11I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Bundle f27085IL1Iii;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$L丨1丨1丨I$IL1Iii, reason: collision with other inner class name */
        public static final class C0453IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final Bundle f27086IL1Iii = new Bundle();

            public L11I IL1Iii() {
                return new L11I(this.f27086IL1Iii);
            }
        }

        public L11I(Bundle bundle) {
            this.f27085IL1Iii = bundle;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$iI丨LLL1, reason: invalid class name */
    public static final class iILLL1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Bundle f27087IL1Iii;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$iI丨LLL1$IL1Iii, reason: collision with other inner class name */
        public static final class C0454IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final Bundle f27088IL1Iii = new Bundle();

            public iILLL1 IL1Iii() {
                return new iILLL1(this.f27088IL1Iii);
            }
        }

        public iILLL1(Bundle bundle) {
            this.f27087IL1Iii = bundle;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$l丨Li1LL, reason: invalid class name */
    public static final class lLi1LL {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Bundle f27089IL1Iii;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.IL1Iii$l丨Li1LL$IL1Iii, reason: collision with other inner class name */
        public static final class C0455IL1Iii {

            /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
            public final Bundle f27090IL1Iii;

            public lLi1LL IL1Iii() {
                return new lLi1LL(this.f27090IL1Iii);
            }

            public C0455IL1Iii(String str) {
                Bundle bundle = new Bundle();
                this.f27090IL1Iii = bundle;
                bundle.putString("ibi", str);
            }
        }

        public lLi1LL(Bundle bundle) {
            this.f27089IL1Iii = bundle;
        }
    }

    public Uri IL1Iii() {
        return p008II1LL.iILLL1.Ilil(this.f27075IL1Iii);
    }

    public IL1Iii(Bundle bundle) {
        this.f27075IL1Iii = bundle;
    }
}
