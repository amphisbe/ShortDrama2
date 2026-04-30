package com.yalantis.ucrop;

import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yalantis.ucrop.UCropFragment;
import com.yalantis.ucrop.UCropGalleryAdapter;
import com.yalantis.ucrop.decoration.GridSpacingItemDecoration;
import com.yalantis.ucrop.model.AspectRatio;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p112iilIl.I1I;
import p112iilIl.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class UCropMultipleActivity extends AppCompatActivity implements ILil {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public int f14339IIiI;

    /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
    public UCropFragment f14340ILLIi;

    /* JADX INFO: renamed from: I丨, reason: contains not printable characters */
    public boolean f14341I;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public int f14342L11;

    /* JADX INFO: renamed from: LI丨l, reason: contains not printable characters */
    public String f14343LIl;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public int f29387LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public int f14344LlIl;

    /* JADX INFO: renamed from: LlLiL丨L丨, reason: contains not printable characters */
    public boolean f14345LlLiLL;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public ArrayList f29388i1;

    /* JADX INFO: renamed from: iI, reason: collision with root package name */
    public UCropGalleryAdapter f29389iI;

    /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
    public boolean f14346iI1iI;

    /* JADX INFO: renamed from: iIilII1, reason: collision with root package name */
    public ArrayList f29390iIilII1;

    /* JADX INFO: renamed from: iiIIi丨11, reason: contains not printable characters */
    public ArrayList f14348iiIIi11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f14350ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public int f14351lliiI1;

    /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
    public int f14352li11;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public int f14353;

    /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
    public final List f14338I1L11L = new ArrayList();

    /* JADX INFO: renamed from: ili丨11, reason: contains not printable characters */
    public final LinkedHashMap f14349ili11 = new LinkedHashMap();

    /* JADX INFO: renamed from: iI丨Li丨lI, reason: contains not printable characters */
    public final HashSet f14347iILilI = new HashSet();

    public class IL1Iii implements UCropGalleryAdapter.ILil {
        public IL1Iii() {
        }

        @Override // com.yalantis.ucrop.UCropGalleryAdapter.ILil
        public void IL1Iii(int i, View view) {
            if (UCropMultipleActivity.this.f14341I) {
                return;
            }
            if (UCropMultipleActivity.this.f14347iILilI.contains(UCropMultipleActivity.this.m9247lIlii((String) UCropMultipleActivity.this.f29390iIilII1.get(i)))) {
                Toast.makeText(UCropMultipleActivity.this.getApplicationContext(), UCropMultipleActivity.this.getString(R$string.ucrop_not_crop), 0).show();
                return;
            }
            if (UCropMultipleActivity.this.f29389iI.I1I() == i) {
                return;
            }
            UCropMultipleActivity.this.f29389iI.notifyItemChanged(UCropMultipleActivity.this.f29389iI.I1I());
            UCropMultipleActivity.this.f29389iI.m9239lLi1LL(i);
            UCropMultipleActivity.this.f29389iI.notifyItemChanged(i);
            UCropMultipleActivity.this.LL1IL((UCropFragment) UCropMultipleActivity.this.f14338I1L11L.get(i), i);
        }
    }

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    /* JADX INFO: renamed from: L丨lLLL, reason: contains not printable characters */
    private void m9242LlLLL() {
        m92461(this.f14344LlIl);
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        toolbar.setBackgroundColor(this.f14342L11);
        toolbar.setTitleTextColor(this.f29387LLL);
        TextView textView = (TextView) toolbar.findViewById(R$id.toolbar_title);
        textView.setTextColor(this.f29387LLL);
        textView.setText(this.f14350ill);
        textView.setTextSize(this.f14353);
        Drawable drawableMutate = AppCompatResources.getDrawable(this, this.f14339IIiI).mutate();
        drawableMutate.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.f29387LLL, BlendModeCompat.SRC_ATOP));
        toolbar.setNavigationIcon(drawableMutate);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
        }
    }

    public final void I11L(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("com.yalantis.ucrop.CropInputOriginal");
            JSONObject jSONObject = (JSONObject) this.f14349ili11.get(stringExtra);
            Uri uriI1I = com.yalantis.ucrop.IL1Iii.I1I(intent);
            jSONObject.put("outPutPath", uriI1I != null ? uriI1I.getPath() : "");
            jSONObject.put("imageWidth", com.yalantis.ucrop.IL1Iii.m9175IiL(intent));
            jSONObject.put("imageHeight", com.yalantis.ucrop.IL1Iii.Ilil(intent));
            jSONObject.put("offsetX", com.yalantis.ucrop.IL1Iii.m9178lLi1LL(intent));
            jSONObject.put("offsetY", com.yalantis.ucrop.IL1Iii.m9177iILLL1(intent));
            jSONObject.put("aspectRatio", com.yalantis.ucrop.IL1Iii.m9174IL(intent));
            this.f14349ili11.put(stringExtra, jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.yalantis.ucrop.ILil
    public void IL1Iii(boolean z) {
        this.f14346iI1iI = z;
        supportInvalidateOptionsMenu();
    }

    @Override // com.yalantis.ucrop.ILil
    public void ILil(UCropFragment.C3235il c3235il) {
        int i = c3235il.f29383IL1Iii;
        if (i != -1) {
            if (i != 96) {
                return;
            }
            iIlLiL(c3235il.f29384ILil);
            return;
        }
        int size = this.f14352li11 + this.f29388i1.size();
        int size2 = (this.f29388i1.size() + this.f29390iIilII1.size()) - 1;
        I11L(c3235il.f29384ILil);
        if (size == size2) {
            llliI();
            return;
        }
        int i2 = this.f14352li11 + 1;
        String strM9247lIlii = m9247lIlii((String) this.f29390iIilII1.get(i2));
        while (this.f14347iILilI.contains(strM9247lIlii)) {
            if (i2 == size2) {
                llliI();
                return;
            } else {
                i2++;
                strM9247lIlii = m9247lIlii((String) this.f29390iIilII1.get(i2));
            }
        }
        LL1IL((UCropFragment) this.f14338I1L11L.get(i2), i2);
        UCropGalleryAdapter uCropGalleryAdapter = this.f29389iI;
        uCropGalleryAdapter.notifyItemChanged(uCropGalleryAdapter.I1I());
        this.f29389iI.m9239lLi1LL(i2);
        UCropGalleryAdapter uCropGalleryAdapter2 = this.f29389iI;
        uCropGalleryAdapter2.notifyItemChanged(uCropGalleryAdapter2.I1I());
    }

    public final void llliI() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f14349ili11.entrySet().iterator();
        while (it.hasNext()) {
            jSONArray.put((JSONObject) ((Map.Entry) it.next()).getValue());
        }
        Intent intent = new Intent();
        intent.putExtra("output", jSONArray.toString());
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(R$id.menu_crop).setVisible(!this.f14346iI1iI);
        menu.findItem(R$id.menu_loader).setVisible(this.f14346iI1iI);
        return super.onPrepareOptionsMenu(menu);
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public final void m9249lL(Intent intent) {
        String string;
        int i = 0;
        this.f14341I = intent.getBooleanExtra("com.yalantis.ucrop.ForbidSkipCrop", false);
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("com.yalantis.ucrop.CropTotalDataSource");
        if (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) {
            throw new IllegalArgumentException("Missing required parameters, count cannot be less than 1");
        }
        this.f29390iIilII1 = new ArrayList();
        this.f29388i1 = new ArrayList();
        while (i < stringArrayListExtra.size()) {
            String str = stringArrayListExtra.get(i);
            this.f14349ili11.put(str, new JSONObject());
            String strM10541iILLL1 = iILLL1.m10546il(str) ? iILLL1.m10541iILLL1(this, Uri.parse(str)) : str;
            String strM9247lIlii = m9247lIlii(str);
            if (iILLL1.iIi1(strM10541iILLL1) || iILLL1.m10544llL1ii(strM9247lIlii) || iILLL1.Lil(strM9247lIlii)) {
                this.f29388i1.add(str);
            } else {
                this.f29390iIilII1.add(str);
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    Uri uriFromFile = (iILLL1.m10546il(str) || iILLL1.LlLI1(str)) ? Uri.parse(str) : Uri.fromFile(new File(str));
                    String strM10540L11I = iILLL1.m10540L11I(this, this.f14345LlLiLL, uriFromFile);
                    if (TextUtils.isEmpty(this.f14343LIl)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(iILLL1.I1I("CROP_" + (i + 1)));
                        sb.append(strM10540L11I);
                        string = sb.toString();
                    } else {
                        string = (i + 1) + iILLL1.ILil() + "_" + this.f14343LIl;
                    }
                    Uri uriFromFile2 = Uri.fromFile(new File(iIi1(), string));
                    extras.putParcelable("com.yalantis.ucrop.InputUri", uriFromFile);
                    extras.putParcelable("com.yalantis.ucrop.OutputUri", uriFromFile2);
                    ArrayList arrayList = this.f14348iiIIi11;
                    AspectRatio aspectRatio = (arrayList == null || arrayList.size() <= i) ? null : (AspectRatio) this.f14348iiIIi11.get(i);
                    extras.putFloat("com.yalantis.ucrop.AspectRatioX", aspectRatio != null ? aspectRatio.I1I() : -1.0f);
                    extras.putFloat("com.yalantis.ucrop.AspectRatioY", aspectRatio != null ? aspectRatio.Ilil() : -1.0f);
                    this.f14338I1L11L.add(UCropFragment.iIi1(extras));
                }
            }
            i++;
        }
        if (this.f29390iIilII1.size() == 0) {
            throw new IllegalArgumentException("No clipping data sources are available");
        }
        m9250l();
        LL1IL((UCropFragment) this.f14338I1L11L.get(m9248llL1ii()), m9248llL1ii());
        this.f29389iI.m9239lLi1LL(m9248llL1ii());
    }

    /* JADX INFO: renamed from: 丨l丨, reason: contains not printable characters */
    public final void m9250l() {
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_gallery);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new GridSpacingItemDecoration(Integer.MAX_VALUE, I1I.IL1Iii(this, 6.0f), true));
        }
        recyclerView.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(this, R$anim.ucrop_layout_animation_fall_down));
        recyclerView.setBackgroundResource(getIntent().getIntExtra("com.yalantis.ucrop.GalleryBarBackground", R$drawable.ucrop_gallery_bg));
        UCropGalleryAdapter uCropGalleryAdapter = new UCropGalleryAdapter(this.f29390iIilII1);
        this.f29389iI = uCropGalleryAdapter;
        uCropGalleryAdapter.setOnItemClickListener(new IL1Iii());
        recyclerView.setAdapter(this.f29389iI);
    }

    private void I11li1() {
        Intent intent = getIntent();
        boolean booleanExtra = intent.getBooleanExtra("com.yalantis.ucrop.isDarkStatusBarBlack", false);
        int intExtra = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R$color.ucrop_color_statusbar));
        this.f14344LlIl = intExtra;
        p244iL1II.IL1Iii.IL1Iii(this, intExtra, intExtra, booleanExtra);
    }

    /* JADX INFO: renamed from: lI丨II, reason: contains not printable characters */
    private void m9244lIII(Intent intent) {
        this.f14348iiIIi11 = getIntent().getParcelableArrayListExtra("com.yalantis.ucrop.MultipleAspectRatio");
        this.f14345LlLiLL = intent.getBooleanExtra("com.yalantis.ucrop.ForbidCropGifWebp", false);
        this.f14343LIl = intent.getStringExtra("com.yalantis.ucrop.CropOutputFileName");
        this.f14344LlIl = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R$color.ucrop_color_statusbar));
        this.f14342L11 = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", ContextCompat.getColor(this, R$color.ucrop_color_toolbar));
        this.f29387LLL = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", ContextCompat.getColor(this, R$color.ucrop_color_toolbar_widget));
        this.f14339IIiI = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", R$drawable.ucrop_ic_cross);
        this.f14351lliiI1 = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", R$drawable.ucrop_ic_done);
        this.f14350ill = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.f14353 = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarTitleTextSize", 18);
        String string = this.f14350ill;
        if (string == null) {
            string = getResources().getString(R$string.ucrop_label_edit_photo);
        }
        this.f14350ill = string;
        m9242LlLLL();
    }

    /* JADX INFO: renamed from: 丨丨丨1丨, reason: contains not printable characters */
    private void m92461(int i) {
        Window window = getWindow();
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    public final void LL1IL(UCropFragment uCropFragment, int i) {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (!uCropFragment.isAdded()) {
            UCropFragment uCropFragment2 = this.f14340ILLIi;
            if (uCropFragment2 != null) {
                fragmentTransactionBeginTransaction.hide(uCropFragment2);
            }
            fragmentTransactionBeginTransaction.add(R$id.fragment_container, uCropFragment, UCropFragment.f29370ill1LI1l + "-" + i);
        } else {
            fragmentTransactionBeginTransaction.hide(this.f14340ILLIi).show(uCropFragment);
            uCropFragment.Lil();
        }
        this.f14352li11 = i;
        this.f14340ILLIi = uCropFragment;
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final String iIi1() {
        File file;
        String stringExtra = getIntent().getStringExtra("com.yalantis.ucrop.CropOutputDir");
        if (stringExtra != null && !"".equals(stringExtra)) {
            file = new File(stringExtra);
        } else {
            file = new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath(), "Sandbox");
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + File.separator;
    }

    public final void iIlLiL(Intent intent) {
        Throwable thIL1Iii = com.yalantis.ucrop.IL1Iii.IL1Iii(intent);
        if (thIL1Iii != null) {
            Toast.makeText(this, thIL1Iii.getMessage(), 1).show();
        } else {
            Toast.makeText(this, "Unexpected error", 0).show();
        }
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public final String m9247lIlii(String str) {
        if (iILLL1.m10546il(str)) {
            return iILLL1.m10545lLi1LL(this, Uri.parse(str));
        }
        return iILLL1.m10545lLi1LL(this, Uri.fromFile(new File(str)));
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public final int m9248llL1ii() {
        ArrayList<String> stringArrayList;
        Bundle extras = getIntent().getExtras();
        if (extras != null && (stringArrayList = extras.getStringArrayList("com.yalantis.ucrop.SkipCropMimeType")) != null && stringArrayList.size() > 0) {
            this.f14347iILilI.addAll(stringArrayList);
            int i = -1;
            for (int i2 = 0; i2 < this.f29390iIilII1.size(); i2++) {
                i++;
                if (!this.f14347iILilI.contains(m9247lIlii((String) this.f29390iIilII1.get(i2)))) {
                    break;
                }
            }
            if (i != -1 && i <= this.f14338I1L11L.size()) {
                return i;
            }
        }
        return 0;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        I11li1();
        setContentView(R$layout.ucrop_activity_multiple);
        m9244lIII(getIntent());
        m9249lL(getIntent());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.ucrop_menu_activity, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_loader);
        Drawable icon = menuItemFindItem.getIcon();
        if (icon != null) {
            try {
                icon.mutate();
                icon.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.f29387LLL, BlendModeCompat.SRC_ATOP));
                menuItemFindItem.setIcon(icon);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
            ((Animatable) menuItemFindItem.getIcon()).start();
        }
        MenuItem menuItemFindItem2 = menu.findItem(R$id.menu_crop);
        Drawable drawable = ContextCompat.getDrawable(this, this.f14351lliiI1);
        if (drawable != null) {
            drawable.mutate();
            drawable.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.f29387LLL, BlendModeCompat.SRC_ATOP));
            menuItemFindItem2.setIcon(drawable);
            return true;
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        p128i1Ii11l.ILil.IL1Iii();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.menu_crop) {
            UCropFragment uCropFragment = this.f14340ILLIi;
            if (uCropFragment != null && uCropFragment.isAdded()) {
                this.f14340ILLIi.m9229ILl();
            }
        } else if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
