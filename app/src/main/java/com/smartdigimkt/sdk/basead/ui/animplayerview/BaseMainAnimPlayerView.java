package com.smartdigimkt.sdk.basead.ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.smartdigimkt.d7.b;
import com.smartdigimkt.d7.e;
import com.smartdigimkt.k5.d;
import com.smartdigimkt.o8.b;
import com.smartdigimkt.sdk.basead.ui.WrapRoundImageView;
import com.smartdigimkt.sdk.core.common.res.image.RecycleImageView;
import com.smartdigimkt.v3.i;
import com.smartdigimkt.w6.f;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class BaseMainAnimPlayerView extends BaseAnimPlayerView {

    public class a implements b.f {
        final /* synthetic */ WrapRoundImageView a;

        /* JADX INFO: renamed from: com.smartdigimkt.sdk.basead.ui.animplayerview.BaseMainAnimPlayerView$a$a, reason: collision with other inner class name */
        public class RunnableC0872a implements Runnable {
            final /* synthetic */ Bitmap X;

            public RunnableC0872a(Bitmap bitmap) {
                this.X = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a.setBitmapAndResize(this.X, BaseMainAnimPlayerView.this.getWidth(), BaseMainAnimPlayerView.this.getHeight());
            }
        }

        public class b implements b.InterfaceC0831b {
            @Override // com.smartdigimkt.o8.b.InterfaceC0831b
            public void a() {
            }

            public b() {
            }

            @Override // com.smartdigimkt.o8.b.InterfaceC0831b
            public void a(Bitmap bitmap) {
                BaseMainAnimPlayerView.this.C0.setImageBitmap(bitmap);
            }
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, Bitmap bitmap) {
            if (TextUtils.equals(str, BaseMainAnimPlayerView.this.B0)) {
                WrapRoundImageView wrapRoundImageView = this.a;
                if (wrapRoundImageView != null) {
                    wrapRoundImageView.post(new RunnableC0872a(bitmap));
                }
                BaseMainAnimPlayerView baseMainAnimPlayerView = BaseMainAnimPlayerView.this;
                if (baseMainAnimPlayerView.C0 == null || bitmap == null) {
                    return;
                }
                com.smartdigimkt.o8.b.a(baseMainAnimPlayerView.getContext(), bitmap, new b());
            }
        }

        public a(WrapRoundImageView wrapRoundImageView) {
            this.a = wrapRoundImageView;
        }

        @Override // com.smartdigimkt.d7.b.f
        public void a(String str, String str2) {
            BaseMainAnimPlayerView.this.b(i.a("40003", "Animation render fail"));
        }
    }

    public BaseMainAnimPlayerView(Context context) {
        this(context, null);
    }

    public void a(Context context) {
        RecycleImageView recycleImageView = new RecycleImageView(context);
        this.C0 = recycleImageView;
        recycleImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.C0, -1, -1);
        this.D0 = new WrapRoundImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.D0.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(this.D0, layoutParams);
        a(this.D0);
    }

    public BaseMainAnimPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseMainAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.smartdigimkt.sdk.basead.ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.ui.animplayerview.BasePlayerView
    public void init(f fVar, com.smartdigimkt.v6.a aVar, boolean z, List<Bitmap> list, d dVar) {
        super.init(fVar, aVar, z, list, dVar);
        a(getContext().getApplicationContext());
    }

    public void a(WrapRoundImageView wrapRoundImageView) {
        com.smartdigimkt.d7.b.a(getContext()).a(new e(1, this.B0), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new a(wrapRoundImageView));
    }
}
