package com.zhy.view.flowlayout;

import android.view.View;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class IL1Iii {

    @Deprecated
    private HashSet<Integer> mCheckedPosList = new HashSet<>();
    private InterfaceC1022IL1Iii mOnDataChangedListener;
    private List<Object> mTagDatas;

    /* JADX INFO: renamed from: com.zhy.view.flowlayout.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public interface InterfaceC1022IL1Iii {
        void IL1Iii();
    }

    public abstract View getView(FlowLayout flowLayout, int i, Object obj);

    public void onSelected(int i, View view) {
    }

    public boolean setSelected(int i, Object obj) {
        return false;
    }

    @Deprecated
    public void setSelectedList(int... iArr) {
        HashSet hashSet = new HashSet();
        for (int i : iArr) {
            hashSet.add(Integer.valueOf(i));
        }
        setSelectedList(hashSet);
    }

    public void unSelected(int i, View view) {
    }

    public int getCount() {
        List<Object> list = this.mTagDatas;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Object getItem(int i) {
        return this.mTagDatas.get(i);
    }

    @Deprecated
    public HashSet<Integer> getPreCheckedList() {
        return this.mCheckedPosList;
    }

    public void notifyDataChanged() {
        InterfaceC1022IL1Iii interfaceC1022IL1Iii = this.mOnDataChangedListener;
        if (interfaceC1022IL1Iii != null) {
            interfaceC1022IL1Iii.IL1Iii();
        }
    }

    public void setOnDataChangedListener(InterfaceC1022IL1Iii interfaceC1022IL1Iii) {
        this.mOnDataChangedListener = interfaceC1022IL1Iii;
    }

    public IL1Iii(List list) {
        this.mTagDatas = list;
    }

    @Deprecated
    public void setSelectedList(Set<Integer> set) {
        this.mCheckedPosList.clear();
        if (set != null) {
            this.mCheckedPosList.addAll(set);
        }
        notifyDataChanged();
    }
}
