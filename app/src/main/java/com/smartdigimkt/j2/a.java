package com.smartdigimkt.j2;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.expressad.video.dynview.widget.ATRotationView;
import com.smartdigimkt.expressad.video.dynview.widget.AnyThinkImageView;
import com.smartdigimkt.expressad.video.dynview.widget.AnyThinkLevelLayoutView;
import com.smartdigimkt.expressad.video.dynview.widget.AnyThinkTextView;
import com.smartdigimkt.expressad.videocommon.view.RoundImageView;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.x.d;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class a extends BaseAdapter {
    private static final String d = "OrderCampAdapter";
    private static final String e = "sdm_lv_item_rl";
    private static final String f = "sdm_lv_iv";
    private static final String g = "sdm_lv_icon_iv";
    private static final String h = "sdm_lv_title_tv";
    private static final String i = "sdm_lv_tv_install";
    private static final String j = "sdm_lv_sv_starlevel";
    private static final String k = "sdm_lv_sv_heat_level";
    private static final String l = "sdm_lv_ration";
    private static final String m = "sdm_lv_desc_tv";
    private static final String n = "sdm_iv_flag";
    private static final String o = "sdm_order_viewed_tv";
    private static final String p = "sdm_order_layout_item";
    private static final String q = "sdm_lv_iv_burl";
    private static final String r = "501";
    private static final String s = "\\.xml";
    private static final String t = "\\/xml";
    private static final String u = "_item.xml";
    public static final String v = "template_config.json";
    private boolean a = false;
    private c b;
    private List<d> c;

    /* JADX INFO: renamed from: com.smartdigimkt.j2.a$a, reason: collision with other inner class name */
    public class C0777a implements com.smartdigimkt.f0.c {
        final /* synthetic */ ImageView a;
        final /* synthetic */ boolean b;

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                this.a.setImageBitmap(bitmap);
            } catch (Throwable th) {
                th.getMessage();
            }
        }

        public C0777a(ImageView imageView, boolean z) {
            this.a = imageView;
            this.b = z;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            if (this.b) {
                this.a.setVisibility(8);
            }
        }
    }

    public class b implements com.smartdigimkt.f0.c {
        final /* synthetic */ Context a;

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
        }

        public b(Context context) {
            this.a = context;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            try {
                int iA = v.a(this.a, 12.0f);
                a.this.b.j.getLayoutParams().height = iA;
                a.this.b.j.getLayoutParams().width = (int) (iA * ((bitmap.getWidth() * 1.0f) / bitmap.getHeight()));
                a.this.b.j.setImageBitmap(bitmap);
                a.this.b.j.setBackgroundColor(1426063360);
            } catch (Throwable unused) {
            }
        }
    }

    public static class c {
        RelativeLayout a;
        ATRotationView b;
        AnyThinkImageView c;
        RoundImageView d;
        TextView e;
        TextView f;
        TextView g;
        TextView h;
        AnyThinkLevelLayoutView i;
        ImageView j;
    }

    private View b(int i2) {
        return a();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return i2;
    }

    private void a(int i2, ViewGroup viewGroup) {
        List<d> list = this.c;
        if (list == null || this.b == null || list.size() == 0) {
            return;
        }
        AnyThinkImageView anyThinkImageView = this.b.c;
        if (anyThinkImageView != null) {
            a(anyThinkImageView, this.c.get(i2).k(), false);
        }
        RoundImageView roundImageView = this.b.d;
        if (roundImageView != null) {
            roundImageView.setBorderRadius(25);
            a(this.b.d, this.c.get(i2).i(), true);
        }
        double dO = this.c.get(i2).o();
        if (dO <= 0.0d) {
            dO = 5.0d;
        }
        AnyThinkLevelLayoutView anyThinkLevelLayoutView = this.b.i;
        if (anyThinkLevelLayoutView != null) {
            anyThinkLevelLayoutView.setRatingAndUser(dO, this.c.get(i2).m());
            this.b.i.setOrientation(0);
        }
        ATRotationView aTRotationView = this.b.b;
        if (aTRotationView != null) {
            aTRotationView.setWidthRatio(1.0f);
            this.b.b.setHeightRatio(1.0f);
            this.b.b.setAutoscroll(false);
        }
        AnyThinkImageView anyThinkImageView2 = this.b.c;
        if (anyThinkImageView2 != null) {
            anyThinkImageView2.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
        }
    }

    private int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<d> list = this.c;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        List<d> list = this.c;
        if (list != null) {
            return list.get(i2);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        try {
            if (view == null) {
                view = b(i2);
            } else {
                this.b = (c) view.getTag();
            }
            a(view);
            a(i2, viewGroup);
            a(i2);
            return view;
        } catch (Exception e2) {
            e2.getMessage();
            return view;
        }
    }

    public a(List<d> list) {
        this.c = list;
    }

    private int c(String str) {
        return k.a(com.smartdigimkt.m6.b.p().k().getApplicationContext(), str, "id");
    }

    public int d(String str) {
        return k.a(com.smartdigimkt.m6.b.p().k().getApplicationContext(), str, "layout");
    }

    private View a() {
        View viewInflate = LayoutInflater.from(com.smartdigimkt.m6.b.p().k()).inflate(d(p), (ViewGroup) null);
        c cVar = new c();
        this.b = cVar;
        cVar.c = (AnyThinkImageView) viewInflate.findViewById(c(f));
        this.b.d = (RoundImageView) viewInflate.findViewById(c(g));
        this.b.i = (AnyThinkLevelLayoutView) viewInflate.findViewById(c(j));
        this.b.b = (ATRotationView) viewInflate.findViewById(c(l));
        viewInflate.setTag(this.b);
        return viewInflate;
    }

    private void a(View view) {
        this.b.a = (RelativeLayout) view.findViewById(a(e));
        this.b.e = (TextView) view.findViewById(a(h));
        this.b.g = (TextView) view.findViewById(a(i));
        this.b.f = (TextView) view.findViewById(a(m));
        this.b.j = (ImageView) view.findViewById(a(n));
        this.b.h = (TextView) view.findViewById(a(o));
    }

    private void a(ImageView imageView, String str, boolean z) {
        if (imageView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.smartdigimkt.f0.b.a(imageView.getContext()).a(str, new C0777a(imageView, z));
        } else if (z) {
            imageView.setVisibility(8);
        }
    }

    private void a(int i2) {
        if (this.b != null) {
            d dVar = this.c.get(i2);
            if (this.b.e != null) {
                this.b.e.setText(dVar.f());
            }
            if (this.b.f != null) {
                this.b.f.setText(dVar.e());
            }
            if (this.b.g != null) {
                String strB = dVar.b();
                if (this.b.g instanceof AnyThinkTextView) {
                    ((AnyThinkTextView) this.b.g).setObjectAnimator(new com.smartdigimkt.l2.b().a(this.b.g));
                }
                this.b.g.setText(strB);
            }
            if (this.b.j != null) {
                try {
                    Locale.getDefault().getLanguage();
                    Context contextK = com.smartdigimkt.m6.b.p().k();
                    v.a(this.b.j, dVar, com.smartdigimkt.m6.b.p().k(), false);
                    com.smartdigimkt.f0.b.a(contextK).a(dVar.P(), new b(contextK));
                } catch (Exception e2) {
                    e2.getMessage();
                }
            }
            if (this.b.h != null) {
                try {
                    this.b.h.setText(com.smartdigimkt.m6.b.p().k().getResources().getString(k.a(com.smartdigimkt.m6.b.p().k(), "sdm_reward_viewed_text_str", "string")));
                    this.b.h.setVisibility(0);
                } catch (Exception e3) {
                    e3.getMessage();
                }
            }
        }
    }

    private int a(String str) {
        if (this.a) {
            return b(str);
        }
        return c(str);
    }
}
