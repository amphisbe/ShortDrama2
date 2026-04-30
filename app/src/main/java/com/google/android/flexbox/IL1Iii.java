package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public interface IL1Iii {
    int I1I(int i, int i2, int i3);

    void IL1Iii(View view, int i, int i2, ILil iLil);

    View ILil(int i);

    View Ilil(int i);

    /* JADX INFO: renamed from: I丨L */
    int mo5534IL(View view);

    /* JADX INFO: renamed from: I丨iL */
    void mo5535IiL(ILil iLil);

    /* JADX INFO: renamed from: L丨1丨1丨I */
    void mo5537L11I(int i, View view);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<ILil> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    /* JADX INFO: renamed from: iI丨LLL1 */
    int mo5539iILLL1(int i, int i2, int i3);

    /* JADX INFO: renamed from: l丨Li1LL */
    int mo5543lLi1LL(View view, int i, int i2);

    void setFlexLines(List<ILil> list);

    /* JADX INFO: renamed from: 丨il */
    boolean mo5544il();
}
