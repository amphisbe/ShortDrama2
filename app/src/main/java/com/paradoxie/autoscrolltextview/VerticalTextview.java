package com.paradoxie.autoscrolltextview;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class VerticalTextview extends TextSwitcher implements ViewSwitcher.ViewFactory {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Context f13864IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f13865L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public ArrayList f29115LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public I1I f13866LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public Handler f13867iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public float f13868ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f13869lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f13870;

    public interface I1I {
        void IL1Iii(int i);
    }

    public class IL1Iii extends Handler {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ long f29116IL1Iii;

        public IL1Iii(long j) {
            this.f29116IL1Iii = j;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                VerticalTextview.this.f13867iI1iI.removeMessages(0);
            } else {
                if (VerticalTextview.this.f29115LLL.size() > 0) {
                    VerticalTextview.I1I(VerticalTextview.this);
                    VerticalTextview verticalTextview = VerticalTextview.this;
                    verticalTextview.setText((CharSequence) verticalTextview.f29115LLL.get(VerticalTextview.this.f13869lliiI1 % VerticalTextview.this.f29115LLL.size()));
                }
                VerticalTextview.this.f13867iI1iI.sendEmptyMessageDelayed(0, this.f29116IL1Iii);
            }
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VerticalTextview.this.f13866LlIl == null || VerticalTextview.this.f29115LLL.size() <= 0 || VerticalTextview.this.f13869lliiI1 == -1) {
                return;
            }
            VerticalTextview.this.f13866LlIl.IL1Iii(VerticalTextview.this.f13869lliiI1 % VerticalTextview.this.f29115LLL.size());
        }
    }

    public VerticalTextview(Context context) {
        this(context, null);
        this.f13864IIiI = context;
    }

    public static /* synthetic */ int I1I(VerticalTextview verticalTextview) {
        int i = verticalTextview.f13869lliiI1;
        verticalTextview.f13869lliiI1 = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m8902IiL() {
        this.f13867iI1iI.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8903iILLL1() {
        this.f13867iI1iI.sendEmptyMessage(0);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m8904lLi1LL(float f, int i, int i2) {
        this.f13868ill = f;
        this.f13870 = i;
        this.f13865L11 = i2;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        TextView textView = new TextView(this.f13864IIiI);
        textView.setGravity(19);
        textView.setMaxLines(1);
        int i = this.f13870;
        textView.setPadding(i, i, i, i);
        textView.setTextColor(this.f13865L11);
        textView.setTextSize(this.f13868ill);
        textView.setClickable(true);
        textView.setOnClickListener(new ILil());
        return textView;
    }

    public void setOnItemClickListener(I1I i1i) {
        this.f13866LlIl = i1i;
    }

    public void setTextList(ArrayList<String> arrayList) {
        this.f29115LLL.clear();
        this.f29115LLL.addAll(arrayList);
        this.f13869lliiI1 = -1;
    }

    public void setTextStillTime(long j) {
        this.f13867iI1iI = new IL1Iii(j);
    }

    public VerticalTextview(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13868ill = 16.0f;
        this.f13870 = 5;
        this.f13865L11 = ViewCompat.MEASURED_STATE_MASK;
        this.f13869lliiI1 = -1;
        this.f13864IIiI = context;
        this.f29115LLL = new ArrayList();
    }

    public void setAnimTime(long j) {
        setFactory(this);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, j, 0.0f);
        translateAnimation.setDuration(j);
        translateAnimation.setInterpolator(new AccelerateInterpolator());
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, -j);
        translateAnimation2.setDuration(j);
        translateAnimation2.setInterpolator(new AccelerateInterpolator());
        setInAnimation(translateAnimation);
        setOutAnimation(translateAnimation2);
    }
}
