package com.smartdigimkt.r2;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.expressad.video.dynview.widget.AnyThinkLevelLayoutView;
import com.smartdigimkt.expressad.videocommon.view.RoundImageView;
import com.smartdigimkt.k2.a;
import com.smartdigimkt.v0.k;
import com.smartdigimkt.v0.s;
import com.smartdigimkt.v0.v;
import com.smartdigimkt.v0.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class a {
    public static final String m = "DataEnergizeWrapper";
    private static boolean n;
    private com.smartdigimkt.p2.b a;
    private Map<String, Bitmap> b;
    private volatile boolean c;
    private String d = "#FFFFFFFF";
    private String e = "#60000000";
    private String f = "#FF5F5F5F";
    private String g = "#90ECECEC";
    private volatile long h = 0;
    private com.smartdigimkt.p2.a i = null;
    private boolean j = false;
    private int k = 0;
    public com.smartdigimkt.h2.a l = new b();

    /* JADX INFO: renamed from: com.smartdigimkt.r2.a$a, reason: collision with other inner class name */
    public class C0840a implements com.smartdigimkt.f0.c {
        final /* synthetic */ ImageView a;
        final /* synthetic */ String b;
        final /* synthetic */ com.smartdigimkt.c2.c c;
        final /* synthetic */ View d;

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
        }

        public C0840a(ImageView imageView, String str, com.smartdigimkt.c2.c cVar, View view) {
            this.a = imageView;
            this.b = str;
            this.c = cVar;
            this.d = view;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            ImageView imageView;
            if (bitmap == null || bitmap.isRecycled() || (imageView = this.a) == null) {
                return;
            }
            imageView.setImageBitmap(bitmap);
            if (a.this.b != null) {
                a.this.b.put(s.a(this.b), bitmap);
                a.this.a(this.c, this.d);
            }
        }
    }

    public class b implements com.smartdigimkt.h2.a {
        public b() {
        }

        @Override // com.smartdigimkt.h2.a
        public void a() {
            if (!a.this.j || a.this.a == null) {
                return;
            }
            a.this.a.a(a.this.k * 1000, a.this.i);
            a.this.j = false;
        }

        @Override // com.smartdigimkt.h2.a
        public void b() {
            if (a.this.a != null) {
                a.this.a.a();
                a.this.j = true;
            }
        }

        @Override // com.smartdigimkt.h2.a
        public void c() {
            if (a.this.a != null) {
                a.this.a.a();
                a.this.j = true;
            }
        }
    }

    public class c extends com.smartdigimkt.g3.a {
        final /* synthetic */ Map Z;
        final /* synthetic */ List e0;

        public c(Map map, List list) {
            this.Z = map;
            this.e0 = list;
        }

        @Override // com.smartdigimkt.g3.a
        public void a(View view) {
            if (a.this.c) {
                return;
            }
            a.this.c = true;
            a.this.a(this.Z, (List<com.smartdigimkt.x.d>) this.e0, 0);
        }
    }

    public class d extends com.smartdigimkt.g3.a {
        final /* synthetic */ Map Z;
        final /* synthetic */ List e0;

        public d(Map map, List list) {
            this.Z = map;
            this.e0 = list;
        }

        @Override // com.smartdigimkt.g3.a
        public void a(View view) {
            if (a.this.c) {
                return;
            }
            a.this.c = true;
            a.this.a(this.Z, (List<com.smartdigimkt.x.d>) this.e0, 1);
        }
    }

    public class e extends com.smartdigimkt.g3.a {
        final /* synthetic */ Map Z;

        public e(Map map) {
            this.Z = map;
        }

        @Override // com.smartdigimkt.g3.a
        public void a(View view) {
            if (a.this.c) {
                return;
            }
            a.this.c = true;
            a.this.b(this.Z);
        }
    }

    public class f implements com.smartdigimkt.p2.a {
        final /* synthetic */ TextView a;
        final /* synthetic */ Map b;

        @Override // com.smartdigimkt.p2.a
        public void a(long j) {
            a.this.k = (int) (j / 1000);
            this.a.setText(com.smartdigimkt.m2.c.a(a.this.k, this.a.getContext()));
            a.this.h++;
        }

        public f(TextView textView, Map map) {
            this.a = textView;
            this.b = map;
        }

        @Override // com.smartdigimkt.p2.a
        public void a() {
            a.this.b(this.b);
        }
    }

    public class g implements AdapterView.OnItemClickListener {
        final /* synthetic */ Map a;
        final /* synthetic */ List b;

        public g(Map map, List list) {
            this.a = map;
            this.b = list;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            a.this.a(this.a, (List<com.smartdigimkt.x.d>) this.b, i);
        }
    }

    public class h implements AdapterView.OnItemClickListener {
        final /* synthetic */ Map a;
        final /* synthetic */ List b;

        public h(Map map, List list) {
            this.a = map;
            this.b = list;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            a.this.a(this.a, (List<com.smartdigimkt.x.d>) this.b, i);
        }
    }

    public class i implements View.OnClickListener {
        final /* synthetic */ Map X;

        public i(Map map) {
            this.X = map;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.a(this.X);
        }
    }

    public class j implements com.smartdigimkt.f0.c {
        final /* synthetic */ int a;
        final /* synthetic */ ImageView b;

        /* JADX INFO: renamed from: com.smartdigimkt.r2.a$j$a, reason: collision with other inner class name */
        public class RunnableC0841a implements Runnable {
            final /* synthetic */ Bitmap X;

            /* JADX INFO: renamed from: com.smartdigimkt.r2.a$j$a$a, reason: collision with other inner class name */
            public class RunnableC0842a implements Runnable {
                final /* synthetic */ Bitmap X;

                public RunnableC0842a(Bitmap bitmap) {
                    this.X = bitmap;
                }

                @Override // java.lang.Runnable
                public void run() {
                    j.this.b.setImageBitmap(this.X);
                }
            }

            public RunnableC0841a(Bitmap bitmap) {
                this.X = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    j.this.b.post(new RunnableC0842a(com.smartdigimkt.v0.h.a(this.X, 10)));
                } catch (Exception e) {
                    e.getMessage();
                }
            }
        }

        @Override // com.smartdigimkt.f0.c
        public void a(Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                int iA = k.a(this.b.getContext(), "sdm_icon_play_bg", k.d);
                this.b.setBackgroundColor(Color.parseColor(a.this.f));
                this.b.setImageResource(iA);
                this.b.setScaleType(ImageView.ScaleType.CENTER);
                return;
            }
            int i = this.a;
            if (i != 501 && i != 802) {
                this.b.setImageBitmap(bitmap);
            } else {
                com.smartdigimkt.t0.a.b().execute(new RunnableC0841a(bitmap));
            }
        }

        public j(int i, ImageView imageView) {
            this.a = i;
            this.b = imageView;
        }

        @Override // com.smartdigimkt.f0.c
        public void a(String str, String str2) {
            try {
                int iA = k.a(this.b.getContext(), "sdm_icon_play_bg", k.d);
                this.b.setBackgroundColor(Color.parseColor(a.this.f));
                this.b.setImageResource(iA);
                this.b.setScaleType(ImageView.ScaleType.CENTER);
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    public void c(com.smartdigimkt.c2.c cVar, View view, Map map, com.smartdigimkt.i2.e eVar) {
        try {
            if (this.b == null) {
                this.b = new HashMap();
            }
            List<com.smartdigimkt.x.d> listB = cVar.b();
            if (view.getContext() == null) {
                eVar.a(com.smartdigimkt.f2.b.NOT_FOUND_CONTEXT);
                return;
            }
            if (map != null && map.containsKey("is_dy_success")) {
                n = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            n = false;
            ListView listView = (ListView) view.findViewById(a("sdm_order_view_lv"));
            GridView gridView = (GridView) view.findViewById(a("sdm_order_view_h_lv"));
            ImageView imageView = (ImageView) view.findViewById(a("sdm_order_view_iv_close"));
            com.smartdigimkt.j2.a aVar = new com.smartdigimkt.j2.a(listB);
            if (cVar.i() == 1) {
                if (listView != null) {
                    a(listView, cVar);
                    listView.setAdapter((ListAdapter) aVar);
                    listView.setOnItemClickListener(new g(map, listB));
                }
            } else if (gridView != null) {
                int iN = (int) cVar.n();
                int size = iN / listB.size();
                int i2 = size / 9;
                int i3 = i2 / 2;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) gridView.getLayoutParams();
                layoutParams.width = iN - (i2 * 2);
                gridView.setLayoutParams(layoutParams);
                gridView.setColumnWidth((size - i2) - (i3 / 2));
                gridView.setHorizontalSpacing(i3);
                gridView.setStretchMode(0);
                gridView.setNumColumns(listB.size());
                gridView.setAdapter((ListAdapter) aVar);
                gridView.setOnItemClickListener(new h(map, listB));
            }
            if (imageView != null) {
                imageView.setOnClickListener(new i(map));
            }
            if (eVar != null) {
                eVar.a(view, null);
            }
        } catch (Exception unused) {
            if (eVar != null) {
                eVar.a(com.smartdigimkt.f2.b.NOT_FOUND_VIEWOPTION);
            }
        }
    }

    public void b(com.smartdigimkt.c2.c cVar, View view, Map map, com.smartdigimkt.i2.e eVar) {
        if (eVar == null) {
            return;
        }
        if (cVar == null) {
            eVar.a(com.smartdigimkt.f2.b.NOT_FOUND_VIEWOPTION);
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            n = ((Boolean) map.get("is_dy_success")).booleanValue();
        }
        n = false;
        ImageView imageView = (ImageView) view.findViewById(a("sdm_reward_icon_riv"));
        TextView textView = (TextView) view.findViewById(a("sdm_reward_title_tv"));
        LinearLayout linearLayout = (LinearLayout) view.findViewById(a("sdm_reward_stars_mllv"));
        TextView textView2 = (TextView) view.findViewById(a("sdm_reward_click_tv"));
        ImageView imageView2 = (ImageView) view.findViewById(a("sdm_videoview_bg"));
        TextView textView3 = (TextView) view.findViewById(a("sdm_reward_desc_tv"));
        View view2 = (RelativeLayout) view.findViewById(a("sdm_reward_bottom_layout"));
        List<View> arrayList = new ArrayList<>();
        List<com.smartdigimkt.x.d> listB = cVar.b();
        if (listB != null && listB.size() > 0) {
            com.smartdigimkt.x.d dVar = listB.get(0);
            if (dVar != null) {
                if (imageView != null) {
                    ((RoundImageView) imageView).setBorderRadius(10);
                    a(dVar.i(), imageView);
                }
                if (textView != null) {
                    textView.setText(dVar.f());
                }
                if (textView3 != null) {
                    textView3.setText(dVar.e());
                }
                if (linearLayout != null) {
                    double dO = dVar.o();
                    if (dO <= 0.0d) {
                        dO = 5.0d;
                    }
                    ((AnyThinkLevelLayoutView) linearLayout).setRatingAndUser(dO, dVar.m());
                }
                if (textView2 != null) {
                    textView2.setText(dVar.b());
                }
                int iM = cVar.m();
                if (iM == 102 || iM == 202 || iM == 302) {
                    if (textView2 != null) {
                        arrayList.add(textView2);
                    }
                } else if (iM == 802) {
                    if (imageView != null) {
                        arrayList.add(imageView);
                    }
                    if (textView2 != null) {
                        arrayList.add(textView2);
                    }
                    a(imageView2, dVar.k(), iM);
                } else if (iM != 902) {
                    if (iM != 904) {
                        if (iM == 5002010) {
                            if (cVar.r() && view2 != null && view2.getVisibility() == 0) {
                                arrayList.add(view2);
                            } else {
                                if (imageView != null) {
                                    arrayList.add(imageView);
                                }
                                if (textView2 != null) {
                                    arrayList.add(textView2);
                                }
                            }
                        }
                    } else if (cVar.r()) {
                        arrayList.add(view);
                    }
                } else if (TextUtils.isEmpty(cVar.o()) || !cVar.o().equals("dsp") || !TextUtils.isEmpty(dVar.p0())) {
                    arrayList.add(view);
                }
                eVar.a(view, arrayList);
                return;
            }
            eVar.a(com.smartdigimkt.f2.b.CAMPAIGNEX_IS_NULL);
            return;
        }
        eVar.a(com.smartdigimkt.f2.b.CAMPAIGNEX_IS_NULL);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.smartdigimkt.c2.c r33, android.view.View r34, java.util.Map r35, com.smartdigimkt.i2.e r36) {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smartdigimkt.r2.a.a(com.smartdigimkt.c2.c, android.view.View, java.util.Map, com.smartdigimkt.i2.e):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map map) {
        if (map != null) {
            try {
                if (map.containsKey(com.smartdigimkt.d2.a.F) && (map.get(com.smartdigimkt.d2.a.F) instanceof com.smartdigimkt.i2.d)) {
                    ((com.smartdigimkt.i2.d) map.get(com.smartdigimkt.d2.a.F)).a();
                    b();
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
    }

    public int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    private void b(com.smartdigimkt.c2.c cVar, View view) {
        a.b bVarA = com.smartdigimkt.k2.a.a();
        bVarA.a(cVar.i()).a(true);
        if (cVar.i() != 2 || cVar.n() > cVar.l()) {
            bVarA.b(cVar.n()).a(cVar.l());
        } else {
            bVarA.b(cVar.l()).a(cVar.n());
        }
        if (view.getBackground() == null) {
            view.setBackgroundDrawable(bVarA.a());
        }
    }

    private void b() {
        com.smartdigimkt.n2.a.a().b();
        com.smartdigimkt.p2.b bVar = this.a;
        if (bVar != null) {
            bVar.a();
            this.a = null;
        }
        com.smartdigimkt.e2.a.a().a = null;
        if (this.l != null) {
            this.l = null;
        }
        Map<String, Bitmap> map = this.b;
        if (map != null) {
            if (map.entrySet() != null) {
                try {
                    Iterator<Map.Entry<String, Bitmap>> it = this.b.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, Bitmap> next = it.next();
                        if (next != null && next.getValue() != null && !next.getValue().isRecycled()) {
                            next.getValue().recycle();
                        }
                        it.remove();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            this.b.clear();
        }
    }

    public void a(com.smartdigimkt.c2.c cVar, View view, com.smartdigimkt.i2.e eVar) {
        if (eVar == null) {
            return;
        }
        if (cVar == null) {
            eVar.a(com.smartdigimkt.f2.b.NOT_FOUND_VIEWOPTION);
            return;
        }
        try {
            ImageView imageView = (ImageView) view.findViewById(a("sdm_iv_adbanner_bg"));
            if (imageView != null) {
                imageView.setBackgroundColor(Color.parseColor(this.g));
            }
            ImageView imageView2 = (ImageView) view.findViewById(a("sdm_iv_adbanner"));
            if (imageView2 != null) {
                imageView2.setBackgroundColor(Color.parseColor(this.g));
            }
            eVar.a(view, new ArrayList());
        } catch (Exception e2) {
            e2.getMessage();
            eVar.a(com.smartdigimkt.f2.b.NOT_FOUND_VIEWOPTION);
        }
    }

    private void a(String str, Context context, View view, int i2, Map map, com.smartdigimkt.x.d dVar) {
        FrameLayout.LayoutParams layoutParams;
        String strA = z.a(str, com.smartdigimkt.q0.b.T);
        z.a(str, com.smartdigimkt.q0.b.U);
        long j2 = !TextUtils.isEmpty(strA) ? Long.parseLong(strA) : 0L;
        if (j2 != 0) {
            if (map != null && map.containsKey("is_dy_success")) {
                n = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            n = false;
            TextView textView = (TextView) view.findViewById(a("sdm_choice_one_countdown_tv"));
            if (textView != null) {
                textView.setTextSize(11.0f);
                textView.setTextColor(Color.parseColor(this.d));
                String str2 = this.e;
                com.smartdigimkt.o2.a.a(textView, 1, 12, str2, str2);
                if (i2 == 2 && (layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams()) != null) {
                    int iJ = v.j(context);
                    int iA = v.a(context, 10.0f);
                    layoutParams.setMargins(iA, iA, iJ, iA);
                }
                textView.setVisibility(0);
                textView.setOnClickListener(new e(map));
                this.i = new f(textView, map);
                com.smartdigimkt.p2.b bVarA = new com.smartdigimkt.p2.b().b(j2 * 1000).a(1000L).a(this.i);
                this.a = bVarA;
                bVarA.c();
            }
            ImageView imageView = (ImageView) view.findViewById(a("sdm_iv_link"));
            if (dVar == null) {
                return;
            }
            if (dVar.W() != null) {
                dVar.W().h("");
            }
            if (imageView != null) {
                v.a(imageView, dVar, view.getContext(), true);
            }
        }
    }

    private void a(String str, ImageView imageView) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        a(imageView, str, -1);
    }

    private void a(ImageView imageView, String str, int i2) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        com.smartdigimkt.f0.b.a(imageView.getContext()).a(str, new j(i2, imageView));
    }

    private void a(String str, ImageView imageView, com.smartdigimkt.c2.c cVar, View view) {
        com.smartdigimkt.f0.b.a(imageView.getContext()).a(str, new C0840a(imageView, str, cVar, view));
        try {
            Bitmap bitmapA = a();
            if (bitmapA == null || bitmapA.isRecycled()) {
                return;
            }
            b(cVar, view);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    private void a(ListView listView, com.smartdigimkt.c2.c cVar) {
        if (listView == null || cVar == null) {
            return;
        }
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) listView.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.height = -1;
            float fL = (cVar.l() - v.a(com.smartdigimkt.m6.b.p().k(), 720.0f)) / 2.0f;
            int iA = v.a(com.smartdigimkt.m6.b.p().k(), 10.0f);
            int i2 = (int) fL;
            layoutParams.setMargins(iA, i2, iA, i2);
            listView.setLayoutParams(layoutParams);
        } catch (Exception e2) {
            e2.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map map, List<com.smartdigimkt.x.d> list, int i2) {
        if (map == null || list == null || list.size() <= 1) {
            return;
        }
        if (map.containsKey(com.smartdigimkt.d2.a.F) && (map.get(com.smartdigimkt.d2.a.F) instanceof com.smartdigimkt.i2.d)) {
            com.smartdigimkt.i2.d dVar = (com.smartdigimkt.i2.d) map.get(com.smartdigimkt.d2.a.F);
            if (dVar != null) {
                dVar.a(list.get(i2));
            }
            b();
            return;
        }
        if (map.containsKey(com.smartdigimkt.d2.a.G) && (map.get(com.smartdigimkt.d2.a.G) instanceof com.smartdigimkt.i2.c)) {
            com.smartdigimkt.i2.c cVar = (com.smartdigimkt.i2.c) map.get(com.smartdigimkt.d2.a.G);
            if (cVar != null) {
                cVar.a(list.get(i2), i2);
            }
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map map) {
        if (map != null) {
            try {
                if (map.containsKey(com.smartdigimkt.d2.a.G) && (map.get(com.smartdigimkt.d2.a.G) instanceof com.smartdigimkt.i2.c)) {
                    ((com.smartdigimkt.i2.c) map.get(com.smartdigimkt.d2.a.G)).close();
                    b();
                }
            } catch (Exception e2) {
                e2.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.smartdigimkt.c2.c cVar, View view) {
        Map<String, Bitmap> map = this.b;
        if (map == null || map.size() <= 1) {
            return;
        }
        new com.smartdigimkt.l2.b().a(this.b, cVar, view);
    }

    private int a(String str) {
        return k.a(com.smartdigimkt.m6.b.p().k(), str, "id");
    }

    private Bitmap a() {
        Bitmap bitmapCreateBitmap = null;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_4444);
            bitmapCreateBitmap.eraseColor(Color.parseColor(this.g));
            return bitmapCreateBitmap;
        } catch (Exception e2) {
            if (com.smartdigimkt.b.b.a) {
                e2.printStackTrace();
            }
            return bitmapCreateBitmap;
        }
    }
}
