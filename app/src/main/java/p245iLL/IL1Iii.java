package p245iLL;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import p007IILLi.I1I;
import p007IILLi.ILil;
import p112iilIl.IiL;
import p112iilIl.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class IL1Iii extends AsyncTask {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final RectF f33581I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final WeakReference f33582IL1Iii;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public final String f33583ILL;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Bitmap f33584ILil;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public final Uri f19809ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public float f33585Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final RectF f19810IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final int f19811IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public final ILil f33586Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public final iLLlI.IL1Iii f33587LlLI1;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final String f19812Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final Bitmap.CompressFormat f19813L11I;

    /* JADX INFO: renamed from: iIi1, reason: collision with root package name */
    public int f33588iIi1;

    /* JADX INFO: renamed from: iIlLiL, reason: collision with root package name */
    public int f33589iIlLiL;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final int f19814iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final Uri f19815lIiI;

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public int f19816lIlii;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public int f19817llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float f19818lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final int f19819il;

    public final boolean I1I() throws Throwable {
        Context context = (Context) this.f33582IL1Iii.get();
        if (context == null) {
            return false;
        }
        if (this.f19814iILLL1 > 0 && this.f19811IiL > 0) {
            float fWidth = this.f33581I1I.width() / this.f33585Ilil;
            float fHeight = this.f33581I1I.height() / this.f33585Ilil;
            int i = this.f19814iILLL1;
            if (fWidth > i || fHeight > this.f19811IiL) {
                float fMin = Math.min(i / fWidth, this.f19811IiL / fHeight);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.f33584ILil, Math.round(r3.getWidth() * fMin), Math.round(this.f33584ILil.getHeight() * fMin), false);
                Bitmap bitmap = this.f33584ILil;
                if (bitmap != bitmapCreateScaledBitmap) {
                    bitmap.recycle();
                }
                this.f33584ILil = bitmapCreateScaledBitmap;
                this.f33585Ilil /= fMin;
            }
        }
        if (this.f19818lLi1LL != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f19818lLi1LL, this.f33584ILil.getWidth() / 2, this.f33584ILil.getHeight() / 2);
            Bitmap bitmap2 = this.f33584ILil;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), this.f33584ILil.getHeight(), matrix, true);
            Bitmap bitmap3 = this.f33584ILil;
            if (bitmap3 != bitmapCreateBitmap) {
                bitmap3.recycle();
            }
            this.f33584ILil = bitmapCreateBitmap;
        }
        this.f33588iIi1 = Math.round((this.f33581I1I.left - this.f19810IL.left) / this.f33585Ilil);
        this.f33589iIlLiL = Math.round((this.f33581I1I.top - this.f19810IL.top) / this.f33585Ilil);
        this.f19817llL1ii = Math.round(this.f33581I1I.width() / this.f33585Ilil);
        int iRound = Math.round(this.f33581I1I.height() / this.f33585Ilil);
        this.f19816lIlii = iRound;
        if (!m16383iILLL1(this.f19817llL1ii, iRound)) {
            if (Build.VERSION.SDK_INT < 29 || !iILLL1.m10546il(this.f33583ILL)) {
                iILLL1.IL1Iii(this.f33583ILL, this.f19812Ll1);
            } else {
                iILLL1.m10547lL(context.getContentResolver().openInputStream(Uri.parse(this.f33583ILL)), new FileOutputStream(this.f19812Ll1));
            }
            return false;
        }
        IL1Iii();
        m16384lLi1LL(Bitmap.createBitmap(this.f33584ILil, this.f33588iIi1, this.f33589iIlLiL, this.f19817llL1ii, this.f19816lIlii));
        if (!this.f19813L11I.equals(Bitmap.CompressFormat.JPEG)) {
            return true;
        }
        ILil(context);
        return true;
    }

    public final void IL1Iii() {
        if (this.f33588iIi1 < 0) {
            this.f33588iIi1 = 0;
            this.f19817llL1ii = this.f33584ILil.getWidth();
        }
        if (this.f33589iIlLiL < 0) {
            this.f33589iIlLiL = 0;
            this.f19816lIlii = this.f33584ILil.getHeight();
        }
    }

    public final void ILil(Context context) throws Throwable {
        boolean zILL = p112iilIl.IL1Iii.ILL(this.f19815lIiI);
        boolean zILL2 = p112iilIl.IL1Iii.ILL(this.f19809ILl);
        if (zILL && zILL2) {
            IiL.ILil(context, this.f19817llL1ii, this.f19816lIlii, this.f19815lIiI, this.f19809ILl);
            return;
        }
        if (zILL) {
            IiL.I1I(context, this.f19817llL1ii, this.f19816lIlii, this.f19815lIiI, this.f19812Ll1);
        } else if (zILL2) {
            IiL.m10527IL(context, new ExifInterface(this.f33583ILL), this.f19817llL1ii, this.f19816lIlii, this.f19809ILl);
        } else {
            IiL.Ilil(new ExifInterface(this.f33583ILL), this.f19817llL1ii, this.f19816lIlii, this.f19812Ll1);
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Throwable th) {
        iLLlI.IL1Iii iL1Iii = this.f33587LlLI1;
        if (iL1Iii != null) {
            if (th == null) {
                this.f33587LlLI1.IL1Iii(p112iilIl.IL1Iii.ILL(this.f19809ILl) ? this.f19809ILl : Uri.fromFile(new File(this.f19812Ll1)), this.f33588iIi1, this.f33589iIlLiL, this.f19817llL1ii, this.f19816lIlii);
            } else {
                iL1Iii.ILil(th);
            }
        }
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.f33584ILil;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.f19810IL.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        if (this.f19809ILl == null) {
            return new NullPointerException("ImageOutputUri is null");
        }
        try {
            I1I();
            this.f33584ILil = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m16384lLi1LL(Bitmap bitmap) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        OutputStream outputStreamOpenOutputStream;
        Context context = (Context) this.f33582IL1Iii.get();
        if (context == null) {
            return;
        }
        OutputStream outputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(this.f19809ILl);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (IOException e) {
                e = e;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            bitmap.compress(this.f19813L11I, this.f19819il, byteArrayOutputStream);
            outputStreamOpenOutputStream.write(byteArrayOutputStream.toByteArray());
            bitmap.recycle();
            p112iilIl.IL1Iii.I1I(outputStreamOpenOutputStream);
            p112iilIl.IL1Iii.I1I(byteArrayOutputStream);
        } catch (IOException e3) {
            e = e3;
            outputStream = outputStreamOpenOutputStream;
            try {
                e.getLocalizedMessage();
                p112iilIl.IL1Iii.I1I(outputStream);
                p112iilIl.IL1Iii.I1I(byteArrayOutputStream);
            } catch (Throwable th3) {
                th = th3;
                p112iilIl.IL1Iii.I1I(outputStream);
                p112iilIl.IL1Iii.I1I(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStream = outputStreamOpenOutputStream;
            p112iilIl.IL1Iii.I1I(outputStream);
            p112iilIl.IL1Iii.I1I(byteArrayOutputStream);
            throw th;
        }
    }

    public IL1Iii(Context context, Bitmap bitmap, I1I i1i, p007IILLi.IL1Iii iL1Iii, iLLlI.IL1Iii iL1Iii2) {
        this.f33582IL1Iii = new WeakReference(context);
        this.f33584ILil = bitmap;
        this.f33581I1I = i1i.IL1Iii();
        this.f19810IL = i1i.I1I();
        this.f33585Ilil = i1i.m260IL();
        this.f19818lLi1LL = i1i.ILil();
        this.f19814iILLL1 = iL1Iii.m262IiL();
        this.f19811IiL = iL1Iii.m263L11I();
        this.f19813L11I = iL1Iii.IL1Iii();
        this.f19819il = iL1Iii.ILil();
        this.f33583ILL = iL1Iii.m265lLi1LL();
        this.f19812Ll1 = iL1Iii.m264iILLL1();
        this.f19815lIiI = iL1Iii.I1I();
        this.f19809ILl = iL1Iii.m261IL();
        this.f33586Lil = iL1Iii.Ilil();
        this.f33587LlLI1 = iL1Iii2;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final boolean m16383iILLL1(int i, int i2) {
        int iRound = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.f19814iILLL1 <= 0 || this.f19811IiL <= 0) {
            float f = iRound;
            if (Math.abs(this.f33581I1I.left - this.f19810IL.left) <= f && Math.abs(this.f33581I1I.top - this.f19810IL.top) <= f && Math.abs(this.f33581I1I.bottom - this.f19810IL.bottom) <= f && Math.abs(this.f33581I1I.right - this.f19810IL.right) <= f && this.f19818lLi1LL == 0.0f) {
                return false;
            }
        }
        return true;
    }
}
