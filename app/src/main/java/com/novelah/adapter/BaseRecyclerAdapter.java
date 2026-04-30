package com.novelah.adapter;

import android.content.Context;
import com.zhy.adapter.recyclerview.MultiItemTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class BaseRecyclerAdapter<T> extends MultiItemTypeAdapter<T> {
    public BaseRecyclerAdapter(Context context, List list) {
        super(context, list);
    }
}
