package com.bumptech.glide.manager;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.L11I;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p039L11.llliI;
import p048LIl.Ll1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Lil implements Handler.Callback {

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public static final ILil f4587lliiI1 = new IL1Iii();

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final lIiI f4588IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public final ArrayMap f4589L11 = new ArrayMap();

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public final InterfaceC1843il f4590LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public volatile L11I f4591ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ILil f4592;

    public class IL1Iii implements ILil {
        @Override // com.bumptech.glide.manager.Lil.ILil
        public L11I IL1Iii(com.bumptech.glide.ILil iLil, ILL ill, LlLI1 llLI1, Context context) {
            return new L11I(iLil, ill, llLI1, context);
        }
    }

    public interface ILil {
        L11I IL1Iii(com.bumptech.glide.ILil iLil, ILL ill, LlLI1 llLI1, Context context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    public static Activity I1I(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return I1I(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static InterfaceC1843il ILil() {
        return (llliI.f953lLi1LL && llliI.f22052Ilil) ? new L11I() : new iILLL1();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m4296IL(Collection collection, Map map) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                m4296IL(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    public final Fragment Ilil(View view, FragmentActivity fragmentActivity) {
        this.f4589L11.clear();
        m4296IL(fragmentActivity.getSupportFragmentManager().getFragments(), this.f4589L11);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f4589L11.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f4589L11.clear();
        return fragment;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L11I m4300lLi1LL(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (Ll1.iIi1() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m4298L11I((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m4300lLi1LL(contextWrapper.getBaseContext());
                }
            }
        }
        return m4301il(context);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final L11I m4301il(Context context) {
        if (this.f4591ill == null) {
            synchronized (this) {
                try {
                    if (this.f4591ill == null) {
                        this.f4591ill = this.f4592.IL1Iii(com.bumptech.glide.ILil.I1I(context.getApplicationContext()), new com.bumptech.glide.manager.IL1Iii(), new IiL(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f4591ill;
    }

    public Lil(ILil iLil) {
        iLil = iLil == null ? f4587lliiI1 : iLil;
        this.f4592 = iLil;
        this.f4588IIiI = new lIiI(iLil);
        this.f4590LlIl = ILil();
    }

    public static void IL1Iii(Activity activity) {
        if (!activity.isDestroyed()) {
        } else {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    public static boolean ILL(Context context) {
        Activity activityI1I = I1I(context);
        if (activityI1I != null && activityI1I.isFinishing()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public L11I m4297IiL(Fragment fragment) {
        p048LIl.ILL.Ilil(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (Ll1.m2069lIlii()) {
            return m4300lLi1LL(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f4590LlIl.IL1Iii(fragment.getActivity());
        }
        FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.f4588IIiI.ILil(context, com.bumptech.glide.ILil.I1I(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public L11I m4298L11I(FragmentActivity fragmentActivity) {
        if (Ll1.m2069lIlii()) {
            return m4300lLi1LL(fragmentActivity.getApplicationContext());
        }
        IL1Iii(fragmentActivity);
        this.f4590LlIl.IL1Iii(fragmentActivity);
        boolean zILL = ILL(fragmentActivity);
        return this.f4588IIiI.ILil(fragmentActivity, com.bumptech.glide.ILil.I1I(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zILL);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public L11I m4299iILLL1(View view) {
        if (Ll1.m2069lIlii()) {
            return m4300lLi1LL(view.getContext().getApplicationContext());
        }
        p048LIl.ILL.m2054IL(view);
        p048LIl.ILL.Ilil(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityI1I = I1I(view.getContext());
        if (activityI1I == null) {
            return m4300lLi1LL(view.getContext().getApplicationContext());
        }
        if (activityI1I instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityI1I;
            Fragment fragmentIlil = Ilil(view, fragmentActivity);
            if (fragmentIlil != null) {
                return m4297IiL(fragmentIlil);
            }
            return m4298L11I(fragmentActivity);
        }
        return m4300lLi1LL(view.getContext().getApplicationContext());
    }
}
