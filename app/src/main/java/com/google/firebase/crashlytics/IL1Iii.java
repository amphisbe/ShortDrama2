package com.google.firebase.crashlytics;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f26814IL1Iii;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0428IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Map f26815IL1Iii = new HashMap();

        public C0428IL1Iii I1I(String str, boolean z) {
            this.f26815IL1Iii.put(str, Boolean.toString(z));
            return this;
        }

        public IL1Iii ILil() {
            return new IL1Iii(this);
        }

        public C0428IL1Iii Ilil(String str, float f) {
            this.f26815IL1Iii.put(str, Float.toString(f));
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public C0428IL1Iii m6537IL(String str, double d) {
            this.f26815IL1Iii.put(str, Double.toString(d));
            return this;
        }

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public C0428IL1Iii m6538IiL(String str, String str2) {
            this.f26815IL1Iii.put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public C0428IL1Iii m6539iILLL1(String str, long j) {
            this.f26815IL1Iii.put(str, Long.toString(j));
            return this;
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public C0428IL1Iii m6540lLi1LL(String str, int i) {
            this.f26815IL1Iii.put(str, Integer.toString(i));
            return this;
        }
    }

    public IL1Iii(C0428IL1Iii c0428IL1Iii) {
        this.f26814IL1Iii = c0428IL1Iii.f26815IL1Iii;
    }
}
