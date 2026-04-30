package com.novelah.widget.dialog;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class BaseFragmentAdapter extends FragmentPagerAdapter {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public List f13356ill;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f13356ill.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return (Fragment) this.f13356ill.get(i);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public long getItemId(int i) {
        return ((Fragment) this.f13356ill.get(i)).hashCode();
    }

    public BaseFragmentAdapter(List list, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.f13356ill = list;
    }
}
