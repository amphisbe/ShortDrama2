package com.zhy.adapter.recyclerview.base;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public View f29431I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public SparseArray f29432ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Context f14450IL;

    public static ViewHolder IL1Iii(Context context, View view) {
        return new ViewHolder(context, view);
    }

    public View getConvertView() {
        return this.f29431I1I;
    }

    public View getView(int i) {
        View view = (View) this.f29432ILil.get(i);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.f29431I1I.findViewById(i);
        this.f29432ILil.put(i, viewFindViewById);
        return viewFindViewById;
    }

    public ViewHolder(Context context, View view) {
        super(view);
        this.f14450IL = context;
        this.f29431I1I = view;
        this.f29432ILil = new SparseArray();
    }

    public static ViewHolder ILil(Context context, ViewGroup viewGroup, int i) {
        return new ViewHolder(context, LayoutInflater.from(context).inflate(i, viewGroup, false));
    }

    public ViewHolder I1I(int i, int i2) {
        getView(i).setBackgroundResource(i2);
        return this;
    }

    public ViewHolder Ilil(int i, String str) {
        ((TextView) getView(i)).setText(str);
        return this;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public ViewHolder m9283IL(int i, View.OnClickListener onClickListener) {
        getView(i).setOnClickListener(onClickListener);
        return this;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public ViewHolder m9284iILLL1(int i, boolean z) {
        int i2;
        View view = getView(i);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
        return this;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public ViewHolder m9285lLi1LL(int i, int i2) {
        ((TextView) getView(i)).setTextColor(this.f14450IL.getResources().getColor(i2));
        return this;
    }
}
