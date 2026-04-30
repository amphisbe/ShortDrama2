package p030IIiI;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: I丨Ii丨I.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public RecyclerView.LayoutManager f21907IL1Iii;

    public void I11li1(RecyclerView.SmoothScroller smoothScroller) {
        this.f21907IL1Iii.startSmoothScroll(smoothScroller);
    }

    public void I1I(View view, RecyclerView.Recycler recycler) {
        this.f21907IL1Iii.detachAndScrapView(view, recycler);
    }

    public void IL1Iii(View view) {
        this.f21907IL1Iii.attachView(view);
    }

    public void ILil(RecyclerView.Recycler recycler) {
        this.f21907IL1Iii.detachAndScrapAttachedViews(recycler);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public void m1157ILl(View view, int i, int i2, int i3, int i4) {
        this.f21907IL1Iii.layoutDecoratedWithMargins(view, i, i2, i3, i4);
    }

    public View Ilil(int i) {
        return this.f21907IL1Iii.getChildAt(i);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m1158IL(View view) {
        this.f21907IL1Iii.detachView(view);
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m1159IiL() {
        return this.f21907IL1Iii.getItemCount();
    }

    public void Lil(int i) {
        this.f21907IL1Iii.offsetChildrenHorizontal(i);
    }

    public void LlLI1(int i) {
        this.f21907IL1Iii.offsetChildrenVertical(i);
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int m1160Ll1(View view) {
        return this.f21907IL1Iii.getPosition(view);
    }

    public void iIi1(RecyclerView.Recycler recycler) {
        this.f21907IL1Iii.removeAndRecycleAllViews(recycler);
    }

    public void iIlLiL() {
        this.f21907IL1Iii.requestLayout();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m1162iILLL1() {
        return this.f21907IL1Iii.getHeight();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m1163lIiI() {
        return this.f21907IL1Iii.getWidth();
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m1164lIlii() {
        this.f21907IL1Iii.removeAllViews();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m1166lLi1LL() {
        return this.f21907IL1Iii.getChildCount();
    }

    public iILLL1(RecyclerView.LayoutManager layoutManager) {
        this.f21907IL1Iii = layoutManager;
    }

    public int ILL(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return this.f21907IL1Iii.getDecoratedMeasuredWidth(view) + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public View m1161L11I(int i, RecyclerView.Recycler recycler) {
        View viewForPosition = recycler.getViewForPosition(i);
        this.f21907IL1Iii.addView(viewForPosition);
        this.f21907IL1Iii.measureChildWithMargins(viewForPosition, 0, 0);
        return viewForPosition;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public void m1165llL1ii(View view, RecyclerView.Recycler recycler) {
        recycler.recycleView(view);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public int m1167il(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return this.f21907IL1Iii.getDecoratedMeasuredHeight(view) + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }
}
