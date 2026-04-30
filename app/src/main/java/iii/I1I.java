package III;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$style;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class I1I extends Dialog implements View.OnClickListener {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final TextView f160ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final TextView f161;

    public interface IL1Iii {
    }

    public void setOnDialogClickListener(IL1Iii iL1Iii) {
    }

    public I1I(Context context, String str) {
        super(context, R$style.Picture_Theme_Dialog);
        setContentView(R$layout.ps_remind_dialog);
        TextView textView = (TextView) findViewById(R$id.btnOk);
        this.f160ill = textView;
        TextView textView2 = (TextView) findViewById(R$id.tv_content);
        this.f161 = textView2;
        textView2.setText(str);
        textView.setOnClickListener(this);
        ILil();
    }

    public static I1I IL1Iii(Context context, String str) {
        return new I1I(context, str);
    }

    public final void ILil() {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -2;
        attributes.height = -2;
        attributes.gravity = 17;
        getWindow().setWindowAnimations(R$style.PictureThemeDialogWindowStyle);
        getWindow().setAttributes(attributes);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R$id.btnOk) {
            dismiss();
        }
    }
}
