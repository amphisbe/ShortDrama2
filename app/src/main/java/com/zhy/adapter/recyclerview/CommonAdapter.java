package com.zhy.adapter.recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class CommonAdapter<T> extends MultiItemTypeAdapter<T> {
    protected Context mContext;
    protected List<T> mDatas;
    protected LayoutInflater mInflater;
    protected int mLayoutId;

    public class IL1Iii implements p072L1ILII.IL1Iii {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f14444ill;

        @Override // p072L1ILII.IL1Iii
        public boolean IL1Iii(Object obj, int i) {
            return true;
        }

        public IL1Iii(int i) {
            this.f14444ill = i;
        }

        @Override // p072L1ILII.IL1Iii
        public int I1I() {
            return this.f14444ill;
        }

        @Override // p072L1ILII.IL1Iii
        public void ILil(ViewHolder viewHolder, Object obj, int i) {
            CommonAdapter.this.convert(viewHolder, obj, i);
        }
    }

    public abstract void convert(ViewHolder viewHolder, Object obj, int i);

    public CommonAdapter(Context context, int i, List list) {
        super(context, list);
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.mLayoutId = i;
        this.mDatas = list;
        addItemViewDelegate(new IL1Iii(i));
    }
}
