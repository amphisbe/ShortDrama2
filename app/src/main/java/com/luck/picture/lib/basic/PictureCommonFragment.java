package com.luck.picture.lib.basic;

import LIIiL.AbstractC1255il;
import LIIiL.iIi1;
import LIIiL.llL1ii;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.luck.picture.lib.R$anim;
import com.luck.picture.lib.R$raw;
import com.luck.picture.lib.R$string;
import com.luck.picture.lib.dialog.PhotoItemSelectedDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.service.ForegroundService;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import liliiL1.IL1Iii;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public abstract class PictureCommonFragment extends Fragment {

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public Dialog f7916I1L11L;

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public Dialog f7917IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public Context f7918ILLIi;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public p052LLIl11l.IL1Iii f7919L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f27603LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public p026I1L.lLi1LL f7920LlIl;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public long f7921iI1iI;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public ILiL.I1I f7922ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public SoundPool f7923lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f7924 = 1;

    public class I1I {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ArrayList f27605IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ConcurrentHashMap f27606ILil;

        public I1I(ArrayList arrayList, ConcurrentHashMap concurrentHashMap) {
            this.f27605IL1Iii = arrayList;
            this.f27606ILil = concurrentHashMap;
        }
    }

    public class IL1Iii implements LliLiLl.ILil {
        public IL1Iii() {
        }

        @Override // LliLiLl.ILil
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public void IL1Iii(ArrayList arrayList) {
            PictureCommonFragment.this.m7196i11i(arrayList);
        }
    }

    public class ILL implements ILiL.I1I {
        public ILL() {
        }

        @Override // ILiL.I1I
        public void IL1Iii() {
            PictureCommonFragment.this.m7172LIll(ILiL.ILil.f21370ILil);
        }

        @Override // ILiL.I1I
        public void onGranted() {
            PictureCommonFragment.this.lI1I1();
        }
    }

    public class ILil {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ConcurrentHashMap f27610IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ArrayList f27611ILil;

        public ILil(ConcurrentHashMap concurrentHashMap, ArrayList arrayList) {
            this.f27610IL1Iii = concurrentHashMap;
            this.f27611ILil = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$I丨L, reason: invalid class name */
    public class IL extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final /* synthetic */ ArrayList f27612LLL;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ ConcurrentHashMap f7926lliiI1;

        /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$I丨L$IL1Iii */
        public class IL1Iii {
            public IL1Iii() {
            }
        }

        public IL(ConcurrentHashMap concurrentHashMap, ArrayList arrayList) {
            this.f7926lliiI1 = concurrentHashMap;
            this.f27612LLL = arrayList;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public ArrayList mo1902IL() {
            Iterator it = this.f7926lliiI1.entrySet().iterator();
            while (it.hasNext()) {
                LocalMedia localMedia = (LocalMedia) ((Map.Entry) it.next()).getValue();
                if (PictureCommonFragment.this.f7920LlIl.f21875LLL || TextUtils.isEmpty(localMedia.m7253())) {
                    PictureCommonFragment.this.f7920LlIl.getClass();
                    PictureCommonFragment.this.llI();
                    localMedia.m7240lIII();
                    localMedia.m7252lL();
                    new IL1Iii();
                    throw null;
                }
            }
            return this.f27612LLL;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(ArrayList arrayList) {
            liliiL1.IL1Iii.Ilil(this);
            PictureCommonFragment.this.m7202LLlI1(arrayList);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$I丨iL, reason: invalid class name */
    public class IiL implements LliLiLl.I1I {
        public IiL() {
        }

        @Override // LliLiLl.I1I
        public void IL1Iii(View view, int i) {
            if (i == 0) {
                PictureCommonFragment.this.f7920LlIl.getClass();
                PictureCommonFragment.this.ill1LI1l();
            } else {
                if (i != 1) {
                    return;
                }
                PictureCommonFragment.this.f7920LlIl.getClass();
                PictureCommonFragment.this.m7178iIl1il();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$Ll丨1, reason: invalid class name */
    public class Ll1 extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ Intent f7927lliiI1;

        public Ll1(Intent intent) {
            this.f7927lliiI1 = intent;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public LocalMedia mo1902IL() throws Throwable {
            String strM7175L1l = PictureCommonFragment.this.m7175L1l(this.f7927lliiI1);
            if (!TextUtils.isEmpty(strM7175L1l)) {
                PictureCommonFragment.this.f7920LlIl.f656LIl = strM7175L1l;
            }
            if (TextUtils.isEmpty(PictureCommonFragment.this.f7920LlIl.f656LIl)) {
                return null;
            }
            if (PictureCommonFragment.this.f7920LlIl.f21862IL1Iii == p026I1L.IL.ILil()) {
                PictureCommonFragment.this.iIlLiL();
            }
            PictureCommonFragment pictureCommonFragment = PictureCommonFragment.this;
            LocalMedia localMediaM7191lLi1LL = pictureCommonFragment.m7191lLi1LL(pictureCommonFragment.f7920LlIl.f656LIl);
            localMediaM7191lLi1LL.iI(true);
            return localMediaM7191lLi1LL;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(LocalMedia localMedia) {
            liliiL1.IL1Iii.Ilil(this);
            if (localMedia != null) {
                PictureCommonFragment.this.L1iI1(localMedia);
                PictureCommonFragment.this.mo6982lIII(localMedia);
            }
            PictureCommonFragment.this.f7920LlIl.f656LIl = "";
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$L丨1丨1丨I, reason: invalid class name */
    public class L11I implements PhotoItemSelectedDialog.IL1Iii {
        public L11I() {
        }

        @Override // com.luck.picture.lib.dialog.PhotoItemSelectedDialog.IL1Iii
        public void IL1Iii(boolean z, DialogInterface dialogInterface) {
            PictureCommonFragment pictureCommonFragment = PictureCommonFragment.this;
            if (pictureCommonFragment.f7920LlIl.f21865ILil && z) {
                pictureCommonFragment.mo7074LlLiLL();
            }
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$iI丨LLL1, reason: invalid class name */
    public class iILLL1 implements View.OnKeyListener {
        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            PictureCommonFragment.this.mo7074LlLiLL();
            return true;
        }

        public iILLL1() {
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$lIi丨I, reason: invalid class name */
    public class lIiI {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final /* synthetic */ ArrayList f27618IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ ConcurrentHashMap f27619ILil;

        public lIiI(ArrayList arrayList, ConcurrentHashMap concurrentHashMap) {
            this.f27618IL1Iii = arrayList;
            this.f27619ILil = concurrentHashMap;
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$l丨Li1LL, reason: invalid class name */
    public class lLi1LL extends IL1Iii.lLi1LL {

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final /* synthetic */ ArrayList f7929lliiI1;

        /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$l丨Li1LL$IL1Iii */
        public class IL1Iii {
            public IL1Iii() {
            }
        }

        public lLi1LL(ArrayList arrayList) {
            this.f7929lliiI1 = arrayList;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: ILL, reason: merged with bridge method [inline-methods] */
        public ArrayList mo1902IL() {
            if (this.f7929lliiI1.size() <= 0) {
                return this.f7929lliiI1;
            }
            PictureCommonFragment.this.f7920LlIl.getClass();
            PictureCommonFragment.this.llI();
            boolean z = PictureCommonFragment.this.f7920LlIl.f21875LLL;
            new IL1Iii();
            throw null;
        }

        @Override // liliiL1.IL1Iii.iILLL1
        /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo1904L11I(ArrayList arrayList) {
            liliiL1.IL1Iii.Ilil(this);
            PictureCommonFragment.this.m7202LLlI1(arrayList);
        }
    }

    /* JADX INFO: renamed from: com.luck.picture.lib.basic.PictureCommonFragment$丨il, reason: invalid class name and case insensitive filesystem */
    public class C2529il implements ILiL.I1I {
        public C2529il() {
        }

        @Override // ILiL.I1I
        public void IL1Iii() {
            PictureCommonFragment.this.m7172LIll(ILiL.ILil.f21370ILil);
        }

        @Override // ILiL.I1I
        public void onGranted() {
            PictureCommonFragment.this.LIlLi();
        }
    }

    /* JADX INFO: renamed from: I丨Ii, reason: contains not printable characters */
    public static String m7162IIi(Context context, String str, int i) {
        return p026I1L.I1I.m1091L11I(str) ? context.getString(R$string.ps_message_video_max_num, String.valueOf(i)) : p026I1L.I1I.m1088IL(str) ? context.getString(R$string.ps_message_audio_max_num, String.valueOf(i)) : context.getString(R$string.ps_message_max_num, String.valueOf(i));
    }

    public static void safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(Fragment p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean m7167ILl(LocalMedia localMedia, boolean z, String str, String str2, long j, long j2) {
        if (!p026I1L.I1I.ILL(str2, str)) {
            this.f7920LlIl.getClass();
            LII(getString(R$string.ps_rule));
            return true;
        }
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        long j3 = lli1ll.f7031;
        if (j3 > 0 && j > j3) {
            lli1ll.getClass();
            LII(getString(R$string.ps_select_max_size, LIIiL.Ll1.m1920lLi1LL(this.f7920LlIl.f7031)));
            return true;
        }
        long j4 = lli1ll.f664LlLLL;
        if (j4 > 0 && j < j4) {
            lli1ll.getClass();
            LII(getString(R$string.ps_select_min_size, LIIiL.Ll1.m1920lLi1LL(this.f7920LlIl.f664LlLLL)));
            return true;
        }
        if (p026I1L.I1I.m1091L11I(str)) {
            p026I1L.lLi1LL lli1ll2 = this.f7920LlIl;
            if (lli1ll2.f697il == 2) {
                int i = lli1ll2.f681lIiI;
                if (i <= 0) {
                    i = lli1ll2.f21864ILL;
                }
                lli1ll2.f681lIiI = i;
                if (!z) {
                    int iM1107iILLL1 = lli1ll2.m1107iILLL1();
                    p026I1L.lLi1LL lli1ll3 = this.f7920LlIl;
                    if (iM1107iILLL1 >= lli1ll3.f681lIiI) {
                        lli1ll3.getClass();
                        LII(m7162IIi(llI(), str, this.f7920LlIl.f681lIiI));
                        return true;
                    }
                }
            }
            if (!z && this.f7920LlIl.f21885iIlLiL > 0) {
                long jM1908L11I = LIIiL.IL.m1908L11I(j2);
                p026I1L.lLi1LL lli1ll4 = this.f7920LlIl;
                if (jM1908L11I < lli1ll4.f21885iIlLiL) {
                    lli1ll4.getClass();
                    LII(getString(R$string.ps_select_video_min_second, Integer.valueOf(this.f7920LlIl.f21885iIlLiL / 1000)));
                    return true;
                }
            }
            if (!z && this.f7920LlIl.f21882iIi1 > 0) {
                long jM1908L11I2 = LIIiL.IL.m1908L11I(j2);
                p026I1L.lLi1LL lli1ll5 = this.f7920LlIl;
                if (jM1908L11I2 > lli1ll5.f21882iIi1) {
                    lli1ll5.getClass();
                    LII(getString(R$string.ps_select_video_max_second, Integer.valueOf(this.f7920LlIl.f21882iIi1 / 1000)));
                    return true;
                }
            }
        } else if (p026I1L.I1I.m1088IL(str)) {
            p026I1L.lLi1LL lli1ll6 = this.f7920LlIl;
            if (lli1ll6.f697il == 2 && !z) {
                int size = lli1ll6.m1105IiL().size();
                p026I1L.lLi1LL lli1ll7 = this.f7920LlIl;
                if (size >= lli1ll7.f21864ILL) {
                    lli1ll7.getClass();
                    LII(m7162IIi(llI(), str, this.f7920LlIl.f21864ILL));
                    return true;
                }
            }
            if (!z && this.f7920LlIl.f21885iIlLiL > 0) {
                long jM1908L11I3 = LIIiL.IL.m1908L11I(j2);
                p026I1L.lLi1LL lli1ll8 = this.f7920LlIl;
                if (jM1908L11I3 < lli1ll8.f21885iIlLiL) {
                    lli1ll8.getClass();
                    LII(getString(R$string.ps_select_audio_min_second, Integer.valueOf(this.f7920LlIl.f21885iIlLiL / 1000)));
                    return true;
                }
            }
            if (!z && this.f7920LlIl.f21882iIi1 > 0) {
                long jM1908L11I4 = LIIiL.IL.m1908L11I(j2);
                p026I1L.lLi1LL lli1ll9 = this.f7920LlIl;
                if (jM1908L11I4 > lli1ll9.f21882iIi1) {
                    lli1ll9.getClass();
                    LII(getString(R$string.ps_select_audio_max_second, Integer.valueOf(this.f7920LlIl.f21882iIi1 / 1000)));
                    return true;
                }
            }
        } else {
            p026I1L.lLi1LL lli1ll10 = this.f7920LlIl;
            if (lli1ll10.f697il == 2 && !z) {
                int size2 = lli1ll10.m1105IiL().size();
                p026I1L.lLi1LL lli1ll11 = this.f7920LlIl;
                if (size2 >= lli1ll11.f21864ILL) {
                    lli1ll11.getClass();
                    LII(m7162IIi(llI(), str, this.f7920LlIl.f21864ILL));
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final boolean m7169IiL() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f697il == 2 && !lli1ll.f21865ILil) {
            if (lli1ll.f659LlIl) {
                ArrayList arrayListM1105IiL = lli1ll.m1105IiL();
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < arrayListM1105IiL.size(); i3++) {
                    if (p026I1L.I1I.m1091L11I(((LocalMedia) arrayListM1105IiL.get(i3)).m7252lL())) {
                        i2++;
                    } else {
                        i++;
                    }
                }
                p026I1L.lLi1LL lli1ll2 = this.f7920LlIl;
                int i4 = lli1ll2.f661Ll1;
                if (i4 > 0 && i < i4) {
                    lli1ll2.getClass();
                    LII(getString(R$string.ps_min_img_num, String.valueOf(this.f7920LlIl.f661Ll1)));
                    return true;
                }
                int i5 = lli1ll2.f649ILl;
                if (i5 > 0 && i2 < i5) {
                    lli1ll2.getClass();
                    LII(getString(R$string.ps_min_video_num, String.valueOf(this.f7920LlIl.f649ILl)));
                    return true;
                }
            } else {
                String strM1108lLi1LL = lli1ll.m1108lLi1LL();
                if (p026I1L.I1I.m1089IiL(strM1108lLi1LL)) {
                    p026I1L.lLi1LL lli1ll3 = this.f7920LlIl;
                    if (lli1ll3.f661Ll1 > 0) {
                        int iM1107iILLL1 = lli1ll3.m1107iILLL1();
                        p026I1L.lLi1LL lli1ll4 = this.f7920LlIl;
                        if (iM1107iILLL1 < lli1ll4.f661Ll1) {
                            lli1ll4.getClass();
                            LII(getString(R$string.ps_min_img_num, String.valueOf(this.f7920LlIl.f661Ll1)));
                            return true;
                        }
                    }
                }
                if (p026I1L.I1I.m1091L11I(strM1108lLi1LL)) {
                    p026I1L.lLi1LL lli1ll5 = this.f7920LlIl;
                    if (lli1ll5.f649ILl > 0) {
                        int iM1107iILLL12 = lli1ll5.m1107iILLL1();
                        p026I1L.lLi1LL lli1ll6 = this.f7920LlIl;
                        if (iM1107iILLL12 < lli1ll6.f649ILl) {
                            lli1ll6.getClass();
                            LII(getString(R$string.ps_min_video_num, String.valueOf(this.f7920LlIl.f649ILl)));
                            return true;
                        }
                    }
                }
                if (p026I1L.I1I.m1088IL(strM1108lLi1LL)) {
                    p026I1L.lLi1LL lli1ll7 = this.f7920LlIl;
                    if (lli1ll7.f21878Lil > 0) {
                        int iM1107iILLL13 = lli1ll7.m1107iILLL1();
                        p026I1L.lLi1LL lli1ll8 = this.f7920LlIl;
                        if (iM1107iILLL13 < lli1ll8.f21878Lil) {
                            lli1ll8.getClass();
                            LII(getString(R$string.ps_min_audio_num, String.valueOf(this.f7920LlIl.f21878Lil)));
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: LI丨l */
    public void mo7023LIl(LocalMedia localMedia) {
    }

    public void Liil1L1l(boolean z) {
    }

    /* JADX INFO: renamed from: L丨1l, reason: contains not printable characters */
    public String m7175L1l(Intent intent) {
        if (intent == null) {
            return null;
        }
        Uri data = (Uri) intent.getParcelableExtra("output");
        String str = this.f7920LlIl.f656LIl;
        boolean z = TextUtils.isEmpty(str) || p026I1L.I1I.I1I(str) || new File(str).exists();
        if ((this.f7920LlIl.f21862IL1Iii == p026I1L.IL.ILil() || !z) && data == null) {
            data = intent.getData();
        }
        if (data == null) {
            return null;
        }
        return p026I1L.I1I.I1I(data.toString()) ? data.toString() : data.getPath();
    }

    public void i1() {
    }

    public void iI() {
    }

    /* JADX INFO: renamed from: iI1i丨I */
    public void mo7025iI1iI() {
    }

    public void iIilII1() {
    }

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public void m7182iiIIi11(ArrayList arrayList) {
        LocalMedia localMedia;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                localMedia = null;
                break;
            }
            localMedia = (LocalMedia) arrayList.get(i);
            if (p026I1L.I1I.m1089IiL(((LocalMedia) arrayList.get(i)).m7252lL())) {
                break;
            } else {
                i++;
            }
        }
        this.f7920LlIl.f698ili.IL1Iii(this, localMedia, arrayList, 69);
    }

    /* JADX INFO: renamed from: il丨l丨 */
    public void mo6981ill(String[] strArr) {
    }

    public void l1Lll(boolean z, LocalMedia localMedia) {
    }

    /* JADX INFO: renamed from: lI丨II */
    public void mo6982lIII(LocalMedia localMedia) {
    }

    public void lL(int i, ArrayList arrayList) {
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m7189llL1ii(LocalMedia localMedia, boolean z, String str, int i, long j, long j2) {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        long j3 = lli1ll.f7031;
        if (j3 > 0 && j > j3) {
            lli1ll.getClass();
            LII(getString(R$string.ps_select_max_size, LIIiL.Ll1.m1920lLi1LL(this.f7920LlIl.f7031)));
            return true;
        }
        long j4 = lli1ll.f664LlLLL;
        if (j4 > 0 && j < j4) {
            lli1ll.getClass();
            LII(getString(R$string.ps_select_min_size, LIIiL.Ll1.m1920lLi1LL(this.f7920LlIl.f664LlLLL)));
            return true;
        }
        if (p026I1L.I1I.m1091L11I(str)) {
            p026I1L.lLi1LL lli1ll2 = this.f7920LlIl;
            if (lli1ll2.f697il == 2) {
                if (lli1ll2.f681lIiI <= 0) {
                    lli1ll2.getClass();
                    LII(getString(R$string.ps_rule));
                    return true;
                }
                if (!z) {
                    int size = lli1ll2.m1105IiL().size();
                    p026I1L.lLi1LL lli1ll3 = this.f7920LlIl;
                    if (size >= lli1ll3.f21864ILL) {
                        lli1ll3.getClass();
                        LII(getString(R$string.ps_message_max_num, Integer.valueOf(this.f7920LlIl.f21864ILL)));
                        return true;
                    }
                }
                if (!z) {
                    p026I1L.lLi1LL lli1ll4 = this.f7920LlIl;
                    if (i >= lli1ll4.f681lIiI) {
                        lli1ll4.getClass();
                        LII(m7162IIi(llI(), str, this.f7920LlIl.f681lIiI));
                        return true;
                    }
                }
            }
            if (!z && this.f7920LlIl.f21885iIlLiL > 0) {
                long jM1908L11I = LIIiL.IL.m1908L11I(j2);
                p026I1L.lLi1LL lli1ll5 = this.f7920LlIl;
                if (jM1908L11I < lli1ll5.f21885iIlLiL) {
                    lli1ll5.getClass();
                    LII(getString(R$string.ps_select_video_min_second, Integer.valueOf(this.f7920LlIl.f21885iIlLiL / 1000)));
                    return true;
                }
            }
            if (!z && this.f7920LlIl.f21882iIi1 > 0) {
                long jM1908L11I2 = LIIiL.IL.m1908L11I(j2);
                p026I1L.lLi1LL lli1ll6 = this.f7920LlIl;
                if (jM1908L11I2 > lli1ll6.f21882iIi1) {
                    lli1ll6.getClass();
                    LII(getString(R$string.ps_select_video_max_second, Integer.valueOf(this.f7920LlIl.f21882iIi1 / 1000)));
                    return true;
                }
            }
        } else {
            p026I1L.lLi1LL lli1ll7 = this.f7920LlIl;
            if (lli1ll7.f697il == 2 && !z) {
                int size2 = lli1ll7.m1105IiL().size();
                p026I1L.lLi1LL lli1ll8 = this.f7920LlIl;
                if (size2 >= lli1ll8.f21864ILL) {
                    lli1ll8.getClass();
                    LII(getString(R$string.ps_message_max_num, Integer.valueOf(this.f7920LlIl.f21864ILL)));
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨, reason: contains not printable characters */
    public void m7190l(View view) {
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setOnKeyListener(new iILLL1());
    }

    /* JADX INFO: renamed from: l丨丨i11 */
    public void mo7082li11(Intent intent) {
    }

    /* JADX INFO: renamed from: 丨iI丨丨LLl */
    public int mo6983iILLl() {
        return 0;
    }

    public final void I11L() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f21876LiL1) {
            lli1ll.getClass();
            p164li1.ILil.I1I().IL1Iii();
        }
    }

    public final void I11li1() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f21873LL) {
            lli1ll.getClass();
            p164li1.ILil.I1I().IL1Iii();
            if (this.f7920LlIl.f671iLiLI == null) {
                p164li1.ILil.I1I().IL1Iii();
            }
        }
    }

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public final void m7165IIiI(ArrayList arrayList) {
        if (this.f7920LlIl.f21875LLL) {
            for (int i = 0; i < arrayList.size(); i++) {
                LocalMedia localMedia = (LocalMedia) arrayList.get(i);
                localMedia.ILI1Ll(true);
                localMedia.m7243l(localMedia.m7240lIII());
            }
        }
    }

    public boolean ILL() {
        if (this.f7920LlIl.f671iLiLI != null) {
            for (int i = 0; i < this.f7920LlIl.m1107iILLL1(); i++) {
                if (p026I1L.I1I.m1089IiL(((LocalMedia) this.f7920LlIl.m1105IiL().get(i)).m7252lL())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public void m7166ILLIi(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Uri uriFromFile = null;
        for (int i = 0; i < arrayList.size(); i++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i);
            arrayList2.add(localMedia.m7229iILLL1());
            if (uriFromFile == null && p026I1L.I1I.m1089IiL(localMedia.m7252lL())) {
                String strM7229iILLL1 = localMedia.m7229iILLL1();
                uriFromFile = (p026I1L.I1I.I1I(strM7229iILLL1) || p026I1L.I1I.m1092iILLL1(strM7229iILLL1)) ? Uri.parse(strM7229iILLL1) : Uri.fromFile(new File(strM7229iILLL1));
                Uri.fromFile(new File(new File(LIIiL.IiL.ILil(llI(), 1)).getAbsolutePath(), LIIiL.IL.I1I("CROP_") + BrandSafetyUtils.a));
            }
        }
        this.f7920LlIl.getClass();
        throw null;
    }

    public final void Ilil(ArrayList arrayList) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i = 0; i < arrayList.size(); i++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i);
            if (!p026I1L.I1I.m1088IL(localMedia.m7252lL())) {
                concurrentHashMap.put(localMedia.m7229iILLL1(), localMedia);
            }
        }
        if (concurrentHashMap.size() == 0) {
            m7201(arrayList);
            return;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            LocalMedia localMedia2 = (LocalMedia) entry.getValue();
            this.f7920LlIl.getClass();
            llI();
            localMedia2.m7252lL();
            new I1I(arrayList, concurrentHashMap);
            throw null;
        }
    }

    public final void LI11() {
        SoundPool soundPool = this.f7923lliiI1;
        if (soundPool == null || !this.f7920LlIl.f676ill) {
            return;
        }
        soundPool.play(this.f27603LLL, 0.1f, 0.5f, 0, 1, 1.0f);
    }

    /* JADX INFO: renamed from: LI丨丨l丨l, reason: contains not printable characters */
    public void m7172LIll(String[] strArr) {
        ILiL.ILil.f21369IL1Iii = strArr;
        if (strArr != null && strArr.length > 0) {
            llL1ii.ILil(llI(), strArr[0], true);
        }
        this.f7920LlIl.getClass();
        ILiL.IL.IL1Iii(this, 1102);
    }

    public final void LL1IL(Intent intent) {
        liliiL1.IL1Iii.m13196IiL(new Ll1(intent));
    }

    public final void LiL1() {
        try {
            SoundPool soundPool = this.f7923lliiI1;
            if (soundPool != null) {
                soundPool.release();
                this.f7923lliiI1 = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean LlLI1() {
        this.f7920LlIl.getClass();
        return false;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public boolean m7174Ll1() {
        if (this.f7920LlIl.f698ili != null) {
            HashSet hashSet = new HashSet();
            List list = this.f7920LlIl.f687lliiI1;
            if (list != null && list.size() > 0) {
                hashSet.addAll(list);
            }
            if (this.f7920LlIl.m1107iILLL1() == 1) {
                String strM1108lLi1LL = this.f7920LlIl.m1108lLi1LL();
                boolean zM1089IiL = p026I1L.I1I.m1089IiL(strM1108lLi1LL);
                if (zM1089IiL && hashSet.contains(strM1108lLi1LL)) {
                    return false;
                }
                return zM1089IiL;
            }
            int i = 0;
            for (int i2 = 0; i2 < this.f7920LlIl.m1107iILLL1(); i2++) {
                LocalMedia localMedia = (LocalMedia) this.f7920LlIl.m1105IiL().get(i2);
                if (p026I1L.I1I.m1089IiL(localMedia.m7252lL()) && hashSet.contains(localMedia.m7252lL())) {
                    i++;
                }
            }
            if (i != this.f7920LlIl.m1107iILLL1()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public boolean m7176L11I() {
        this.f7920LlIl.getClass();
        return false;
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    public final void m7177LlLLL() {
        if (this.f7920LlIl.f658Li1IL1 == null) {
            p164li1.ILil.I1I().IL1Iii();
        }
    }

    /* JADX INFO: renamed from: iIl1il丨, reason: contains not printable characters */
    public void m7178iIl1il() {
        String[] strArr = ILiL.ILil.f21370ILil;
        m7181iILilI(true, strArr);
        this.f7920LlIl.getClass();
        ILiL.IL1Iii.ILil().m340lIiI(this, strArr, new ILL());
    }

    public final void iIlLiL() {
        String str;
        try {
            if (TextUtils.isEmpty(this.f7920LlIl.f21883iIilII1)) {
                return;
            }
            InputStream inputStreamIL1Iii = p026I1L.I1I.I1I(this.f7920LlIl.f656LIl) ? p159liIlil.ILil.IL1Iii(llI(), Uri.parse(this.f7920LlIl.f656LIl)) : new FileInputStream(this.f7920LlIl.f656LIl);
            if (TextUtils.isEmpty(this.f7920LlIl.f648ILLIi)) {
                str = "";
            } else {
                p026I1L.lLi1LL lli1ll = this.f7920LlIl;
                if (lli1ll.f21865ILil) {
                    str = lli1ll.f648ILLIi;
                } else {
                    str = System.currentTimeMillis() + "_" + this.f7920LlIl.f648ILLIi;
                }
            }
            Context contextLlI = llI();
            p026I1L.lLi1LL lli1ll2 = this.f7920LlIl;
            File fileILil = LIIiL.Ll1.ILil(contextLlI, lli1ll2.f21862IL1Iii, str, "", lli1ll2.f21883iIilII1);
            if (LIIiL.Ll1.m1919llL1ii(inputStreamIL1Iii, new FileOutputStream(fileILil.getAbsolutePath()))) {
                LIIiL.ILL.ILil(llI(), this.f7920LlIl.f656LIl);
                this.f7920LlIl.f656LIl = fileILil.getAbsolutePath();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m7180iILLL1() {
        this.f7920LlIl.getClass();
        return false;
    }

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public void m7181iILilI(boolean z, String[] strArr) {
        this.f7920LlIl.getClass();
    }

    public void ill1LI1l() {
        String[] strArr = ILiL.ILil.f21370ILil;
        m7181iILilI(true, strArr);
        this.f7920LlIl.getClass();
        ILiL.IL1Iii.ILil().m340lIiI(this, strArr, new C2529il());
    }

    /* JADX INFO: renamed from: i丨ILiiLl, reason: contains not printable characters */
    public void m7184iILiiLl(ILiL.I1I i1i) {
        this.f7922ill = i1i;
    }

    /* JADX INFO: renamed from: l1IIi1丨, reason: contains not printable characters */
    public long m7185l1IIi1() {
        long j = this.f7921iI1iI;
        if (j > 50) {
            j -= 50;
        }
        if (j >= 0) {
            return j;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: lIIiIlL丨, reason: contains not printable characters */
    public void m7186lIIiIlL() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        int i = lli1ll.f21862IL1Iii;
        if (i == 0) {
            if (lli1ll.f680lIIiIlL == p026I1L.IL.I1I()) {
                ill1LI1l();
                return;
            } else if (this.f7920LlIl.f680lIIiIlL == p026I1L.IL.m1102IL()) {
                m7178iIl1il();
                return;
            } else {
                I1IILIIL();
                return;
            }
        }
        if (i == 1) {
            ill1LI1l();
        } else if (i == 2) {
            m7178iIl1il();
        } else {
            if (i != 3) {
                return;
            }
            m7197i11LL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int m7188lIlii(LocalMedia localMedia, boolean z) {
        this.f7920LlIl.getClass();
        if (m7170L11(localMedia, z) != 200) {
            return -1;
        }
        ArrayList arrayListM1105IiL = this.f7920LlIl.m1105IiL();
        int i = 1;
        if (z) {
            arrayListM1105IiL.remove(localMedia);
        } else {
            if (this.f7920LlIl.f697il == 1 && arrayListM1105IiL.size() > 0) {
                LL((LocalMedia) arrayListM1105IiL.get(0));
                arrayListM1105IiL.clear();
            }
            arrayListM1105IiL.add(localMedia);
            localMedia.m7236iILiiLl(arrayListM1105IiL.size());
            LI11();
            i = 0;
        }
        m7183i1I1I1l(i ^ 1, localMedia);
        return i;
    }

    public final void llliI() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f677i1I1I1l) {
            lli1ll.getClass();
            p164li1.ILil.I1I().IL1Iii();
        }
        p026I1L.lLi1LL lli1ll2 = this.f7920LlIl;
        if (lli1ll2.f668iI1LI) {
            lli1ll2.getClass();
            p164li1.ILil.I1I().IL1Iii();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        I1LI11.IL ilIlil = this.f7920LlIl.f665iI1L1Ll.Ilil();
        if (!z) {
            Animation animationLoadAnimation = ilIlil.f21065ILil != 0 ? AnimationUtils.loadAnimation(llI(), ilIlil.f21065ILil) : AnimationUtils.loadAnimation(llI(), R$anim.ps_anim_alpha_exit);
            i1();
            return animationLoadAnimation;
        }
        Animation animationLoadAnimation2 = ilIlil.f21064IL1Iii != 0 ? AnimationUtils.loadAnimation(llI(), ilIlil.f21064IL1Iii) : AnimationUtils.loadAnimation(llI(), R$anim.ps_anim_alpha_enter);
        m71931(animationLoadAnimation2.getDuration());
        iIilII1();
        return animationLoadAnimation2;
    }

    /* JADX INFO: renamed from: 丨1, reason: contains not printable characters */
    public void m71931(long j) {
        this.f7921iI1iI = j;
    }

    /* JADX INFO: renamed from: 丨1丨iIl, reason: contains not printable characters */
    public final void m71941iIl() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f651IIi) {
            LiiLIiIL.IL1Iii.I1I(requireActivity(), lli1ll.f665iI1L1Ll.I1I().m118li11());
        }
    }

    /* JADX INFO: renamed from: 丨IillIi, reason: contains not printable characters */
    public final void m7195IillIi(ArrayList arrayList) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i = 0; i < arrayList.size(); i++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i);
            String strM7229iILLL1 = localMedia.m7229iILLL1();
            if (p026I1L.I1I.m1091L11I(localMedia.m7252lL()) || p026I1L.I1I.m1093lIiI(strM7229iILLL1)) {
                concurrentHashMap.put(strM7229iILLL1, localMedia);
            }
        }
        if (concurrentHashMap.size() == 0) {
            LLL(arrayList);
            return;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            this.f7920LlIl.getClass();
            llI();
            new ILil(concurrentHashMap, arrayList);
            throw null;
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1丨LL, reason: contains not printable characters */
    public void m7197i11LL() {
        this.f7920LlIl.getClass();
        throw new NullPointerException(LliLiLl.L11I.class.getSimpleName() + " interface needs to be implemented for recording");
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public boolean m7198il() {
        this.f7920LlIl.getClass();
        return false;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m7199lL() {
        this.f7920LlIl.getClass();
        p164li1.ILil.I1I().IL1Iii();
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m7200l() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f21870LI11 && lli1ll.f675iliiL == null) {
            p164li1.ILil.I1I().IL1Iii();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    public final void m72031() {
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f6891) {
            lli1ll.getClass();
            p164li1.ILil.I1I().IL1Iii();
            this.f7920LlIl.getClass();
            p164li1.ILil.I1I().IL1Iii();
        }
    }

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public void m7204() {
        if (this.f7920LlIl == null) {
            this.f7920LlIl = p026I1L.iILLL1.I1I().m1103IL();
        }
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll == null || lli1ll.f682lIII == -2) {
            return;
        }
        FragmentActivity activity = getActivity();
        p026I1L.lLi1LL lli1ll2 = this.f7920LlIl;
        p141iL.ILil.m11142IL(activity, lli1ll2.f682lIII, lli1ll2.f21874LL1IL);
    }

    public void I1() {
        m7199lL();
        m7177LlLLL();
        I11li1();
        m72031();
        llliI();
        m7200l();
        I11L();
    }

    public void I1IILIIL() {
        PhotoItemSelectedDialog photoItemSelectedDialogI1I = PhotoItemSelectedDialog.I1I();
        photoItemSelectedDialogI1I.setOnItemClickListener(new IiL());
        photoItemSelectedDialogI1I.setOnDismissListener(new L11I());
        photoItemSelectedDialogI1I.show(getChildFragmentManager(), "PhotoItemSelectedDialog");
    }

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public void m7164I1L11L(ArrayList arrayList) {
        Uri uriFromFile;
        showLoading();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i);
            String strM7229iILLL1 = localMedia.m7229iILLL1();
            if (!p026I1L.I1I.m1092iILLL1(strM7229iILLL1)) {
                p026I1L.lLi1LL lli1ll = this.f7920LlIl;
                if ((!lli1ll.f21875LLL || !lli1ll.f21884iIlL1) && p026I1L.I1I.m1089IiL(localMedia.m7252lL())) {
                    if (p026I1L.I1I.I1I(strM7229iILLL1)) {
                        uriFromFile = Uri.parse(strM7229iILLL1);
                    } else {
                        uriFromFile = Uri.fromFile(new File(strM7229iILLL1));
                    }
                    arrayList2.add(uriFromFile);
                    concurrentHashMap.put(strM7229iILLL1, localMedia);
                }
            }
        }
        if (concurrentHashMap.size() == 0) {
            m7196i11i(arrayList);
            return;
        }
        this.f7920LlIl.getClass();
        llI();
        new lIiI(arrayList, concurrentHashMap);
        throw null;
    }

    public void ILI1Ll() {
        if (LIIiL.IL1Iii.I1I(getActivity())) {
            return;
        }
        getActivity().setRequestedOrientation(this.f7920LlIl.f653IiL);
    }

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public void m7168I(ArrayList arrayList) {
        showLoading();
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f21875LLL && lli1ll.f21884iIlL1) {
            m7196i11i(arrayList);
        } else {
            lli1ll.f671iLiLI.IL1Iii(llI(), arrayList, new IL1Iii());
        }
    }

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int m7170L11(LocalMedia localMedia, boolean z) {
        String strM7252lL = localMedia.m7252lL();
        long jM7242llL1ii = localMedia.m7242llL1ii();
        long jLlI = localMedia.llI();
        ArrayList arrayListM1105IiL = this.f7920LlIl.m1105IiL();
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f659LlIl) {
            int i = 0;
            for (int i2 = 0; i2 < arrayListM1105IiL.size(); i2++) {
                if (p026I1L.I1I.m1091L11I(((LocalMedia) arrayListM1105IiL.get(i2)).m7252lL())) {
                    i++;
                }
            }
            if (m7189llL1ii(localMedia, z, strM7252lL, i, jLlI, jM7242llL1ii)) {
                return -1;
            }
            return 200;
        }
        if (m7167ILl(localMedia, z, strM7252lL, lli1ll.m1108lLi1LL(), jLlI, jM7242llL1ii)) {
            return -1;
        }
        return 200;
    }

    /* JADX INFO: renamed from: L11丨丨丨1, reason: contains not printable characters */
    public void m7171L111() {
        if (m7169IiL() || !isAdded()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f7920LlIl.m1105IiL());
        if (m7198il()) {
            m7166ILLIi(arrayList);
            return;
        }
        if (m7174Ll1()) {
            m7182iiIIi11(arrayList);
            return;
        }
        if (m7176L11I()) {
            m7164I1L11L(arrayList);
        } else if (ILL()) {
            m7168I(arrayList);
        } else {
            m7196i11i(arrayList);
        }
    }

    public final void L1iI1(LocalMedia localMedia) {
        String strM7240lIII;
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            if (LIIiL.lIiI.m1928lLi1LL()) {
                if (p026I1L.I1I.m1091L11I(localMedia.m7252lL()) && p026I1L.I1I.I1I(localMedia.m7240lIII())) {
                    new p159liIlil.IL(getActivity(), localMedia.m7254LLlI1());
                    return;
                }
                return;
            }
            if (p026I1L.I1I.I1I(localMedia.m7240lIII())) {
                strM7240lIII = localMedia.m7254LLlI1();
            } else {
                strM7240lIII = localMedia.m7240lIII();
            }
            new p159liIlil.IL(getActivity(), strM7240lIII);
            if (p026I1L.I1I.m1089IiL(localMedia.m7252lL())) {
                int iIlil = LIIiL.ILL.Ilil(llI(), new File(strM7240lIII).getParent());
                if (iIlil != -1) {
                    LIIiL.ILL.Lil(llI(), iIlil);
                }
            }
        }
    }

    public final void LII(String str) {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            try {
                Dialog dialog = this.f7916I1L11L;
                if (dialog == null || !dialog.isShowing()) {
                    III.I1I i1iIL1Iii = III.I1I.IL1Iii(llI(), str);
                    this.f7916I1L11L = i1iIL1Iii;
                    i1iIL1Iii.show();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void LIlLi() {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            m7181iILilI(false, null);
            this.f7920LlIl.getClass();
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
                ForegroundService.I1I(llI(), this.f7920LlIl.f667iIl1il);
                Uri uriI1I = AbstractC1255il.I1I(llI(), this.f7920LlIl);
                if (uriI1I != null) {
                    if (this.f7920LlIl.f663L11I) {
                        intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                    }
                    intent.putExtra("output", uriI1I);
                    safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(this, intent, 909);
                }
            }
        }
    }

    public void LL(LocalMedia localMedia) {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            List<Fragment> fragments = getActivity().getSupportFragmentManager().getFragments();
            for (int i = 0; i < fragments.size(); i++) {
                Fragment fragment = fragments.get(i);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).mo7023LIl(localMedia);
                }
            }
        }
    }

    public final void LLL(ArrayList arrayList) {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            dismissLoading();
            p026I1L.lLi1LL lli1ll = this.f7920LlIl;
            if (lli1ll.f21877Liil1L1l) {
                getActivity().setResult(-1, p159liIlil.iILLL1.m13154IL(arrayList));
                lL(-1, arrayList);
            } else {
                LliLiLl.lIiI liii = lli1ll.f675iliiL;
                if (liii != null) {
                    liii.onResult(arrayList);
                }
            }
            mo7080ili11();
        }
    }

    public boolean Lil() {
        if (LIIiL.lIiI.m1928lLi1LL()) {
            this.f7920LlIl.getClass();
            return false;
        }
        return false;
    }

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public boolean m7173LlIl() {
        if (!(getActivity() instanceof PictureSelectorSupporterActivity) && !(getActivity() instanceof PictureSelectorTransparentActivity)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: LlLiL丨L丨 */
    public void mo7074LlLiLL() {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            p026I1L.lLi1LL lli1ll = this.f7920LlIl;
            if (lli1ll.f21877Liil1L1l) {
                getActivity().setResult(0);
                lL(0, null);
            } else {
                LliLiLl.lIiI liii = lli1ll.f675iliiL;
                if (liii != null) {
                    liii.onCancel();
                }
            }
            mo7080ili11();
        }
    }

    public void dismissLoading() {
        try {
            if (!LIIiL.IL1Iii.I1I(getActivity()) && this.f7917IIiI.isShowing()) {
                this.f7917IIiI.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void iIi1(ArrayList arrayList) {
        showLoading();
        liliiL1.IL1Iii.m13196IiL(new lLi1LL(arrayList));
    }

    /* JADX INFO: renamed from: iI丨1LI, reason: contains not printable characters */
    public void m7179iI1LI() {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            List<Fragment> fragments = getActivity().getSupportFragmentManager().getFragments();
            for (int i = 0; i < fragments.size(); i++) {
                Fragment fragment = fragments.get(i);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).mo7025iI1iI();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ili丨11 */
    public void mo7080ili11() {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            if (m7173LlIl()) {
                this.f7920LlIl.getClass();
                getActivity().finish();
            } else {
                List<Fragment> fragments = getActivity().getSupportFragmentManager().getFragments();
                for (int i = 0; i < fragments.size(); i++) {
                    if (fragments.get(i) instanceof PictureCommonFragment) {
                        m7192lliiI1();
                    }
                }
            }
        }
        p026I1L.iILLL1.I1I().ILil();
    }

    /* JADX INFO: renamed from: i丨1I1I1l, reason: contains not printable characters */
    public void m7183i1I1I1l(boolean z, LocalMedia localMedia) {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            List<Fragment> fragments = getActivity().getSupportFragmentManager().getFragments();
            for (int i = 0; i < fragments.size(); i++) {
                Fragment fragment = fragments.get(i);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).l1Lll(z, localMedia);
                }
            }
        }
    }

    public void lI1I1() {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            m7181iILilI(false, null);
            this.f7920LlIl.getClass();
            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
            if (intent.resolveActivity(getActivity().getPackageManager()) != null) {
                ForegroundService.I1I(llI(), this.f7920LlIl.f667iIl1il);
                Uri uriM1938IL = AbstractC1255il.m1938IL(llI(), this.f7920LlIl);
                if (uriM1938IL != null) {
                    intent.putExtra("output", uriM1938IL);
                    if (this.f7920LlIl.f663L11I) {
                        intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                    }
                    intent.putExtra("android.intent.extra.quickCapture", this.f7920LlIl.f21889lL);
                    intent.putExtra("android.intent.extra.durationLimit", this.f7920LlIl.f21858I11li1);
                    intent.putExtra("android.intent.extra.videoQuality", this.f7920LlIl.f21879LlLI1);
                    safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(this, intent, 909);
                }
            }
        }
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public boolean m7187lIiI() {
        if (LIIiL.lIiI.m1928lLi1LL()) {
            this.f7920LlIl.getClass();
            return false;
        }
        return false;
    }

    public final void li(ArrayList arrayList) {
        showLoading();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (int i = 0; i < arrayList.size(); i++) {
            LocalMedia localMedia = (LocalMedia) arrayList.get(i);
            concurrentHashMap.put(localMedia.m7240lIII(), localMedia);
        }
        if (concurrentHashMap.size() == 0) {
            m7202LLlI1(arrayList);
        } else {
            liliiL1.IL1Iii.m13196IiL(new IL(concurrentHashMap, arrayList));
        }
    }

    public Context llI() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        Context contextILil = p164li1.ILil.I1I().ILil();
        if (contextILil != null) {
            return contextILil;
        }
        return this.f7918ILLIi;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public LocalMedia m7191lLi1LL(String str) throws Throwable {
        LocalMedia localMediaIlil = LocalMedia.Ilil(llI(), str);
        localMediaIlil.m7217I(this.f7920LlIl.f21862IL1Iii);
        if (LIIiL.lIiI.m1928lLi1LL() && !p026I1L.I1I.I1I(str)) {
            localMediaIlil.li(str);
        } else {
            localMediaIlil.li(null);
        }
        if (this.f7920LlIl.f21887l1Lll && p026I1L.I1I.m1089IiL(localMediaIlil.m7252lL())) {
            LIIiL.I1I.Ilil(llI(), str);
        }
        return localMediaIlil;
    }

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public void m7192lliiI1() {
        if (!LIIiL.IL1Iii.I1I(getActivity())) {
            if (!isStateSaved()) {
                this.f7920LlIl.getClass();
                getActivity().getSupportFragmentManager().popBackStack();
            }
            List<Fragment> fragments = getActivity().getSupportFragmentManager().getFragments();
            for (int i = 0; i < fragments.size(); i++) {
                Fragment fragment = fragments.get(i);
                if (fragment instanceof PictureCommonFragment) {
                    ((PictureCommonFragment) fragment).iI();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Throwable th;
        super.onActivityResult(i, i2, intent);
        ForegroundService.m7290IL(llI());
        String path = "";
        if (i2 == -1) {
            if (i == 909) {
                LL1IL(intent);
                return;
            }
            if (i == 696) {
                mo7082li11(intent);
                return;
            }
            if (i == 69) {
                ArrayList arrayListM1105IiL = this.f7920LlIl.m1105IiL();
                try {
                    if (arrayListM1105IiL.size() == 1) {
                        LocalMedia localMedia = (LocalMedia) arrayListM1105IiL.get(0);
                        Uri uriILil = p026I1L.IL1Iii.ILil(intent);
                        if (uriILil != null) {
                            path = uriILil.getPath();
                        }
                        localMedia.m7238lIIiIlL(path);
                        localMedia.ill1LI1l(!TextUtils.isEmpty(localMedia.m7216ILl()));
                        localMedia.m7248i11i(p026I1L.IL1Iii.m1099IiL(intent));
                        localMedia.I1(p026I1L.IL1Iii.Ilil(intent));
                        localMedia.L1iI1(p026I1L.IL1Iii.m1101lLi1LL(intent));
                        localMedia.lL(p026I1L.IL1Iii.m1100iILLL1(intent));
                        localMedia.l1Lll(p026I1L.IL1Iii.I1I(intent));
                        localMedia.I1IILIIL(p026I1L.IL1Iii.m1098IL(intent));
                        localMedia.li(localMedia.m7216ILl());
                    } else {
                        String stringExtra = intent.getStringExtra("output");
                        if (TextUtils.isEmpty(stringExtra)) {
                            stringExtra = intent.getStringExtra("com.yalantis.ucrop.OutputUri");
                        }
                        JSONArray jSONArray = new JSONArray(stringExtra);
                        if (jSONArray.length() == arrayListM1105IiL.size()) {
                            for (int i3 = 0; i3 < arrayListM1105IiL.size(); i3++) {
                                LocalMedia localMedia2 = (LocalMedia) arrayListM1105IiL.get(i3);
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                                localMedia2.m7238lIIiIlL(jSONObjectOptJSONObject.optString("outPutPath"));
                                localMedia2.ill1LI1l(!TextUtils.isEmpty(localMedia2.m7216ILl()));
                                localMedia2.m7248i11i(jSONObjectOptJSONObject.optInt("imageWidth"));
                                localMedia2.I1(jSONObjectOptJSONObject.optInt("imageHeight"));
                                localMedia2.L1iI1(jSONObjectOptJSONObject.optInt("offsetX"));
                                localMedia2.lL(jSONObjectOptJSONObject.optInt("offsetY"));
                                localMedia2.l1Lll((float) jSONObjectOptJSONObject.optDouble("aspectRatio"));
                                localMedia2.I1IILIIL(jSONObjectOptJSONObject.optString("customExtraData"));
                                localMedia2.li(localMedia2.m7216ILl());
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    iIi1.I1I(llI(), e.getMessage());
                }
                ArrayList arrayList = new ArrayList(arrayListM1105IiL);
                if (m7176L11I()) {
                    m7164I1L11L(arrayList);
                    return;
                } else if (ILL()) {
                    m7168I(arrayList);
                    return;
                } else {
                    m7196i11i(arrayList);
                    return;
                }
            }
            return;
        }
        if (i2 == 96) {
            if (intent != null) {
                th = p026I1L.IL1Iii.IL1Iii(intent);
            } else {
                th = new Throwable("image crop error");
            }
            if (th != null) {
                iIi1.I1I(llI(), th.getMessage());
                return;
            }
            return;
        }
        if (i2 == 0) {
            if (i == 909) {
                if (!TextUtils.isEmpty(this.f7920LlIl.f656LIl)) {
                    LIIiL.ILL.ILil(llI(), this.f7920LlIl.f656LIl);
                    this.f7920LlIl.f656LIl = "";
                    return;
                }
                return;
            }
            if (i == 1102) {
                mo6981ill(ILiL.ILil.f21369IL1Iii);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        m7204();
        I1();
        super.onAttach(context);
        this.f7918ILLIi = context;
        getParentFragment();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m7204();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (mo6983iILLl() != 0) {
            return layoutInflater.inflate(mo6983iILLl(), viewGroup, false);
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        LiL1();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (this.f7922ill != null) {
            ILiL.IL1Iii.ILil().ILL(iArr, this.f7922ill);
            this.f7922ill = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f7920LlIl = p026I1L.iILLL1.I1I().m1103IL();
        LIIiL.IiL.I1I(view.getContext());
        this.f7920LlIl.getClass();
        this.f7920LlIl.getClass();
        this.f7917IIiI = new III.ILil(llI());
        ILI1Ll();
        m71941iIl();
        m7190l(requireView());
        p026I1L.lLi1LL lli1ll = this.f7920LlIl;
        if (lli1ll.f676ill && !lli1ll.f21865ILil) {
            SoundPool soundPool = new SoundPool(1, 3, 0);
            this.f7923lliiI1 = soundPool;
            this.f27603LLL = soundPool.load(llI(), R$raw.ps_click_music, 1);
        }
    }

    public void showLoading() {
        try {
            if (!LIIiL.IL1Iii.I1I(getActivity()) && !this.f7917IIiI.isShowing()) {
                this.f7917IIiI.show();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 丨i1丨1i, reason: contains not printable characters */
    public void m7196i11i(ArrayList arrayList) {
        if (Lil()) {
            li(arrayList);
        } else if (m7187lIiI()) {
            iIi1(arrayList);
        } else {
            m7165IIiI(arrayList);
            m7202LLlI1(arrayList);
        }
    }

    /* JADX INFO: renamed from: 丨丨, reason: contains not printable characters */
    public final void m7201(ArrayList arrayList) {
        if (LlLI1()) {
            m7195IillIi(arrayList);
        } else {
            LLL(arrayList);
        }
    }

    /* JADX INFO: renamed from: 丨丨LLlI1, reason: contains not printable characters */
    public final void m7202LLlI1(ArrayList arrayList) {
        showLoading();
        if (m7180iILLL1()) {
            Ilil(arrayList);
        } else if (LlLI1()) {
            m7195IillIi(arrayList);
        } else {
            LLL(arrayList);
        }
    }
}
