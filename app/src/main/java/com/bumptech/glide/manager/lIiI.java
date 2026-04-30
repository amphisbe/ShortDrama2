package com.bumptech.glide.manager;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.L11I;
import com.bumptech.glide.manager.Lil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p048LIl.Ll1;

/* JADX INFO: renamed from: com.bumptech.glide.manager.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class lIiI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f24939IL1Iii = new HashMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Lil.ILil f24940ILil;

    /* JADX INFO: renamed from: com.bumptech.glide.manager.lIi丨I$IL1Iii */
    public class IL1Iii implements Ll1 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ Lifecycle f4598ill;

        @Override // com.bumptech.glide.manager.Ll1
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.Ll1
        public void onStop() {
        }

        public IL1Iii(Lifecycle lifecycle) {
            this.f4598ill = lifecycle;
        }

        @Override // com.bumptech.glide.manager.Ll1
        public void onDestroy() {
            lIiI.this.f24939IL1Iii.remove(this.f4598ill);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.manager.lIi丨I$ILil */
    public final class ILil implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final FragmentManager f24941IL1Iii;

        public ILil(FragmentManager fragmentManager) {
            this.f24941IL1Iii = fragmentManager;
        }

        @Override // com.bumptech.glide.manager.LlLI1
        public Set getDescendants() {
            HashSet hashSet = new HashSet();
            IL1Iii(this.f24941IL1Iii, hashSet);
            return hashSet;
        }

        public final void IL1Iii(FragmentManager fragmentManager, Set set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = fragments.get(i);
                IL1Iii(fragment.getChildFragmentManager(), set);
                L11I l11iIL1Iii = lIiI.this.IL1Iii(fragment.getLifecycle());
                if (l11iIL1Iii != null) {
                    set.add(l11iIL1Iii);
                }
            }
        }
    }

    public lIiI(Lil.ILil iLil) {
        this.f24940ILil = iLil;
    }

    public L11I IL1Iii(Lifecycle lifecycle) {
        Ll1.IL1Iii();
        return (L11I) this.f24939IL1Iii.get(lifecycle);
    }

    public L11I ILil(Context context, com.bumptech.glide.ILil iLil, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        Ll1.IL1Iii();
        L11I l11iIL1Iii = IL1Iii(lifecycle);
        if (l11iIL1Iii == null) {
            LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
            L11I l11iIL1Iii2 = this.f24940ILil.IL1Iii(iLil, lifecycleLifecycle, new ILil(fragmentManager), context);
            this.f24939IL1Iii.put(lifecycle, l11iIL1Iii2);
            lifecycleLifecycle.ILil(new IL1Iii(lifecycle));
            if (z) {
                l11iIL1Iii2.onStart();
            }
            return l11iIL1Iii2;
        }
        return l11iIL1Iii;
    }
}
