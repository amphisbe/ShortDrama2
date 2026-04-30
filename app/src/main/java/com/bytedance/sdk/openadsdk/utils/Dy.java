package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class Dy {

    public class gb implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ boolean ax;
        View gb = null;
        final /* synthetic */ ViewGroup pFY;

        public gb(ViewGroup viewGroup, boolean z) {
            this.pFY = viewGroup;
            this.ax = z;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                pFY pfy = (pFY) this.pFY.getTag(520093765);
                if (this.gb != null) {
                    Rect rect = new Rect();
                    this.gb.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    this.pFY.getGlobalVisibleRect(rect2);
                    if (rect.contains(rect2)) {
                        if (pfy != null) {
                            pfy.gb(this.pFY, false);
                        }
                        this.pFY.setTag(520093763, Boolean.FALSE);
                        return;
                    } else {
                        if (pfy != null) {
                            pfy.gb(this.pFY, true);
                        }
                        this.pFY.setTag(520093763, Boolean.TRUE);
                        return;
                    }
                }
                ViewGroup viewGroup = this.pFY;
                Dy.pFY(viewGroup, pfy, (Integer) viewGroup.getTag(520093766), this.ax);
            } catch (Exception e) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.pFY.getTag(520093765), "ViewUtils", e);
            }
        }
    }

    public interface pFY {
        void gb();

        void gb(View view, boolean z);

        void gb(boolean z);

        void pFY();
    }

    public static void gb(final ViewGroup viewGroup, boolean z, int i, final boolean z2, pFY pfy, List<ViewGroup> list) {
        viewGroup.setTag(520093765, pfy);
        viewGroup.setTag(520093766, Integer.valueOf(i));
        if (viewGroup.getTag(520093764) == Boolean.TRUE) {
            return;
        }
        final gb gbVar = new gb(viewGroup, z2);
        if (list != null && list.size() > 0) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                list.get(i2).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.Dy.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        gbVar.gb = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        gbVar.gb = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(gbVar);
        if (z) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.Dy.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        pFY pfy2 = (pFY) viewGroup.getTag(520093765);
                        ViewGroup viewGroup2 = viewGroup;
                        Dy.pFY(viewGroup2, pfy2, (Integer) viewGroup2.getTag(520093766), z2);
                    } catch (Exception e) {
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.Dy.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z3) {
                try {
                    pFY pfy2 = (pFY) viewGroup.getTag(520093765);
                    if (pfy2 != null) {
                        pfy2.gb(z3);
                        ViewGroup viewGroup2 = viewGroup;
                        Dy.pFY(viewGroup2, pfy2, (Integer) viewGroup2.getTag(520093766), z2);
                    }
                } catch (Exception e) {
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.Dy.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                pFY pfy2 = (pFY) viewGroup.getTag(520093765);
                if (pfy2 != null) {
                    pfy2.gb();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                pFY pfy2 = (pFY) viewGroup.getTag(520093765);
                if (pfy2 != null) {
                    pfy2.pFY();
                }
            }
        });
        viewGroup.setTag(520093764, Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void pFY(View view, pFY pfy, Integer num, boolean z) {
        if (pfy == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        pfy.gb(view, gb(view, num.intValue(), z));
    }

    private static boolean gb(View view, int i, boolean z) {
        return com.bytedance.sdk.openadsdk.core.vA.gb(view, 20, i, z);
    }

    public static ArrayList<View> gb(View view, int i) {
        ArrayList<View> arrayList = new ArrayList<>();
        if (view != null && i > 0) {
            Object parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                for (int iIndexOfChild = viewGroup.indexOfChild(view) + 1; iIndexOfChild < viewGroup.getChildCount(); iIndexOfChild++) {
                    arrayList.add(viewGroup.getChildAt(iIndexOfChild));
                }
            }
            if (i > 1 && parent != null) {
                arrayList.addAll(gb((View) parent, i - 1));
            }
        }
        return arrayList;
    }

    public static View gb(View view, Class<? extends View> cls) {
        Object parent;
        if (view == null || cls == null || (parent = view.getParent()) == null) {
            return null;
        }
        if (cls.isInstance(parent)) {
            return (View) parent;
        }
        return gb((View) parent, cls);
    }
}
