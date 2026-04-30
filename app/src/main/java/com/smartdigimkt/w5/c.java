package com.smartdigimkt.w5;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class c {
    protected Context a;
    protected com.smartdigimkt.w6.f b;
    protected com.smartdigimkt.v6.a c;
    protected ViewGroup d;
    protected int e;
    RelativeLayout f;
    View g;
    protected a h;

    public interface a {
        void a(int i, int i2);
    }

    public interface b extends a {
        void a();

        void a(long j);

        void b();
    }

    public abstract void a();

    public abstract void a(int i, Map<String, Object> map);

    public void a(Context context, com.smartdigimkt.w6.f fVar, com.smartdigimkt.v6.a aVar, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, a aVar2) {
        this.a = context;
        this.b = fVar;
        this.c = aVar;
        this.d = viewGroup;
        this.e = i;
        this.h = aVar2;
        this.f = relativeLayout;
        this.g = view;
    }

    public boolean a(Map<String, Object> map) {
        Object obj;
        if (map == null || (obj = map.get("key_has_endcard_improve")) == null || !(obj instanceof Boolean)) {
            return false;
        }
        return ((Boolean) obj).booleanValue();
    }
}
