package com.smartdigimkt.b5;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.smartdigimkt.sdk.api.business.express.IExpressComponent;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.w6.l;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class e extends d {
    IExpressComponent p;

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void a(int i, int i2) {
        int i3;
        super.a(i, i2);
        if (this.k == -2 && (i3 = this.j) > 0) {
            this.k = (int) ((i3 * 3.0f) / 4.0f);
        }
        IExpressComponent iExpressComponent = this.p;
        if (iExpressComponent != null) {
            iExpressComponent.setLogoSizeHAndW(i2, i);
        }
    }

    @Override // com.smartdigimkt.y4.a
    public ViewGroup getCustomAdContainer() {
        return null;
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public boolean isTemplateAd() {
        return true;
    }

    @Override // com.smartdigimkt.y4.a
    public void registerAdView(View view, List<View> list, List<View> list2, FrameLayout.LayoutParams layoutParams, View view2) {
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void setAutoPlay(String str) {
        super.setAutoPlay(str);
        if (this.p != null) {
            if (TextUtils.isEmpty(this.h)) {
                this.p.setPlayModeFromOut(3);
                return;
            }
            String str2 = this.h;
            str2.getClass();
            switch (str2) {
                case "1":
                    this.p.setPlayModeFromOut(3);
                    break;
                case "2":
                    this.p.setPlayModeFromOut(1);
                    break;
                case "3":
                    this.p.setPlayModeFromOut(2);
                    break;
            }
        }
    }

    @Override // com.smartdigimkt.b5.d
    public View b() {
        return this.p.getMBOutNativeAdvancedViewGroup();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.smartdigimkt.y4.a
    public View getMediaView(Context context, SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        IExpressComponent iExpressComponent = this.p;
        if (iExpressComponent == null) {
            return null;
        }
        iExpressComponent.setCloseBtnSateFromOut(this.n ? 1 : 0);
        return this.p.getMBOutNativeAdvancedViewGroup();
    }

    public e(Context context, l lVar, com.smartdigimkt.v6.a aVar, IExpressComponent iExpressComponent, boolean z) {
        super(context, lVar, aVar, z);
        this.p = iExpressComponent;
        if (iExpressComponent != null) {
            iExpressComponent.registerNativeTemplateListener();
        }
        this.i = this.p.getAdType();
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void destroy() {
        super.destroy();
        try {
            IExpressComponent iExpressComponent = this.p;
            if (iExpressComponent != null) {
                iExpressComponent.destroy();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void onPause() {
        super.onPause();
        IExpressComponent iExpressComponent = this.p;
        if (iExpressComponent != null) {
            iExpressComponent.setPauseState(3);
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void onResume() {
        super.onResume();
        IExpressComponent iExpressComponent = this.p;
        if (iExpressComponent != null) {
            iExpressComponent.setResumeState(3);
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void setMute(boolean z) {
        int i;
        super.setMute(z);
        IExpressComponent iExpressComponent = this.p;
        if (iExpressComponent != null) {
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            iExpressComponent.setMuteStateFromOut(i);
        }
    }

    @Override // com.smartdigimkt.b5.d, com.smartdigimkt.y4.a
    public void a(com.smartdigimkt.f5.a aVar) {
        super.a(aVar);
        IExpressComponent iExpressComponent = this.p;
        if (iExpressComponent != null) {
            iExpressComponent.setListener(aVar);
        }
    }
}
