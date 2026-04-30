package com.airbnb.lottie;

import androidx.collection.ArraySet;
import androidx.core.util.Pair;
import iIi1.L11I;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.airbnb.lottie.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class C1747ill {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public boolean f24599IL1Iii = false;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Set f24600ILil = new ArraySet();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Map f24598I1I = new HashMap();

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Comparator f3622IL = new IL1Iii();

    /* JADX INFO: renamed from: com.airbnb.lottie.il丨l丨$IL1Iii */
    public class IL1Iii implements Comparator {
        public IL1Iii() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public int compare(Pair pair, Pair pair2) {
            float fFloatValue = ((Float) pair.second).floatValue();
            float fFloatValue2 = ((Float) pair2.second).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    public void IL1Iii(String str, float f) {
        if (this.f24599IL1Iii) {
            L11I l11i = (L11I) this.f24598I1I.get(str);
            if (l11i == null) {
                l11i = new L11I();
                this.f24598I1I.put(str, l11i);
            }
            l11i.IL1Iii(f);
            if (str.equals("__container")) {
                Iterator it = this.f24600ILil.iterator();
                if (it.hasNext()) {
                    androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(it.next());
                    throw null;
                }
            }
        }
    }

    public void ILil(boolean z) {
        this.f24599IL1Iii = z;
    }
}
