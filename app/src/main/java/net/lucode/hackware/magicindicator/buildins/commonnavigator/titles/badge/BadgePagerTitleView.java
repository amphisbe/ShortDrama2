package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.badge;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import p1951LI.IL1Iii;
import p253lIL.IL;
import p253lIL.ILil;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class BadgePagerTitleView extends FrameLayout implements ILil {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public IL1Iii f18096IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public boolean f18097L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public IL1Iii f18098LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public IL f18099ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public View f18100;

    @Override // p253lIL.IL
    public void I1I(int i, int i2) {
        IL il2 = this.f18099ill;
        if (il2 != null) {
            il2.I1I(i, i2);
        }
        if (this.f18097L11) {
            setBadgeView(null);
        }
    }

    @Override // p253lIL.IL
    public void IL1Iii(int i, int i2, float f, boolean z) {
        IL il2 = this.f18099ill;
        if (il2 != null) {
            il2.IL1Iii(i, i2, f, z);
        }
    }

    @Override // p253lIL.IL
    public void ILil(int i, int i2) {
        IL il2 = this.f18099ill;
        if (il2 != null) {
            il2.ILil(i, i2);
        }
    }

    @Override // p253lIL.IL
    /* JADX INFO: renamed from: I丨L */
    public void mo8439IL(int i, int i2, float f, boolean z) {
        IL il2 = this.f18099ill;
        if (il2 != null) {
            il2.mo8439IL(i, i2, f, z);
        }
    }

    public View getBadgeView() {
        return this.f18100;
    }

    @Override // p253lIL.ILil
    public int getContentBottom() {
        IL il2 = this.f18099ill;
        return il2 instanceof ILil ? ((ILil) il2).getContentBottom() : getBottom();
    }

    @Override // p253lIL.ILil
    public int getContentLeft() {
        return this.f18099ill instanceof ILil ? getLeft() + ((ILil) this.f18099ill).getContentLeft() : getLeft();
    }

    @Override // p253lIL.ILil
    public int getContentRight() {
        return this.f18099ill instanceof ILil ? getLeft() + ((ILil) this.f18099ill).getContentRight() : getRight();
    }

    @Override // p253lIL.ILil
    public int getContentTop() {
        IL il2 = this.f18099ill;
        return il2 instanceof ILil ? ((ILil) il2).getContentTop() : getTop();
    }

    public IL getInnerPagerTitleView() {
        return this.f18099ill;
    }

    public IL1Iii getXBadgeRule() {
        return this.f18098LlIl;
    }

    public IL1Iii getYBadgeRule() {
        return this.f18096IIiI;
    }

    public void setAutoCancelBadge(boolean z) {
        this.f18097L11 = z;
    }

    public void setBadgeView(View view) {
        if (this.f18100 == view) {
            return;
        }
        this.f18100 = view;
        removeAllViews();
        if (this.f18099ill instanceof View) {
            addView((View) this.f18099ill, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.f18100 != null) {
            addView(this.f18100, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public void setInnerPagerTitleView(IL il2) {
        if (this.f18099ill == il2) {
            return;
        }
        this.f18099ill = il2;
        removeAllViews();
        if (this.f18099ill instanceof View) {
            addView((View) this.f18099ill, new FrameLayout.LayoutParams(-1, -1));
        }
        if (this.f18100 != null) {
            addView(this.f18100, new FrameLayout.LayoutParams(-2, -2));
        }
    }

    public void setXBadgeRule(IL1Iii iL1Iii) {
        BadgeAnchor badgeAnchorIL1Iii;
        if (iL1Iii != null && (badgeAnchorIL1Iii = iL1Iii.IL1Iii()) != BadgeAnchor.LEFT && badgeAnchorIL1Iii != BadgeAnchor.RIGHT && badgeAnchorIL1Iii != BadgeAnchor.CONTENT_LEFT && badgeAnchorIL1Iii != BadgeAnchor.CONTENT_RIGHT && badgeAnchorIL1Iii != BadgeAnchor.CENTER_X && badgeAnchorIL1Iii != BadgeAnchor.LEFT_EDGE_CENTER_X && badgeAnchorIL1Iii != BadgeAnchor.RIGHT_EDGE_CENTER_X) {
            throw new IllegalArgumentException("x badge rule is wrong.");
        }
        this.f18098LlIl = iL1Iii;
    }

    public void setYBadgeRule(IL1Iii iL1Iii) {
        BadgeAnchor badgeAnchorIL1Iii;
        if (iL1Iii != null && (badgeAnchorIL1Iii = iL1Iii.IL1Iii()) != BadgeAnchor.TOP && badgeAnchorIL1Iii != BadgeAnchor.BOTTOM && badgeAnchorIL1Iii != BadgeAnchor.CONTENT_TOP && badgeAnchorIL1Iii != BadgeAnchor.CONTENT_BOTTOM && badgeAnchorIL1Iii != BadgeAnchor.CENTER_Y && badgeAnchorIL1Iii != BadgeAnchor.TOP_EDGE_CENTER_Y && badgeAnchorIL1Iii != BadgeAnchor.BOTTOM_EDGE_CENTER_Y) {
            throw new IllegalArgumentException("y badge rule is wrong.");
        }
        this.f18096IIiI = iL1Iii;
    }

    public BadgePagerTitleView(Context context) {
        super(context);
        this.f18097L11 = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Object obj = this.f18099ill;
        if ((obj instanceof View) && this.f18100 != null) {
            int[] iArr = new int[14];
            View view = (View) obj;
            iArr[0] = view.getLeft();
            iArr[1] = view.getTop();
            iArr[2] = view.getRight();
            iArr[3] = view.getBottom();
            IL il2 = this.f18099ill;
            if (il2 instanceof ILil) {
                ILil iLil = (ILil) il2;
                iArr[4] = iLil.getContentLeft();
                iArr[5] = iLil.getContentTop();
                iArr[6] = iLil.getContentRight();
                iArr[7] = iLil.getContentBottom();
            } else {
                for (int i5 = 4; i5 < 8; i5++) {
                    iArr[i5] = iArr[i5 - 4];
                }
            }
            iArr[8] = view.getWidth() / 2;
            iArr[9] = view.getHeight() / 2;
            iArr[10] = iArr[4] / 2;
            iArr[11] = iArr[5] / 2;
            int i6 = iArr[6];
            iArr[12] = i6 + ((iArr[2] - i6) / 2);
            int i7 = iArr[7];
            iArr[13] = i7 + ((iArr[3] - i7) / 2);
            IL1Iii iL1Iii = this.f18098LlIl;
            if (iL1Iii != null) {
                int iILil = iArr[iL1Iii.IL1Iii().ordinal()] + this.f18098LlIl.ILil();
                View view2 = this.f18100;
                view2.offsetLeftAndRight(iILil - view2.getLeft());
            }
            IL1Iii iL1Iii2 = this.f18096IIiI;
            if (iL1Iii2 != null) {
                int iILil2 = iArr[iL1Iii2.IL1Iii().ordinal()] + this.f18096IIiI.ILil();
                View view3 = this.f18100;
                view3.offsetTopAndBottom(iILil2 - view3.getTop());
            }
        }
    }
}
