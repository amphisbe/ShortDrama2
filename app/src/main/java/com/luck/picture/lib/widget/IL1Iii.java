package com.luck.picture.lib.widget;

import com.luck.picture.lib.widget.SlideSelectTouchListener;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IL1Iii implements SlideSelectTouchListener.ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final InterfaceC0506IL1Iii f27653IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public HashSet f27654ILil;

    /* JADX INFO: renamed from: com.luck.picture.lib.widget.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public interface InterfaceC0506IL1Iii {
        void IL1Iii(int i, int i2, boolean z, boolean z2);

        Set<Integer> getSelection();
    }

    @Override // com.luck.picture.lib.widget.SlideSelectTouchListener.ILil
    public void I1I(int i) {
        this.f27654ILil = null;
    }

    @Override // com.luck.picture.lib.widget.SlideSelectTouchListener.ILil
    public void IL1Iii(int i) {
        this.f27654ILil = new HashSet();
        Set<Integer> selection = this.f27653IL1Iii.getSelection();
        if (selection != null) {
            this.f27654ILil.addAll(selection);
        }
        this.f27654ILil.contains(Integer.valueOf(i));
        this.f27653IL1Iii.IL1Iii(i, i, !this.f27654ILil.contains(Integer.valueOf(i)), true);
    }

    @Override // com.luck.picture.lib.widget.SlideSelectTouchListener.I1I
    public void ILil(int i, int i2, boolean z) {
        while (i <= i2) {
            m7295IL(i, i, z != this.f27654ILil.contains(Integer.valueOf(i)));
            i++;
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m7295IL(int i, int i2, boolean z) {
        this.f27653IL1Iii.IL1Iii(i, i2, z, false);
    }

    public IL1Iii(InterfaceC0506IL1Iii interfaceC0506IL1Iii) {
        this.f27653IL1Iii = interfaceC0506IL1Iii;
    }
}
