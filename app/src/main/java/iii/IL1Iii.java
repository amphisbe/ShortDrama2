package III;

import LIIiL.lIiI;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.R$style;
import com.luck.picture.lib.adapter.PictureAlbumAdapter;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import java.util.List;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IL1Iii extends PopupWindow {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public RecyclerView f21201I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f21202IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public View f21203ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public int f21204Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f162IL = false;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public IL f163IiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public lLi1LL f164iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public PictureAlbumAdapter f165lLi1LL;

    public class I1I implements Runnable {
        public I1I() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IL1Iii.super.dismiss();
            IL1Iii.this.f162IL = false;
        }
    }

    /* JADX INFO: renamed from: III.IL1Iii$IL1Iii, reason: collision with other inner class name */
    public class ViewOnClickListenerC0003IL1Iii implements View.OnClickListener {
        public ViewOnClickListenerC0003IL1Iii() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            IL1Iii.this.dismiss();
        }
    }

    public class ILil implements View.OnClickListener {
        public ILil() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (lIiI.ILil()) {
                IL1Iii.this.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: III.IL1Iii$I丨L, reason: invalid class name */
    public interface IL {
        void IL1Iii();

        void ILil();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL1Iii m223IL(Context context, lLi1LL lli1ll) {
        return new IL1Iii(context, lli1ll);
    }

    public void I1I(List list) {
        this.f165lLi1LL.m7104IL(list);
        this.f165lLi1LL.notifyDataSetChanged();
        this.f21201I1I.getLayoutParams().height = list.size() > 8 ? this.f21204Ilil : -2;
    }

    public void Ilil() {
        List listIlil = this.f165lLi1LL.Ilil();
        for (int i = 0; i < listIlil.size(); i++) {
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) listIlil.get(i);
            localMediaFolder.llliI(false);
            this.f165lLi1LL.notifyItemChanged(i);
            for (int i2 = 0; i2 < this.f164iILLL1.m1107iILLL1(); i2++) {
                if (TextUtils.equals(localMediaFolder.m7259L11I(), ((LocalMedia) this.f164iILLL1.m1105IiL().get(i2)).m72551()) || localMediaFolder.IL1Iii() == -1) {
                    localMediaFolder.llliI(true);
                    this.f165lLi1LL.notifyItemChanged(i);
                    break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public LocalMediaFolder m224IiL(int i) {
        if (this.f165lLi1LL.Ilil().size() <= 0 || i >= this.f165lLi1LL.Ilil().size()) {
            return null;
        }
        return (LocalMediaFolder) this.f165lLi1LL.Ilil().get(i);
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public int m225L11I() {
        return this.f165lLi1LL.Ilil().size();
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (this.f162IL) {
            return;
        }
        this.f21203ILil.setAlpha(0.0f);
        IL il2 = this.f163IiL;
        if (il2 != null) {
            il2.ILil();
        }
        this.f162IL = true;
        this.f21203ILil.post(new I1I());
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List m227lLi1LL() {
        return this.f165lLi1LL.Ilil();
    }

    public void setOnIBridgeAlbumWidget(LliLiLl.IL1Iii iL1Iii) {
        this.f165lLi1LL.setOnIBridgeAlbumWidget(iL1Iii);
    }

    public void setOnPopupWindowStatusListener(IL il2) {
        this.f163IiL = il2;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final void m228il() {
        this.f21204Ilil = (int) (((double) LIIiL.lLi1LL.m1935iILLL1(this.f21202IL1Iii)) * 0.6d);
        this.f21201I1I = (RecyclerView) getContentView().findViewById(R$id.folder_list);
        this.f21203ILil = getContentView().findViewById(R$id.rootViewBg);
        this.f21201I1I.setLayoutManager(new WrapContentLinearLayoutManager(this.f21202IL1Iii));
        PictureAlbumAdapter pictureAlbumAdapter = new PictureAlbumAdapter(this.f164iILLL1);
        this.f165lLi1LL = pictureAlbumAdapter;
        this.f21201I1I.setAdapter(pictureAlbumAdapter);
        this.f21203ILil.setOnClickListener(new ViewOnClickListenerC0003IL1Iii());
        getContentView().findViewById(R$id.rootView).setOnClickListener(new ILil());
    }

    public IL1Iii(Context context, lLi1LL lli1ll) {
        this.f21202IL1Iii = context;
        this.f164iILLL1 = lli1ll;
        setContentView(LayoutInflater.from(context).inflate(R$layout.ps_window_folder, (ViewGroup) null));
        setWidth(-1);
        setHeight(-2);
        setAnimationStyle(R$style.PictureThemeWindowStyle);
        setFocusable(true);
        setOutsideTouchable(true);
        update();
        m228il();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public int m226iILLL1() {
        if (m225L11I() <= 0) {
            return 0;
        }
        return m224IiL(0).m7264il();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        if (m227lLi1LL() != null && m227lLi1LL().size() != 0) {
            if (lIiI.I1I()) {
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                showAtLocation(view, 0, 0, iArr[1] + view.getHeight());
            } else {
                super.showAsDropDown(view);
            }
            this.f162IL = false;
            IL il2 = this.f163IiL;
            if (il2 != null) {
                il2.IL1Iii();
            }
            this.f21203ILil.animate().alpha(1.0f).setDuration(250L).setStartDelay(250L).start();
            Ilil();
        }
    }
}
