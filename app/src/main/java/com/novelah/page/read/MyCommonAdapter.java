package com.novelah.page.read;

import android.content.Context;
import android.view.LayoutInflater;
import com.zhy.adapter.recyclerview.MultiItemTypeAdapter;
import com.zhy.adapter.recyclerview.base.ViewHolder;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class MyCommonAdapter<T> extends MultiItemTypeAdapter<T> {
    private boolean isAscendingOrder;
    private boolean isDay;
    protected Context mContext;
    protected List<T> mDatas;
    protected LayoutInflater mInflater;
    protected int mLayoutId;
    protected int selectPosition;

    public class IL1Iii implements p072L1ILII.IL1Iii {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ int f9341ill;

        @Override // p072L1ILII.IL1Iii
        public boolean IL1Iii(Object obj, int i) {
            return true;
        }

        public IL1Iii(int i) {
            this.f9341ill = i;
        }

        @Override // p072L1ILII.IL1Iii
        public int I1I() {
            return this.f9341ill;
        }

        @Override // p072L1ILII.IL1Iii
        public void ILil(ViewHolder viewHolder, Object obj, int i) {
            MyCommonAdapter.this.convert(viewHolder, obj, i);
        }
    }

    public abstract void convert(ViewHolder viewHolder, Object obj, int i);

    public int getSelectPosition() {
        return this.selectPosition;
    }

    public boolean isAscendingOrder() {
        return this.isAscendingOrder;
    }

    public boolean isDay() {
        return this.isDay;
    }

    public void setAscendingOrder(boolean z) {
        this.isAscendingOrder = z;
    }

    public void setDay(boolean z) {
        this.isDay = z;
    }

    public void setSelectPosition(int i) {
        this.selectPosition = i;
    }

    public MyCommonAdapter(Context context, int i, List list) {
        super(context, list);
        this.isDay = true;
        this.isAscendingOrder = true;
        this.selectPosition = -1;
        this.mContext = context;
        this.mInflater = LayoutInflater.from(context);
        this.mLayoutId = i;
        this.mDatas = list;
        addItemViewDelegate(new IL1Iii(i));
    }
}
