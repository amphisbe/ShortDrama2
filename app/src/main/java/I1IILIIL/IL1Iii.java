package I1IILIIL;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.example.mvvm.R$id;
import com.example.mvvm.R$layout;
import com.example.mvvm.R$style;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL1Iii extends Dialog {

    /* JADX INFO: renamed from: I1IILIIL.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public static class C0001IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public Context f21041IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public String f21042ILil;

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public boolean f21040I1I = false;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public boolean f41IL = false;

        /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
        public boolean f21043Ilil = false;

        public C0001IL1Iii I1I(boolean z) {
            this.f41IL = z;
            return this;
        }

        public IL1Iii IL1Iii() {
            View viewInflate = LayoutInflater.from(this.f21041IL1Iii).inflate(R$layout.dialog_loading_layout, (ViewGroup) null);
            IL1Iii iL1Iii = new IL1Iii(this.f21041IL1Iii, R$style.MyDialogStyle);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tipTextView);
            if (this.f21040I1I) {
                textView.setText(this.f21042ILil);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            iL1Iii.setContentView(viewInflate);
            iL1Iii.setCancelable(this.f41IL);
            iL1Iii.setCanceledOnTouchOutside(this.f21043Ilil);
            return iL1Iii;
        }

        public C0001IL1Iii ILil(boolean z) {
            this.f21043Ilil = z;
            return this;
        }

        public C0001IL1Iii Ilil(boolean z) {
            this.f21040I1I = z;
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public C0001IL1Iii m59IL(String str) {
            this.f21042ILil = str;
            return this;
        }

        public C0001IL1Iii(Context context) {
            this.f21041IL1Iii = context;
        }
    }

    public IL1Iii(Context context, int i) {
        super(context, i);
    }
}
