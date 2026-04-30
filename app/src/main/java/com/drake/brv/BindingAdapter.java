package com.drake.brv;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.NoSuchPropertyException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewUtils;
import androidx.viewbinding.ViewBinding;
import com.drake.brv.BindingAdapter;
import com.drake.brv.animation.AlphaItemAnimation;
import com.drake.brv.animation.ItemAnimation;
import com.drake.brv.animation.ScaleItemAnimation;
import com.drake.brv.animation.SlideBottomItemAnimation;
import com.drake.brv.animation.SlideLeftItemAnimation;
import com.drake.brv.animation.SlideRightItemAnimation;
import com.drake.brv.annotaion.AnimationType;
import com.drake.brv.item.ItemAttached;
import com.drake.brv.item.ItemBind;
import com.drake.brv.item.ItemExpand;
import com.drake.brv.item.ItemHover;
import com.drake.brv.item.ItemPosition;
import com.drake.brv.item.ItemStableId;
import com.drake.brv.listener.DefaultItemTouchCallback;
import com.drake.brv.listener.ItemDifferCallback;
import com.drake.brv.listener.OnBindViewHolderListener;
import com.drake.brv.listener.OnDebounceClickListenerKt;
import com.drake.brv.listener.OnHoverAttachListener;
import com.drake.brv.listener.ProxyDiffCallback;
import com.drake.brv.reflect.TypeListKt;
import com.drake.brv.utils.BRV;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.smartdigimkt.q0.b;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KType;
import org.greenrobot.osgi.framework.AdminPermission;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 Ô\u00012\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0004Ó\u0001Ô\u0001B\u0005¢\u0006\u0002\u0010\u0003J(\u0010\u008f\u0001\u001a\u00020\"2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00062\t\b\u0003\u0010\u0091\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0092\u0001\u001a\u00020\fJ(\u0010\u0093\u0001\u001a\u00020\"2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00062\t\b\u0003\u0010\u0091\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0092\u0001\u001a\u00020\fJ8\u0010\u0094\u0001\u001a\u00020\"\"\u0007\b\u0000\u0010\u0095\u0001\u0018\u00012 \b\b\u0010\u0096\u0001\u001a\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150!¢\u0006\u0002\b#H\u0086\bø\u0001\u0000J1\u0010\u0097\u0001\u001a\u00020\"2\u0010\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00192\t\b\u0002\u0010\u0092\u0001\u001a\u00020\f2\t\b\u0003\u0010\u0091\u0001\u001a\u00020\u0015H\u0007JH\u0010\u0098\u0001\u001a\u00020\"\"\u0007\b\u0000\u0010\u0095\u0001\u0018\u000120\b\b\u0010\u0096\u0001\u001a)\u0012\u0005\u0012\u0003H\u0095\u0001\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(j\u0012\u0004\u0012\u00020\u00150!¢\u0006\u0002\b#H\u0086\bø\u0001\u0000J\u001e\u0010\u0098\u0001\u001a\u00020\"\"\u0007\b\u0000\u0010\u0095\u0001\u0018\u00012\t\b\u0001\u0010\u0099\u0001\u001a\u00020\u0015H\u0086\bJ\u0011\u0010\u009a\u0001\u001a\u00020\"2\b\b\u0002\u0010k\u001a\u00020\fJ\u0007\u0010\u009b\u0001\u001a\u00020\"J\u0011\u0010\u009c\u0001\u001a\u00020\"2\b\b\u0001\u0010j\u001a\u00020\u0015J\u0012\u0010\u009d\u0001\u001a\u00020\"2\t\b\u0002\u0010\u0092\u0001\u001a\u00020\fJ\u0012\u0010\u009e\u0001\u001a\u00020\"2\t\b\u0002\u0010\u0092\u0001\u001a\u00020\fJ\u001c\u0010\u009f\u0001\u001a\u00020\u00152\b\b\u0001\u0010j\u001a\u00020\u00152\t\b\u0003\u0010 \u0001\u001a\u00020\u0015J'\u0010¡\u0001\u001a\u00020\u00152\b\b\u0001\u0010j\u001a\u00020\u00152\t\b\u0002\u0010¢\u0001\u001a\u00020\f2\t\b\u0003\u0010 \u0001\u001a\u00020\u0015J'\u0010£\u0001\u001a\u00020\u00152\b\b\u0001\u0010j\u001a\u00020\u00152\t\b\u0002\u0010¢\u0001\u001a\u00020\f2\t\b\u0003\u0010 \u0001\u001a\u00020\u0015J?\u0010¤\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000b\b\u0002\u0010¡\u0001\u001a\u0004\u0018\u00010\f2\t\b\u0003\u0010 \u0001\u001a\u00020\u0015H\u0002¢\u0006\u0003\u0010¥\u0001J\u0017\u0010¦\u0001\u001a\b\u0018\u00010\u0002R\u00020\u00002\u0006\u0010j\u001a\u00020\u0015H\u0002J\u0015\u0010§\u0001\u001a\t\u0012\u0005\u0012\u0003H\u0095\u00010\u0019\"\u0005\b\u0000\u0010\u0095\u0001J\t\u0010¨\u0001\u001a\u00020\u0015H\u0016J\u0011\u0010©\u0001\u001a\u00020(2\u0006\u0010j\u001a\u00020\u0015H\u0016J\u0011\u0010ª\u0001\u001a\u00020\u00152\u0006\u0010j\u001a\u00020\u0015H\u0016J\u001f\u0010«\u0001\u001a\u0003H\u0095\u0001\"\u0005\b\u0000\u0010\u0095\u00012\b\b\u0001\u0010j\u001a\u00020\u0015¢\u0006\u0003\u0010¬\u0001J$\u0010\u00ad\u0001\u001a\u0005\u0018\u0001H\u0095\u0001\"\u0007\b\u0000\u0010\u0095\u0001\u0018\u00012\u0006\u0010j\u001a\u00020\u0015H\u0086\b¢\u0006\u0003\u0010¬\u0001J\u0007\u0010®\u0001\u001a\u00020\fJ\u0011\u0010¯\u0001\u001a\u00020\f2\b\b\u0001\u0010j\u001a\u00020\u0015J\u0011\u0010°\u0001\u001a\u00020\f2\b\b\u0001\u0010j\u001a\u00020\u0015J\u000f\u0010±\u0001\u001a\u00020\f2\u0006\u0010j\u001a\u00020\u0015J\u0011\u0010²\u0001\u001a\u00020\f2\b\b\u0001\u0010j\u001a\u00020\u0015J\u001c\u0010³\u0001\u001a\u00020\f2\b\b\u0001\u0010j\u001a\u00020\u00152\t\b\u0001\u0010´\u0001\u001a\u00020\u0015J\u0013\u0010µ\u0001\u001a\u00020\"2\b\u0010¶\u0001\u001a\u00030\u0080\u0001H\u0016J$\u0010`\u001a\u00020\"2\u001c\u0010\u0096\u0001\u001a\u0017\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\"0a¢\u0006\u0002\b#J\u001e\u0010·\u0001\u001a\u00020\"2\u000b\u0010¸\u0001\u001a\u00060\u0002R\u00020\u00002\u0006\u0010j\u001a\u00020\u0015H\u0016J,\u0010·\u0001\u001a\u00020\"2\u000b\u0010¸\u0001\u001a\u00060\u0002R\u00020\u00002\u0006\u0010j\u001a\u00020\u00152\f\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016JT\u0010f\u001a\u00020\"2L\u0010\u0096\u0001\u001aG\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(j\u0012\u0013\u0012\u00110\f¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(k\u0012\u0013\u0012\u00110\f¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(l\u0012\u0004\u0012\u00020\"0gJI\u0010m\u001a\u00020\"2\u000e\b\u0001\u0010¹\u0001\u001a\u00030º\u0001\"\u00020\u001521\u0010\u0096\u0001\u001a,\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#J9\u0010o\u001a\u00020\"21\u0010\u0096\u0001\u001a,\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(p\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#J\u001f\u0010»\u0001\u001a\u00060\u0002R\u00020\u00002\b\u0010¼\u0001\u001a\u00030½\u00012\u0006\u0010p\u001a\u00020\u0015H\u0016J*\u0010q\u001a\u00020\"2\"\u0010\u0096\u0001\u001a\u001d\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#JJ\u0010¾\u0001\u001a\u00020\"2\u000e\b\u0001\u0010¹\u0001\u001a\u00030º\u0001\"\u00020\u001521\u0010\u0096\u0001\u001a,\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#JI\u0010x\u001a\u00020\"2\u000e\b\u0001\u0010¹\u0001\u001a\u00030º\u0001\"\u00020\u001521\u0010\u0096\u0001\u001a,\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#J?\u0010y\u001a\u00020\"27\u0010\u0096\u0001\u001a2\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(z\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#JT\u0010{\u001a\u00020\"2L\u0010\u0096\u0001\u001aG\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(j\u0012\u0013\u0012\u00110\f¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(|\u0012\u0013\u0012\u00110\f¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(}\u0012\u0004\u0012\u00020\"0gJ\u0016\u0010¿\u0001\u001a\u00020\"2\u000b\u0010¸\u0001\u001a\u00060\u0002R\u00020\u0000H\u0016J\u0016\u0010À\u0001\u001a\u00020\"2\u000b\u0010¸\u0001\u001a\u00060\u0002R\u00020\u0000H\u0016J\u001d\u0010Á\u0001\u001a\u00020\"2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00062\t\b\u0002\u0010\u0092\u0001\u001a\u00020\fJ\u001d\u0010Â\u0001\u001a\u00020\"2\t\b\u0003\u0010\u0091\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0092\u0001\u001a\u00020\fJ\u001d\u0010Ã\u0001\u001a\u00020\"2\t\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00062\t\b\u0002\u0010\u0092\u0001\u001a\u00020\fJ\u001d\u0010Ä\u0001\u001a\u00020\"2\t\b\u0003\u0010\u0091\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u0092\u0001\u001a\u00020\fJ\u000f\u0010Å\u0001\u001a\u00020\"2\u0006\u0010D\u001a\u00020EJ\u0011\u0010Å\u0001\u001a\u00020\"2\b\u0010Æ\u0001\u001a\u00030Ç\u0001J\u0017\u0010È\u0001\u001a\u00020\"2\u000e\b\u0001\u0010É\u0001\u001a\u00030º\u0001\"\u00020\u0015J\u0019\u0010Ê\u0001\u001a\u00020\"2\b\b\u0001\u0010j\u001a\u00020\u00152\u0006\u0010k\u001a\u00020\fJ3\u0010Ë\u0001\u001a\u00020\"2\u0011\u0010Ì\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00192\t\b\u0002\u0010Í\u0001\u001a\u00020\f2\f\b\u0002\u0010Î\u0001\u001a\u0005\u0018\u00010Ï\u0001J\u0007\u0010Ð\u0001\u001a\u00020\"J\u000f\u0010Ð\u0001\u001a\u00020\"2\u0006\u0010|\u001a\u00020\fJ=\u0010m\u001a\u00020\"*\u00020\u001521\u0010Ñ\u0001\u001a,\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#J>\u0010¾\u0001\u001a\u00020\"*\u00020\u001521\u0010Ñ\u0001\u001a,\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#J=\u0010x\u001a\u00020\"*\u00020\u001521\u0010Ñ\u0001\u001a,\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\"0!¢\u0006\u0002\b#J\u000b\u0010Ò\u0001\u001a\u00020\u0015*\u00020\u0015R$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\bR|\u0010\u001e\u001ap\u0012\u0004\u0012\u00020\u0015\u0012-\u0012+\u0012!\u0012\u001f\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#\u0012\u0004\u0012\u00020\f0 0\u001fj7\u0012\u0004\u0012\u00020\u0015\u0012-\u0012+\u0012!\u0012\u001f\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#\u0012\u0004\u0012\u00020\f0 `$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u000e\"\u0004\b/\u0010\u0010R\u0011\u00100\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b1\u0010\u0017R4\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00192\u000e\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\b\"\u0004\b5\u0010\nR\u0011\u00106\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b7\u0010\u0017R4\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00192\u000e\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0019@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\b\"\u0004\b:\u0010\nR\u001a\u0010;\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u000e\"\u0004\b=\u0010\u0010R4\u0010>\u001a%\u0012\u0004\u0012\u00020@\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150!¢\u0006\u0002\b#0?¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u000e\u0010C\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010F\u001a\u00020GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR(\u0010M\u001a\u0004\u0018\u00010L2\b\u00102\u001a\u0004\u0018\u00010L@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u000e\u0010R\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000Rd\u0010S\u001aX\u0012\u0004\u0012\u00020\u0015\u0012!\u0012\u001f\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#0\u001fj+\u0012\u0004\u0012\u00020\u0015\u0012!\u0012\u001f\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#`$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010T\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\bU\u0010\u0017R\u001a\u0010V\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0017\"\u0004\bX\u0010YR8\u0010Z\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00192\u0010\u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00198F@GX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010\b\"\u0004\b\\\u0010\nR4\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u000e\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010\b\"\u0004\b_\u0010\nR%\u0010`\u001a\u0019\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\"\u0018\u00010a¢\u0006\u0002\b#X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010b\u001a\b\u0012\u0004\u0012\u00020c0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\b\"\u0004\be\u0010\nRU\u0010f\u001aI\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(j\u0012\u0013\u0012\u00110\f¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(k\u0012\u0013\u0012\u00110\f¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(l\u0012\u0004\u0012\u00020\"\u0018\u00010gX\u0082\u000e¢\u0006\u0002\n\u0000R:\u0010m\u001a.\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#X\u0082\u000e¢\u0006\u0002\n\u0000R:\u0010o\u001a.\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(p\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010q\u001a\u001f\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010r\u001a\u0004\u0018\u00010sX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR:\u0010x\u001a.\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010y\u001a4\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(z\u0012\u0004\u0012\u00020\"\u0018\u00010!¢\u0006\u0002\b#X\u0082\u000e¢\u0006\u0002\n\u0000RU\u0010{\u001aI\u0012\u0013\u0012\u00110\u0015¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(j\u0012\u0013\u0012\u00110\f¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(|\u0012\u0013\u0012\u00110\f¢\u0006\f\bh\u0012\b\bi\u0012\u0004\b\b(}\u0012\u0004\u0012\u00020\"\u0018\u00010gX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010~\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001d\u0010\u0085\u0001\u001a\u00020\fX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u000e\"\u0005\b\u0087\u0001\u0010\u0010R'\u0010\u0088\u0001\u001a\u00020\f2\u0006\u00102\u001a\u00020\f@FX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u000e\"\u0005\b\u008a\u0001\u0010\u0010R \u0010|\u001a\u00020\f2\u0007\u0010\u008b\u0001\u001a\u00020\f@BX\u0086\u000e¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u000eR6\u0010\u008d\u0001\u001a%\u0012\u0004\u0012\u00020@\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150!¢\u0006\u0002\b#0?¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010B\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006Õ\u0001"}, d2 = {"Lcom/drake/brv/BindingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/drake/brv/BindingAdapter$BindingViewHolder;", "()V", "_data", "", "", "get_data", "()Ljava/util/List;", "set_data", "(Ljava/util/List;)V", "animationEnabled", "", "getAnimationEnabled", "()Z", "setAnimationEnabled", "(Z)V", "animationRepeat", "getAnimationRepeat", "setAnimationRepeat", "checkableCount", "", "getCheckableCount", "()I", "checkableItemTypeList", "", "checkedCount", "getCheckedCount", "checkedPosition", "getCheckedPosition", "clickListeners", "Ljava/util/HashMap;", "Lkotlin/Pair;", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/collections/HashMap;", AdminPermission.CONTEXT, "Landroid/content/Context;", "debounceClickInterval", "", "getDebounceClickInterval", "()J", "setDebounceClickInterval", "(J)V", "expandAnimationEnabled", "getExpandAnimationEnabled", "setExpandAnimationEnabled", "footerCount", "getFooterCount", "value", "footers", "getFooters", "setFooters", "headerCount", "getHeaderCount", "headers", "getHeaders", "setHeaders", "hoverEnabled", "getHoverEnabled", "setHoverEnabled", "interfacePool", "", "Lkotlin/reflect/KType;", "getInterfacePool", "()Ljava/util/Map;", "isFirst", "itemAnimation", "Lcom/drake/brv/animation/ItemAnimation;", "itemDifferCallback", "Lcom/drake/brv/listener/ItemDifferCallback;", "getItemDifferCallback", "()Lcom/drake/brv/listener/ItemDifferCallback;", "setItemDifferCallback", "(Lcom/drake/brv/listener/ItemDifferCallback;)V", "Landroidx/recyclerview/widget/ItemTouchHelper;", "itemTouchHelper", "getItemTouchHelper", "()Landroidx/recyclerview/widget/ItemTouchHelper;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/ItemTouchHelper;)V", "lastPosition", "longClickListeners", "modelCount", "getModelCount", "modelId", "getModelId", "setModelId", "(I)V", "models", "getModels", "setModels", "mutable", "getMutable", "setMutable", "onBind", "Lkotlin/Function1;", "onBindViewHolders", "Lcom/drake/brv/listener/OnBindViewHolderListener;", "getOnBindViewHolders", "setOnBindViewHolders", "onChecked", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", b.b0, "checked", "allChecked", "onClick", "viewId", "onCreate", "viewType", "onExpand", "onHoverAttachListener", "Lcom/drake/brv/listener/OnHoverAttachListener;", "getOnHoverAttachListener", "()Lcom/drake/brv/listener/OnHoverAttachListener;", "setOnHoverAttachListener", "(Lcom/drake/brv/listener/OnHoverAttachListener;)V", "onLongClick", "onPayload", "payloads", "onToggle", "toggleMode", "end", "previousExpandPosition", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "singleExpandMode", "getSingleExpandMode", "setSingleExpandMode", "singleMode", "getSingleMode", "setSingleMode", "<set-?>", "getToggleMode", "typePool", "getTypePool", "addFooter", "model", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION, "addHeader", "addInterfaceType", "M", "block", "addModels", "addType", "layout", "checkedAll", "checkedReverse", "checkedSwitch", "clearFooter", "clearHeader", "collapse", "depth", "expand", "scrollTop", "expandOrCollapse", "flat", "(Ljava/util/List;Ljava/lang/Boolean;I)Ljava/util/List;", "getBindViewHolder", "getCheckedModels", "getItemCount", "getItemId", "getItemViewType", "getModel", "(I)Ljava/lang/Object;", "getModelOrNull", "isCheckedAll", "isFooter", "isHeader", "isHover", "isModel", "isSameGroup", "otherPosition", "onAttachedToRecyclerView", "recyclerView", "onBindViewHolder", "holder", "id", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onFastClick", "onViewAttachedToWindow", "onViewDetachedFromWindow", "removeFooter", "removeFooterAt", "removeHeader", "removeHeaderAt", "setAnimation", "animationType", "Lcom/drake/brv/annotaion/AnimationType;", "setCheckableType", "checkableItemType", "setChecked", "setDifferModels", "newModels", "detectMoves", "commitCallback", "Ljava/lang/Runnable;", "toggle", "listener", "toModelPosition", "BindingViewHolder", "Companion", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class BindingAdapter extends RecyclerView.Adapter<BindingViewHolder> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<Boolean> dataBindingEnable$delegate = LazyKt.lazy(new Function0<Boolean>() { // from class: com.drake.brv.BindingAdapter$Companion$dataBindingEnable$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            boolean z;
            try {
                int i = DataBindingUtil.f23615IL1Iii;
                z = true;
            } catch (Throwable unused) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    @Nullable
    private List<Object> _data;
    private boolean animationEnabled;
    private boolean animationRepeat;

    @Nullable
    private List<Integer> checkableItemTypeList;

    @NotNull
    private final List<Integer> checkedPosition;

    @NotNull
    private final HashMap<Integer, Pair<Function2<BindingViewHolder, Integer, Unit>, Boolean>> clickListeners;

    @Nullable
    private Context context;
    private long debounceClickInterval;
    private boolean expandAnimationEnabled;

    @NotNull
    private List<? extends Object> footers;

    @NotNull
    private List<? extends Object> headers;
    private boolean hoverEnabled;

    @NotNull
    private final Map<KType, Function2<Object, Integer, Integer>> interfacePool;
    private boolean isFirst;

    @NotNull
    private ItemAnimation itemAnimation;

    @NotNull
    private ItemDifferCallback itemDifferCallback;

    @Nullable
    private ItemTouchHelper itemTouchHelper;
    private int lastPosition;

    @NotNull
    private final HashMap<Integer, Function2<BindingViewHolder, Integer, Unit>> longClickListeners;
    private int modelId;

    @Nullable
    private Function1<? super BindingViewHolder, Unit> onBind;

    @NotNull
    private List<OnBindViewHolderListener> onBindViewHolders = new ArrayList();

    @Nullable
    private Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> onChecked;

    @Nullable
    private Function2<? super BindingViewHolder, ? super Integer, Unit> onClick;

    @Nullable
    private Function2<? super BindingViewHolder, ? super Integer, Unit> onCreate;

    @Nullable
    private Function2<? super BindingViewHolder, ? super Boolean, Unit> onExpand;

    @Nullable
    private OnHoverAttachListener onHoverAttachListener;

    @Nullable
    private Function2<? super BindingViewHolder, ? super Integer, Unit> onLongClick;

    @Nullable
    private Function2<? super BindingViewHolder, ? super List<Object>, Unit> onPayload;

    @Nullable
    private Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> onToggle;
    private int previousExpandPosition;

    @Nullable
    private RecyclerView rv;
    private boolean singleExpandMode;
    private boolean singleMode;
    private boolean toggleMode;

    @NotNull
    private final Map<KType, Function2<Object, Integer, Integer>> typePool;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\tH\u0000¢\u0006\u0002\b)J\u0010\u0010*\u001a\u00020\u00182\b\b\u0003\u0010+\u001a\u00020\u0018J\u001a\u0010,\u001a\u00020\u00182\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0003\u0010+\u001a\u00020\u0018J\u001a\u0010/\u001a\u00020\u00182\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0003\u0010+\u001a\u00020\u0018J\u0006\u00100\u001a\u00020\u0018J\f\u00101\u001a\b\u0018\u00010\u0000R\u00020\u000eJ!\u00102\u001a\u0002H3\"\n\b\u0000\u00103*\u0004\u0018\u00010\u00032\b\b\u0001\u00104\u001a\u00020\u0018¢\u0006\u0002\u00105J\u001a\u00106\u001a\u0002H7\"\n\b\u0000\u00107\u0018\u0001*\u00020\u001fH\u0086\b¢\u0006\u0002\u0010#J\u001c\u00108\u001a\u0004\u0018\u0001H7\"\n\b\u0000\u00107\u0018\u0001*\u00020\u001fH\u0086\b¢\u0006\u0002\u0010#J\u0011\u00109\u001a\u0002H:\"\u0004\b\u0000\u0010:¢\u0006\u0002\u0010\fJ\u0018\u0010;\u001a\u0004\u0018\u0001H:\"\u0006\b\u0000\u0010:\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\fR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR&\u0010\u0005\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006<"}, d2 = {"Lcom/drake/brv/BindingAdapter$BindingViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/drake/brv/BindingAdapter;Landroid/view/View;)V", "viewBinding", "Landroidx/databinding/ViewDataBinding;", "(Lcom/drake/brv/BindingAdapter;Landroidx/databinding/ViewDataBinding;)V", "<set-?>", "", "_data", "get_data", "()Ljava/lang/Object;", "adapter", "Lcom/drake/brv/BindingAdapter;", "getAdapter", "()Lcom/drake/brv/BindingAdapter;", AdminPermission.CONTEXT, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "modelPosition", "", "getModelPosition", "()I", ViewHierarchyConstants.TAG_KEY, "getTag", "setTag", "(Ljava/lang/Object;)V", "Landroidx/viewbinding/ViewBinding;", "getViewBinding$annotations", "()V", "getViewBinding", "()Landroidx/viewbinding/ViewBinding;", "setViewBinding", "(Landroidx/viewbinding/ViewBinding;)V", "bind", "", "model", "bind$brv_release", "collapse", "depth", "expand", "scrollTop", "", "expandOrCollapse", "findParentPosition", "findParentViewHolder", "findView", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "id", "(I)Landroid/view/View;", "getBinding", "B", "getBindingOrNull", "getModel", "M", "getModelOrNull", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class BindingViewHolder extends RecyclerView.ViewHolder {
        private Object _data;

        @NotNull
        private final BindingAdapter adapter;

        @NotNull
        private Context context;

        @Nullable
        private Object tag;
        final /* synthetic */ BindingAdapter this$0;

        @Nullable
        private ViewBinding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BindingViewHolder(@NotNull BindingAdapter this$0, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = this$0;
            Context context = this$0.context;
            Intrinsics.checkNotNull(context);
            this.context = context;
            this.adapter = this$0;
            for (final Map.Entry entry : this$0.clickListeners.entrySet()) {
                View viewFindViewById = this.itemView.findViewById(((Number) entry.getKey()).intValue());
                if (viewFindViewById != null) {
                    if (((Boolean) ((Pair) entry.getValue()).getSecond()).booleanValue()) {
                        final BindingAdapter bindingAdapter = this.this$0;
                        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.drake.brv.I1I
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                BindingAdapter.BindingViewHolder.m4334_init_$lambda0(entry, bindingAdapter, this, view);
                            }
                        });
                    } else {
                        long debounceClickInterval = this.this$0.getDebounceClickInterval();
                        final BindingAdapter bindingAdapter2 = this.this$0;
                        OnDebounceClickListenerKt.setOnDebounceClickListener(viewFindViewById, debounceClickInterval, new Function1<View, Unit>() { // from class: com.drake.brv.BindingAdapter.BindingViewHolder.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                                invoke2(view);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull View setOnDebounceClickListener) {
                                Intrinsics.checkNotNullParameter(setOnDebounceClickListener, "$this$setOnDebounceClickListener");
                                Function2<BindingViewHolder, Integer, Unit> first = entry.getValue().getFirst();
                                if (first == null) {
                                    first = bindingAdapter2.onClick;
                                }
                                if (first == null) {
                                    return;
                                }
                                first.invoke(this, Integer.valueOf(setOnDebounceClickListener.getId()));
                            }
                        });
                    }
                }
            }
            for (final Map.Entry entry2 : this.this$0.longClickListeners.entrySet()) {
                View viewFindViewById2 = this.itemView.findViewById(((Number) entry2.getKey()).intValue());
                if (viewFindViewById2 != null) {
                    final BindingAdapter bindingAdapter3 = this.this$0;
                    viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.drake.brv.I丨L
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return BindingAdapter.BindingViewHolder.m4335_init_$lambda1(entry2, bindingAdapter3, this, view);
                        }
                    });
                }
            }
        }

        @PublishedApi
        public static /* synthetic */ void getViewBinding$annotations() {
        }

        public final /* synthetic */ <B extends ViewBinding> B getBinding() throws IllegalAccessException, InvocationTargetException {
            if (getViewBinding() != null) {
                B b = (B) getViewBinding();
                Intrinsics.reifiedOperationMarker(1, "B");
                return b;
            }
            Intrinsics.reifiedOperationMarker(4, "B");
            Object objInvoke = ViewBinding.class.getMethod("bind", View.class).invoke(null, this.itemView);
            Intrinsics.reifiedOperationMarker(1, "B");
            B b2 = (B) objInvoke;
            setViewBinding(b2);
            return b2;
        }

        public final /* synthetic */ <B extends ViewBinding> B getBindingOrNull() throws IllegalAccessException {
            if (getViewBinding() != null) {
                B b = (B) getViewBinding();
                Intrinsics.reifiedOperationMarker(2, "B");
                return b;
            }
            try {
                Intrinsics.reifiedOperationMarker(4, "B");
                Object objInvoke = ViewBinding.class.getMethod("bind", View.class).invoke(null, this.itemView);
                Intrinsics.reifiedOperationMarker(2, "B");
                B b2 = (B) objInvoke;
                setViewBinding(b2);
                return b2;
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
        public static final void m4334_init_$lambda0(Map.Entry clickListener, BindingAdapter this$0, BindingViewHolder this$1, View view) {
            Intrinsics.checkNotNullParameter(clickListener, "$clickListener");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Function2 function2 = (Function2) ((Pair) clickListener.getValue()).getFirst();
            if (function2 == null) {
                function2 = this$0.onClick;
            }
            if (function2 == null) {
                return;
            }
            function2.invoke(this$1, Integer.valueOf(view.getId()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
        public static final boolean m4335_init_$lambda1(Map.Entry longClickListener, BindingAdapter this$0, BindingViewHolder this$1, View view) {
            Intrinsics.checkNotNullParameter(longClickListener, "$longClickListener");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Function2 function2 = (Function2) longClickListener.getValue();
            if (function2 == null) {
                function2 = this$0.onLongClick;
            }
            if (function2 == null) {
                return true;
            }
            function2.invoke(this$1, Integer.valueOf(view.getId()));
            return true;
        }

        public static /* synthetic */ int collapse$default(BindingViewHolder bindingViewHolder, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            return bindingViewHolder.collapse(i);
        }

        public static /* synthetic */ int expand$default(BindingViewHolder bindingViewHolder, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = false;
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return bindingViewHolder.expand(z, i);
        }

        public static /* synthetic */ int expandOrCollapse$default(BindingViewHolder bindingViewHolder, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z = false;
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return bindingViewHolder.expandOrCollapse(z, i);
        }

        public final void bind$brv_release(@NotNull Object model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this._data = model;
            List<OnBindViewHolderListener> onBindViewHolders = this.this$0.getOnBindViewHolders();
            BindingAdapter bindingAdapter = this.this$0;
            for (OnBindViewHolderListener onBindViewHolderListener : onBindViewHolders) {
                RecyclerView rv = bindingAdapter.getRv();
                Intrinsics.checkNotNull(rv);
                onBindViewHolderListener.onBindViewHolder(rv, getAdapter(), this, getAdapterPosition());
            }
            if (model instanceof ItemPosition) {
                ((ItemPosition) model).setItemPosition(getModelPosition());
            }
            if (model instanceof ItemBind) {
                ((ItemBind) model).onBind(this);
            }
            Function1 function1 = this.this$0.onBind;
            if (function1 != null) {
                function1.invoke(this);
            }
            ViewBinding viewBinding = this.viewBinding;
            if (BindingAdapter.INSTANCE.getDataBindingEnable() && (viewBinding instanceof ViewDataBinding)) {
                try {
                    ((ViewDataBinding) viewBinding).setVariable(this.this$0.getModelId(), model);
                    ((ViewDataBinding) viewBinding).executePendingBindings();
                } catch (Exception unused) {
                    this.context.getResources().getResourceEntryName(getItemViewType());
                }
            }
        }

        @Nullable
        public final BindingViewHolder findParentViewHolder() {
            RecyclerView rv = this.this$0.getRv();
            RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = rv == null ? null : rv.findViewHolderForLayoutPosition(findParentPosition());
            if (viewHolderFindViewHolderForLayoutPosition instanceof BindingViewHolder) {
                return (BindingViewHolder) viewHolderFindViewHolderForLayoutPosition;
            }
            return null;
        }

        public final <V extends View> V findView(@IdRes int id) {
            return (V) this.itemView.findViewById(id);
        }

        @NotNull
        public final BindingAdapter getAdapter() {
            return this.adapter;
        }

        @NotNull
        public final Context getContext() {
            return this.context;
        }

        @Nullable
        public final Object getTag() {
            return this.tag;
        }

        @Nullable
        public final ViewBinding getViewBinding() {
            return this.viewBinding;
        }

        @NotNull
        public final Object get_data() {
            Object obj = this._data;
            if (obj != null) {
                return obj;
            }
            Intrinsics.throwUninitializedPropertyAccessException("_data");
            return Unit.INSTANCE;
        }

        public final void setContext(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "<set-?>");
            this.context = context;
        }

        public final void setTag(@Nullable Object obj) {
            this.tag = obj;
        }

        public final void setViewBinding(@Nullable ViewBinding viewBinding) {
            this.viewBinding = viewBinding;
        }

        public final int collapse(@IntRange(from = -1) int depth) {
            int bindingAdapterPosition;
            Object obj = get_data();
            if (!(obj instanceof ItemExpand)) {
                obj = null;
            }
            ItemExpand itemExpand = (ItemExpand) obj;
            if (itemExpand == null || !itemExpand.getItemExpand()) {
                return 0;
            }
            if (getBindingAdapterPosition() == -1) {
                bindingAdapterPosition = getLayoutPosition();
            } else {
                bindingAdapterPosition = getBindingAdapterPosition();
            }
            Function2 function2 = this.this$0.onExpand;
            if (function2 != null) {
                function2.invoke(this, Boolean.FALSE);
            }
            List<Object> itemSublist = itemExpand.getItemSublist();
            itemExpand.setItemExpand(false);
            List<Object> list = itemSublist;
            if (list != null && !list.isEmpty()) {
                List listFlat = this.this$0.flat(new ArrayList(list), Boolean.FALSE, depth);
                List<Object> models = this.this$0.getModels();
                if (models != null) {
                    int i = bindingAdapterPosition + 1;
                    TypeIntrinsics.asMutableList(models).subList(i - this.this$0.getHeaderCount(), (i - this.this$0.getHeaderCount()) + listFlat.size()).clear();
                    if (this.this$0.getExpandAnimationEnabled()) {
                        this.this$0.notifyItemChanged(bindingAdapterPosition, itemExpand);
                        this.this$0.notifyItemRangeRemoved(i, listFlat.size());
                    } else {
                        this.this$0.notifyDataSetChanged();
                    }
                    return listFlat.size();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
            }
            this.this$0.notifyItemChanged(bindingAdapterPosition, itemExpand);
            return 0;
        }

        public final int expand(boolean scrollTop, @IntRange(from = -1) int depth) {
            int bindingAdapterPosition;
            RecyclerView rv;
            Object obj = get_data();
            LinearLayoutManager linearLayoutManager = null;
            if (!(obj instanceof ItemExpand)) {
                obj = null;
            }
            ItemExpand itemExpand = (ItemExpand) obj;
            if (itemExpand == null || itemExpand.getItemExpand()) {
                return 0;
            }
            if (getBindingAdapterPosition() == -1) {
                bindingAdapterPosition = getLayoutPosition();
            } else {
                bindingAdapterPosition = getBindingAdapterPosition();
            }
            if (this.this$0.getSingleExpandMode() && this.this$0.previousExpandPosition != -1 && findParentPosition() != this.this$0.previousExpandPosition) {
                int iCollapse$default = BindingAdapter.collapse$default(this.adapter, this.this$0.previousExpandPosition, 0, 2, null);
                if (bindingAdapterPosition > this.this$0.previousExpandPosition) {
                    bindingAdapterPosition -= iCollapse$default;
                }
            }
            Function2 function2 = this.this$0.onExpand;
            if (function2 != null) {
                function2.invoke(this, Boolean.TRUE);
            }
            List<Object> itemSublist = itemExpand.getItemSublist();
            itemExpand.setItemExpand(true);
            this.this$0.previousExpandPosition = bindingAdapterPosition;
            List<Object> list = itemSublist;
            if (list != null && !list.isEmpty()) {
                List listFlat = this.this$0.flat(new ArrayList(list), Boolean.TRUE, depth);
                List<Object> models = this.this$0.getModels();
                if (models != null) {
                    int i = bindingAdapterPosition + 1;
                    TypeIntrinsics.asMutableList(models).addAll(i - this.this$0.getHeaderCount(), listFlat);
                    if (this.this$0.getExpandAnimationEnabled()) {
                        this.this$0.notifyItemChanged(bindingAdapterPosition, itemExpand);
                        this.this$0.notifyItemRangeInserted(i, listFlat.size());
                    } else {
                        this.this$0.notifyDataSetChanged();
                    }
                    if (scrollTop && (rv = this.this$0.getRv()) != null) {
                        rv.scrollToPosition(bindingAdapterPosition);
                        RecyclerView.LayoutManager layoutManager = rv.getLayoutManager();
                        if (layoutManager instanceof LinearLayoutManager) {
                            linearLayoutManager = (LinearLayoutManager) layoutManager;
                        }
                        if (linearLayoutManager != null) {
                            linearLayoutManager.scrollToPositionWithOffset(bindingAdapterPosition, 0);
                        }
                    }
                    return listFlat.size();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
            }
            this.this$0.notifyItemChanged(bindingAdapterPosition);
            return 0;
        }

        public final int expandOrCollapse(boolean scrollTop, @IntRange(from = -1) int depth) {
            Object obj = get_data();
            if (!(obj instanceof ItemExpand)) {
                obj = null;
            }
            ItemExpand itemExpand = (ItemExpand) obj;
            if (itemExpand != null) {
                if (itemExpand.getItemExpand()) {
                    return collapse(depth);
                }
                return expand(scrollTop, depth);
            }
            return 0;
        }

        public final int findParentPosition() {
            Object orNull;
            List<Object> itemSublist;
            int layoutPosition = getLayoutPosition() - 1;
            if (layoutPosition < 0) {
                return -1;
            }
            while (true) {
                int i = layoutPosition - 1;
                List<Object> models = this.this$0.getModels();
                if (models == null) {
                    orNull = null;
                } else {
                    orNull = CollectionsKt.getOrNull(models, layoutPosition);
                }
                if (orNull != null) {
                    if ((orNull instanceof ItemExpand) && (itemSublist = ((ItemExpand) orNull).getItemSublist()) != null && itemSublist.contains(get_data())) {
                        return layoutPosition;
                    }
                    if (i >= 0) {
                        layoutPosition = i;
                    } else {
                        return -1;
                    }
                } else {
                    return -1;
                }
            }
        }

        public final <M> M getModel() {
            return (M) get_data();
        }

        public final /* synthetic */ <M> M getModelOrNull() {
            M m = (M) get_data();
            Intrinsics.reifiedOperationMarker(2, "M");
            return m;
        }

        public final int getModelPosition() {
            return getLayoutPosition() - this.this$0.getHeaderCount();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BindingViewHolder(@NotNull BindingAdapter this$0, ViewDataBinding viewBinding) {
            super(viewBinding.getRoot());
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            this.this$0 = this$0;
            Context context = this$0.context;
            Intrinsics.checkNotNull(context);
            this.context = context;
            this.adapter = this$0;
            for (final Map.Entry entry : this$0.clickListeners.entrySet()) {
                View viewFindViewById = this.itemView.findViewById(((Number) entry.getKey()).intValue());
                if (viewFindViewById != null) {
                    if (((Boolean) ((Pair) entry.getValue()).getSecond()).booleanValue()) {
                        final BindingAdapter bindingAdapter = this.this$0;
                        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.drake.brv.I1I
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                BindingAdapter.BindingViewHolder.m4334_init_$lambda0(entry, bindingAdapter, this, view);
                            }
                        });
                    } else {
                        long debounceClickInterval = this.this$0.getDebounceClickInterval();
                        final BindingAdapter bindingAdapter2 = this.this$0;
                        OnDebounceClickListenerKt.setOnDebounceClickListener(viewFindViewById, debounceClickInterval, new Function1<View, Unit>() { // from class: com.drake.brv.BindingAdapter.BindingViewHolder.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                                invoke2(view);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull View setOnDebounceClickListener) {
                                Intrinsics.checkNotNullParameter(setOnDebounceClickListener, "$this$setOnDebounceClickListener");
                                Function2<BindingViewHolder, Integer, Unit> first = entry.getValue().getFirst();
                                if (first == null) {
                                    first = bindingAdapter2.onClick;
                                }
                                if (first == null) {
                                    return;
                                }
                                first.invoke(this, Integer.valueOf(setOnDebounceClickListener.getId()));
                            }
                        });
                    }
                }
            }
            for (final Map.Entry entry2 : this.this$0.longClickListeners.entrySet()) {
                View viewFindViewById2 = this.itemView.findViewById(((Number) entry2.getKey()).intValue());
                if (viewFindViewById2 != null) {
                    final BindingAdapter bindingAdapter3 = this.this$0;
                    viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.drake.brv.I丨L
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return BindingAdapter.BindingViewHolder.m4335_init_$lambda1(entry2, bindingAdapter3, this, view);
                        }
                    });
                }
            }
            this.viewBinding = viewBinding;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/drake/brv/BindingAdapter$Companion;", "", "()V", "dataBindingEnable", "", "getDataBindingEnable", "()Z", "dataBindingEnable$delegate", "Lkotlin/Lazy;", "brv_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean getDataBindingEnable() {
            return ((Boolean) BindingAdapter.dataBindingEnable$delegate.getValue()).booleanValue();
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AnimationType.values().length];
            iArr[AnimationType.ALPHA.ordinal()] = 1;
            iArr[AnimationType.SCALE.ordinal()] = 2;
            iArr[AnimationType.SLIDE_BOTTOM.ordinal()] = 3;
            iArr[AnimationType.SLIDE_LEFT.ordinal()] = 4;
            iArr[AnimationType.SLIDE_RIGHT.ordinal()] = 5;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final void addFooter(@Nullable Object model, @IntRange(from = -1) int index, boolean animation) {
        if (index == -1) {
            TypeIntrinsics.asMutableList(this.footers).add(model);
            if (animation) {
                notifyItemInserted(getItemCount());
            }
        } else if (index <= getFooterCount()) {
            TypeIntrinsics.asMutableList(this.footers).add(index, model);
            if (animation) {
                notifyItemInserted(getHeaderCount() + getModelCount() + index);
            }
        }
        if (animation) {
            return;
        }
        notifyDataSetChanged();
    }

    public final void addHeader(@Nullable Object model, @IntRange(from = -1) int index, boolean animation) {
        if (index == -1) {
            TypeIntrinsics.asMutableList(this.headers).add(0, model);
            if (animation) {
                notifyItemInserted(0);
            }
        } else if (index <= getHeaderCount()) {
            TypeIntrinsics.asMutableList(this.headers).add(index, model);
            if (animation) {
                notifyItemInserted(index);
            }
        }
        if (animation) {
            return;
        }
        notifyDataSetChanged();
    }

    public final void addModels(@Nullable List<? extends Object> models, boolean animation, @IntRange(from = -1) int index) {
        int size;
        BindingAdapter bindingAdapter;
        List<? extends Object> list = models;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<? extends Object> mutableList = models instanceof ArrayList ? models : CollectionsKt.toMutableList((Collection) list);
        if (getModels() == null) {
            setModels(flat$default(this, mutableList, null, 0, 6, null));
            notifyDataSetChanged();
            return;
        }
        List<Object> models2 = getModels();
        if (models2 != null && models2.isEmpty()) {
            List<Object> models3 = getModels();
            if (!TypeIntrinsics.isMutableList(models3)) {
                models3 = null;
            }
            if (models3 == null) {
                return;
            }
            models3.addAll(flat$default(this, mutableList, null, 0, 6, null));
            notifyDataSetChanged();
            return;
        }
        List<Object> models4 = getModels();
        if (models4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any?>");
        }
        List listAsMutableList = TypeIntrinsics.asMutableList(models4);
        int headerCount = getHeaderCount();
        if (index == -1 || listAsMutableList.size() < index) {
            size = listAsMutableList.size() + headerCount;
            bindingAdapter = this;
            listAsMutableList.addAll(flat$default(bindingAdapter, mutableList, null, 0, 6, null));
        } else {
            if (!this.checkedPosition.isEmpty()) {
                int size2 = models.size();
                ListIterator<Integer> listIterator = this.checkedPosition.listIterator();
                while (listIterator.hasNext()) {
                    listIterator.set(Integer.valueOf(listIterator.next().intValue() + size2));
                }
            }
            size = headerCount + index;
            listAsMutableList.addAll(index, flat$default(this, mutableList, null, 0, 6, null));
            bindingAdapter = this;
        }
        if (!animation) {
            notifyDataSetChanged();
            return;
        }
        notifyItemRangeInserted(size, mutableList.size());
        RecyclerView recyclerView = bindingAdapter.rv;
        if (recyclerView == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: com.drake.brv.IL1Iii
            @Override // java.lang.Runnable
            public final void run() {
                BindingAdapter.m4332addModels$lambda8(this.f4652ill);
            }
        });
    }

    public final /* synthetic */ <M> void addType(@LayoutRes final int layout) {
        Intrinsics.reifiedOperationMarker(4, "M");
        if (Modifier.isInterface(Object.class.getModifiers())) {
            Map<KType, Function2<Object, Integer, Integer>> interfacePool = getInterfacePool();
            Intrinsics.reifiedOperationMarker(6, "M");
            interfacePool.put(null, new Function2<Object, Integer, Integer>() { // from class: com.drake.brv.BindingAdapter.addType.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(layout);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        } else {
            Map<KType, Function2<Object, Integer, Integer>> typePool = getTypePool();
            Intrinsics.reifiedOperationMarker(6, "M");
            typePool.put(null, new Function2<Object, Integer, Integer>() { // from class: com.drake.brv.BindingAdapter.addType.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @NotNull
                public final Integer invoke(@NotNull Object obj, int i) {
                    Intrinsics.checkNotNullParameter(obj, "$this$null");
                    return Integer.valueOf(layout);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(Object obj, Integer num) {
                    return invoke(obj, num.intValue());
                }
            });
        }
    }

    public final void checkedAll(boolean checked) {
        int i = 0;
        if (!checked) {
            int itemCount = getItemCount();
            int i2 = 0;
            while (i2 < itemCount) {
                int i3 = i2 + 1;
                if (this.checkedPosition.contains(Integer.valueOf(i2))) {
                    setChecked(i2, false);
                }
                i2 = i3;
            }
            return;
        }
        if (this.singleMode) {
            return;
        }
        int itemCount2 = getItemCount();
        while (i < itemCount2) {
            int i4 = i + 1;
            if (!this.checkedPosition.contains(Integer.valueOf(i))) {
                setChecked(i, true);
            }
            i = i4;
        }
    }

    public final void onClick(@IdRes @NotNull int[] id, @NotNull Function2<? super BindingViewHolder, ? super Integer, Unit> block) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(block, "block");
        int length = id.length;
        int i = 0;
        while (i < length) {
            int i2 = id[i];
            i++;
            this.clickListeners.put(Integer.valueOf(i2), new Pair<>(block, Boolean.FALSE));
        }
        this.onClick = block;
    }

    public final void onFastClick(@IdRes @NotNull int[] id, @NotNull Function2<? super BindingViewHolder, ? super Integer, Unit> block) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(block, "block");
        int length = id.length;
        int i = 0;
        while (i < length) {
            int i2 = id[i];
            i++;
            this.clickListeners.put(Integer.valueOf(i2), new Pair<>(block, Boolean.TRUE));
        }
        this.onClick = block;
    }

    public final void onLongClick(@IdRes @NotNull int[] id, @NotNull Function2<? super BindingViewHolder, ? super Integer, Unit> block) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(block, "block");
        int length = id.length;
        int i = 0;
        while (i < length) {
            int i2 = id[i];
            i++;
            this.longClickListeners.put(Integer.valueOf(i2), block);
        }
        this.onLongClick = block;
    }

    public final void setAnimation(@NotNull ItemAnimation itemAnimation) {
        Intrinsics.checkNotNullParameter(itemAnimation, "itemAnimation");
        this.animationEnabled = true;
        this.itemAnimation = itemAnimation;
    }

    public final void toggle() {
        Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> function3 = this.onToggle;
        if (function3 == null) {
            return;
        }
        this.toggleMode = !getToggleMode();
        int itemCount = getItemCount();
        int i = 0;
        while (i < itemCount) {
            int i2 = i + 1;
            if (i != getItemCount() - 1) {
                function3.invoke(Integer.valueOf(i), Boolean.valueOf(getToggleMode()), Boolean.FALSE);
            } else {
                function3.invoke(Integer.valueOf(i), Boolean.valueOf(getToggleMode()), Boolean.TRUE);
            }
            i = i2;
        }
    }

    public static /* synthetic */ void addFooter$default(BindingAdapter bindingAdapter, Object obj, int i, boolean z, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addFooter");
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        bindingAdapter.addFooter(obj, i, z);
    }

    public static /* synthetic */ void addHeader$default(BindingAdapter bindingAdapter, Object obj, int i, boolean z, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addHeader");
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        bindingAdapter.addHeader(obj, i, z);
    }

    public static /* synthetic */ void addModels$default(BindingAdapter bindingAdapter, List list, boolean z, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addModels");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            i = -1;
        }
        bindingAdapter.addModels(list, z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addModels$lambda-8, reason: not valid java name */
    public static final void m4332addModels$lambda8(BindingAdapter this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RecyclerView recyclerView = this$0.rv;
        if (recyclerView == null) {
            return;
        }
        recyclerView.invalidateItemDecorations();
    }

    public static /* synthetic */ void checkedAll$default(BindingAdapter bindingAdapter, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkedAll");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        bindingAdapter.checkedAll(z);
    }

    public static /* synthetic */ void clearFooter$default(BindingAdapter bindingAdapter, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearFooter");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        bindingAdapter.clearFooter(z);
    }

    public static /* synthetic */ void clearHeader$default(BindingAdapter bindingAdapter, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearHeader");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        bindingAdapter.clearHeader(z);
    }

    public static /* synthetic */ int collapse$default(BindingAdapter bindingAdapter, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return bindingAdapter.collapse(i, i2);
    }

    public static /* synthetic */ int expand$default(BindingAdapter bindingAdapter, int i, boolean z, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
        }
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return bindingAdapter.expand(i, z, i2);
    }

    public static /* synthetic */ int expandOrCollapse$default(BindingAdapter bindingAdapter, int i, boolean z, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandOrCollapse");
        }
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return bindingAdapter.expandOrCollapse(i, z, i2);
    }

    public static /* synthetic */ List flat$default(BindingAdapter bindingAdapter, List list, Boolean bool, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flat");
        }
        if ((i2 & 2) != 0) {
            bool = null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return bindingAdapter.flat(list, bool, i);
    }

    private final BindingViewHolder getBindViewHolder(int position) {
        RecyclerView recyclerView = this.rv;
        if (recyclerView == null) {
            return null;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(position);
        BindingViewHolder bindingViewHolder = viewHolderFindViewHolderForLayoutPosition instanceof BindingViewHolder ? (BindingViewHolder) viewHolderFindViewHolderForLayoutPosition : null;
        if (bindingViewHolder != null) {
            return bindingViewHolder;
        }
        try {
            RecyclerView.ViewHolder viewHolderCreateViewHolder = createViewHolder(recyclerView, getItemViewType(position));
            Intrinsics.checkNotNullExpressionValue(viewHolderCreateViewHolder, "createViewHolder(rv, getItemViewType(position))");
            BindingViewHolder bindingViewHolder2 = (BindingViewHolder) viewHolderCreateViewHolder;
            bindViewHolder(bindingViewHolder2, position);
            return bindingViewHolder2;
        } catch (Exception unused) {
            return null;
        }
    }

    private final int getCheckableCount() {
        int i = 0;
        if (this.checkableItemTypeList == null) {
            List<Object> models = getModels();
            if (models == null) {
                return 0;
            }
            return models.size();
        }
        int itemCount = getItemCount();
        int i2 = 0;
        while (i < itemCount) {
            int i3 = i + 1;
            List<Integer> list = this.checkableItemTypeList;
            Intrinsics.checkNotNull(list);
            if (list.contains(Integer.valueOf(getItemViewType(i)))) {
                i2++;
            }
            i = i3;
        }
        return i2;
    }

    public static /* synthetic */ void removeFooter$default(BindingAdapter bindingAdapter, Object obj, boolean z, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFooter");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        bindingAdapter.removeFooter(obj, z);
    }

    public static /* synthetic */ void removeFooterAt$default(BindingAdapter bindingAdapter, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFooterAt");
        }
        if ((i2 & 1) != 0) {
            i = -1;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        bindingAdapter.removeFooterAt(i, z);
    }

    public static /* synthetic */ void removeHeader$default(BindingAdapter bindingAdapter, Object obj, boolean z, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeHeader");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        bindingAdapter.removeHeader(obj, z);
    }

    public static /* synthetic */ void removeHeaderAt$default(BindingAdapter bindingAdapter, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeHeaderAt");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        bindingAdapter.removeHeaderAt(i, z);
    }

    public static /* synthetic */ void setDifferModels$default(BindingAdapter bindingAdapter, List list, boolean z, Runnable runnable, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDifferModels");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            runnable = null;
        }
        bindingAdapter.setDifferModels(list, z, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setDifferModels$lambda-2, reason: not valid java name */
    public static final void m4333setDifferModels$lambda2(DiffUtil.DiffResult diffResult, BindingAdapter this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(diffResult, "$diffResult");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        diffResult.dispatchUpdatesTo(this$0);
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ <M> void addInterfaceType(Function2<Object, ? super Integer, Integer> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Map<KType, Function2<Object, Integer, Integer>> interfacePool = getInterfacePool();
        Intrinsics.reifiedOperationMarker(6, "M");
        interfacePool.put(null, block);
    }

    public final void checkedReverse() {
        if (this.singleMode) {
            return;
        }
        int itemCount = getItemCount();
        int i = 0;
        while (i < itemCount) {
            int i2 = i + 1;
            if (this.checkedPosition.contains(Integer.valueOf(i))) {
                setChecked(i, false);
            } else {
                setChecked(i, true);
            }
            i = i2;
        }
    }

    public final void checkedSwitch(@IntRange(from = 0) int position) {
        if (this.checkedPosition.contains(Integer.valueOf(position))) {
            setChecked(position, false);
        } else {
            setChecked(position, true);
        }
    }

    public final void clearFooter(boolean animation) {
        if (this.footers.isEmpty()) {
            return;
        }
        int footerCount = getFooterCount();
        TypeIntrinsics.asMutableList(this.footers).clear();
        if (animation) {
            notifyItemRangeRemoved(getHeaderCount() + getModelCount(), getItemCount() + footerCount);
        } else {
            notifyDataSetChanged();
        }
    }

    public final void clearHeader(boolean animation) {
        if (this.headers.isEmpty()) {
            return;
        }
        int headerCount = getHeaderCount();
        TypeIntrinsics.asMutableList(this.headers).clear();
        if (animation) {
            notifyItemRangeRemoved(0, headerCount);
        } else {
            notifyDataSetChanged();
        }
    }

    public final boolean getAnimationEnabled() {
        return this.animationEnabled;
    }

    public final boolean getAnimationRepeat() {
        return this.animationRepeat;
    }

    public final int getCheckedCount() {
        return this.checkedPosition.size();
    }

    @NotNull
    public final <M> List<M> getCheckedModels() {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.checkedPosition.iterator();
        while (it.hasNext()) {
            arrayList.add(getModel(it.next().intValue()));
        }
        return arrayList;
    }

    @NotNull
    public final List<Integer> getCheckedPosition() {
        return this.checkedPosition;
    }

    public final long getDebounceClickInterval() {
        return this.debounceClickInterval;
    }

    public final boolean getExpandAnimationEnabled() {
        return this.expandAnimationEnabled;
    }

    public final int getFooterCount() {
        return this.footers.size();
    }

    @NotNull
    public final List<Object> getFooters() {
        return this.footers;
    }

    public final int getHeaderCount() {
        return this.headers.size();
    }

    @NotNull
    public final List<Object> getHeaders() {
        return this.headers;
    }

    public final boolean getHoverEnabled() {
        return this.hoverEnabled;
    }

    @NotNull
    public final Map<KType, Function2<Object, Integer, Integer>> getInterfacePool() {
        return this.interfacePool;
    }

    @NotNull
    public final ItemDifferCallback getItemDifferCallback() {
        return this.itemDifferCallback;
    }

    @Nullable
    public final ItemTouchHelper getItemTouchHelper() {
        return this.itemTouchHelper;
    }

    public final int getModelId() {
        return this.modelId;
    }

    @Nullable
    public final List<Object> getModels() {
        return this._data;
    }

    @NotNull
    public final List<Object> getMutable() {
        if (this._data == null) {
            this._data = new ArrayList();
        }
        List<Object> list = this._data;
        if (list != null) {
            return (ArrayList) list;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
    }

    @NotNull
    public final List<OnBindViewHolderListener> getOnBindViewHolders() {
        return this.onBindViewHolders;
    }

    @Nullable
    public final OnHoverAttachListener getOnHoverAttachListener() {
        return this.onHoverAttachListener;
    }

    @Nullable
    public final RecyclerView getRv() {
        return this.rv;
    }

    public final boolean getSingleExpandMode() {
        return this.singleExpandMode;
    }

    public final boolean getSingleMode() {
        return this.singleMode;
    }

    public final boolean getToggleMode() {
        return this.toggleMode;
    }

    @NotNull
    public final Map<KType, Function2<Object, Integer, Integer>> getTypePool() {
        return this.typePool;
    }

    @Nullable
    public final List<Object> get_data() {
        return this._data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.rv = recyclerView;
        if (this.context == null) {
            this.context = recyclerView.getContext();
        }
        ItemTouchHelper itemTouchHelper = this.itemTouchHelper;
        if (itemTouchHelper == null) {
            return;
        }
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

    public final void onBind(@NotNull Function1<? super BindingViewHolder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onBind = block;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((BindingViewHolder) viewHolder, i, (List<Object>) list);
    }

    public final void onChecked(@NotNull Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onChecked = block;
    }

    public final void onCreate(@NotNull Function2<? super BindingViewHolder, ? super Integer, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onCreate = block;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public BindingViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        ViewDataBinding viewDataBindingBind;
        BindingViewHolder bindingViewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(viewType, parent, false);
        if (INSTANCE.getDataBindingEnable()) {
            try {
                viewDataBindingBind = DataBindingUtil.bind(itemView);
            } catch (Throwable unused) {
                viewDataBindingBind = null;
            }
            if (viewDataBindingBind == null) {
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                bindingViewHolder = new BindingViewHolder(this, itemView);
            } else {
                bindingViewHolder = new BindingViewHolder(this, viewDataBindingBind);
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            bindingViewHolder = new BindingViewHolder(this, itemView);
        }
        RecyclerViewUtils.setItemViewType(bindingViewHolder, viewType);
        Function2<? super BindingViewHolder, ? super Integer, Unit> function2 = this.onCreate;
        if (function2 != null) {
            function2.invoke(bindingViewHolder, Integer.valueOf(viewType));
        }
        return bindingViewHolder;
    }

    public final void onExpand(@NotNull Function2<? super BindingViewHolder, ? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onExpand = block;
    }

    public final void onPayload(@NotNull Function2<? super BindingViewHolder, ? super List<Object>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onPayload = block;
    }

    public final void onToggle(@NotNull Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.onToggle = block;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NotNull BindingViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int layoutPosition = holder.getLayoutPosition();
        if (this.animationEnabled && (this.animationRepeat || this.lastPosition < layoutPosition)) {
            ItemAnimation itemAnimation = this.itemAnimation;
            View view = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
            itemAnimation.onItemEnterAnimation(view);
            this.lastPosition = layoutPosition;
        }
        Object obj = holder.get_data();
        if (!(obj instanceof ItemAttached)) {
            obj = null;
        }
        ItemAttached itemAttached = (ItemAttached) obj;
        if (itemAttached == null) {
            return;
        }
        itemAttached.onViewAttachedToWindow(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NotNull BindingViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = holder.get_data();
        if (!(obj instanceof ItemAttached)) {
            obj = null;
        }
        ItemAttached itemAttached = (ItemAttached) obj;
        if (itemAttached == null) {
            return;
        }
        itemAttached.onViewDetachedFromWindow(holder);
    }

    public final void setAnimationEnabled(boolean z) {
        this.animationEnabled = z;
    }

    public final void setAnimationRepeat(boolean z) {
        this.animationRepeat = z;
    }

    public final void setCheckableType(@LayoutRes @NotNull int... checkableItemType) {
        Intrinsics.checkNotNullParameter(checkableItemType, "checkableItemType");
        this.checkableItemTypeList = ArraysKt.toMutableList(checkableItemType);
    }

    public final void setChecked(@IntRange(from = 0) int position, boolean checked) {
        if (this.checkedPosition.contains(Integer.valueOf(position)) && checked) {
            return;
        }
        if (checked || this.checkedPosition.contains(Integer.valueOf(position))) {
            int itemViewType = getItemViewType(position);
            List<Integer> list = this.checkableItemTypeList;
            if (!(list == null || list.contains(Integer.valueOf(itemViewType))) || this.onChecked == null) {
                return;
            }
            if (checked) {
                this.checkedPosition.add(Integer.valueOf(position));
            } else {
                this.checkedPosition.remove(Integer.valueOf(position));
            }
            if (this.singleMode && checked && this.checkedPosition.size() > 1) {
                setChecked(this.checkedPosition.get(0).intValue(), false);
            }
            Function3<? super Integer, ? super Boolean, ? super Boolean, Unit> function3 = this.onChecked;
            if (function3 == null) {
                return;
            }
            function3.invoke(Integer.valueOf(position), Boolean.valueOf(checked), Boolean.valueOf(isCheckedAll()));
        }
    }

    public final void setDebounceClickInterval(long j) {
        this.debounceClickInterval = j;
    }

    public final void setDifferModels(@Nullable List<? extends Object> newModels, boolean detectMoves, @Nullable final Runnable commitCallback) {
        List<? extends Object> list;
        BindingAdapter bindingAdapter;
        List<Object> listFlat$default;
        List<Object> list2 = this._data;
        if (newModels instanceof ArrayList) {
            listFlat$default = flat$default(this, newModels, null, 0, 6, null);
            list = newModels;
            bindingAdapter = this;
        } else {
            list = newModels;
            if (list != null) {
                bindingAdapter = this;
                listFlat$default = flat$default(bindingAdapter, CollectionsKt.toMutableList((Collection) list), null, 0, 6, null);
            } else {
                bindingAdapter = this;
                listFlat$default = null;
            }
        }
        bindingAdapter._data = listFlat$default;
        final DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new ProxyDiffCallback(list, list2, bindingAdapter.itemDifferCallback), detectMoves);
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(\n         …    detectMoves\n        )");
        Looper mainLooper = Looper.getMainLooper();
        if (Intrinsics.areEqual(Looper.myLooper(), mainLooper)) {
            diffResultCalculateDiff.dispatchUpdatesTo(this);
            if (commitCallback != null) {
                commitCallback.run();
            }
        } else {
            new Handler(mainLooper).post(new Runnable() { // from class: com.drake.brv.ILil
                @Override // java.lang.Runnable
                public final void run() {
                    BindingAdapter.m4333setDifferModels$lambda2(diffResultCalculateDiff, this, commitCallback);
                }
            });
        }
        bindingAdapter.checkedPosition.clear();
        if (!bindingAdapter.isFirst) {
            bindingAdapter.lastPosition = getItemCount() - 1;
        } else {
            bindingAdapter.lastPosition = -1;
            bindingAdapter.isFirst = false;
        }
    }

    public final void setExpandAnimationEnabled(boolean z) {
        this.expandAnimationEnabled = z;
    }

    public final void setFooters(@NotNull List<? extends Object> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof ArrayList)) {
            value = CollectionsKt.toMutableList((Collection) value);
        }
        this.footers = value;
        notifyDataSetChanged();
        if (!this.isFirst) {
            this.lastPosition = getItemCount() - 1;
        } else {
            this.lastPosition = -1;
            this.isFirst = false;
        }
    }

    public final void setHeaders(@NotNull List<? extends Object> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof ArrayList)) {
            value = CollectionsKt.toMutableList((Collection) value);
        }
        this.headers = value;
        notifyDataSetChanged();
    }

    public final void setHoverEnabled(boolean z) {
        this.hoverEnabled = z;
    }

    public final void setItemDifferCallback(@NotNull ItemDifferCallback itemDifferCallback) {
        Intrinsics.checkNotNullParameter(itemDifferCallback, "<set-?>");
        this.itemDifferCallback = itemDifferCallback;
    }

    public final void setItemTouchHelper(@Nullable ItemTouchHelper itemTouchHelper) {
        if (itemTouchHelper == null) {
            ItemTouchHelper itemTouchHelper2 = this.itemTouchHelper;
            if (itemTouchHelper2 != null) {
                itemTouchHelper2.attachToRecyclerView(null);
            }
        } else {
            itemTouchHelper.attachToRecyclerView(this.rv);
        }
        this.itemTouchHelper = itemTouchHelper;
    }

    public final void setModelId(int i) {
        this.modelId = i;
    }

    public final void setModels(@Nullable List<? extends Object> list) {
        BindingAdapter bindingAdapter;
        List<Object> listFlat$default;
        if (list instanceof ArrayList) {
            listFlat$default = flat$default(this, list, null, 0, 6, null);
            bindingAdapter = this;
        } else if (list != null) {
            bindingAdapter = this;
            listFlat$default = flat$default(bindingAdapter, CollectionsKt.toMutableList((Collection) list), null, 0, 6, null);
        } else {
            bindingAdapter = this;
            listFlat$default = null;
        }
        bindingAdapter._data = listFlat$default;
        notifyDataSetChanged();
        bindingAdapter.checkedPosition.clear();
        if (!bindingAdapter.isFirst) {
            bindingAdapter.lastPosition = getItemCount() - 1;
        } else {
            bindingAdapter.lastPosition = -1;
            bindingAdapter.isFirst = false;
        }
    }

    public final void setMutable(@NotNull List<Object> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setModels(value);
    }

    public final void setOnBindViewHolders(@NotNull List<OnBindViewHolderListener> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.onBindViewHolders = list;
    }

    public final void setOnHoverAttachListener(@Nullable OnHoverAttachListener onHoverAttachListener) {
        this.onHoverAttachListener = onHoverAttachListener;
    }

    public final void setRv(@Nullable RecyclerView recyclerView) {
        this.rv = recyclerView;
    }

    public final void setSingleExpandMode(boolean z) {
        this.singleExpandMode = z;
    }

    public final void setSingleMode(boolean z) {
        this.singleMode = z;
        int size = this.checkedPosition.size();
        if (!this.singleMode || size <= 1) {
            return;
        }
        int i = size - 1;
        int i2 = 0;
        while (i2 < i) {
            i2++;
            setChecked(this.checkedPosition.get(0).intValue(), false);
        }
    }

    public final void set_data(@Nullable List<Object> list) {
        this._data = list;
    }

    public BindingAdapter() {
        BRV brv = BRV.INSTANCE;
        this.modelId = brv.getModelId();
        this.typePool = new LinkedHashMap();
        this.interfacePool = new LinkedHashMap();
        this.clickListeners = new HashMap<>();
        this.longClickListeners = new HashMap<>();
        this.itemTouchHelper = new ItemTouchHelper(new DefaultItemTouchCallback());
        this.debounceClickInterval = brv.getDebounceClickInterval();
        this.itemAnimation = new AlphaItemAnimation(0.0f, 1, null);
        this.lastPosition = -1;
        this.isFirst = true;
        this.headers = new ArrayList();
        this.footers = new ArrayList();
        this.itemDifferCallback = ItemDifferCallback.INSTANCE;
        this.checkedPosition = new ArrayList();
        this.previousExpandPosition = -1;
        this.expandAnimationEnabled = true;
        this.hoverEnabled = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<java.lang.Object> flat(java.util.List<java.lang.Object> r9, java.lang.Boolean r10, @androidx.annotation.IntRange(from = -1) int r11) {
        /*
            r8 = this;
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto L8
            goto L92
        L8:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            r0.<init>(r1)
            r9.clear()
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = 0
            r3 = r1
        L1a:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L92
            java.lang.Object r4 = r0.next()
            if (r3 == 0) goto L48
            r5 = r9
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L37
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L37
            goto L48
        L37:
            java.util.Iterator r5 = r5.iterator()
        L3b:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L48
            java.lang.Object r6 = r5.next()
            if (r4 != r6) goto L3b
            goto L1a
        L48:
            r9.add(r4)
            boolean r3 = r4 instanceof com.drake.brv.item.ItemExpand
            if (r3 == 0) goto L8e
            com.drake.brv.item.ItemExpand r4 = (com.drake.brv.item.ItemExpand) r4
            r4.setItemGroupPosition(r2)
            if (r10 == 0) goto L64
            if (r11 == 0) goto L64
            boolean r3 = r10.booleanValue()
            r4.setItemExpand(r3)
            if (r11 <= 0) goto L64
            int r3 = r11 + (-1)
            goto L65
        L64:
            r3 = r11
        L65:
            java.util.List r5 = r4.getItemSublist()
            if (r5 != 0) goto L6c
            goto L8c
        L6c:
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L8c
            boolean r4 = r4.getItemExpand()
            if (r4 != 0) goto L7f
            if (r11 == 0) goto L8c
            if (r10 == 0) goto L8c
        L7f:
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r6)
            java.util.List r3 = r8.flat(r4, r10, r3)
            java.util.Collection r3 = (java.util.Collection) r3
            r9.addAll(r3)
        L8c:
            r3 = r5
            goto L8f
        L8e:
            r3 = r1
        L8f:
            int r2 = r2 + 1
            goto L1a
        L92:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.drake.brv.BindingAdapter.flat(java.util.List, java.lang.Boolean, int):java.util.List");
    }

    public final int collapse(@IntRange(from = 0) int position, @IntRange(from = -1) int depth) {
        BindingViewHolder bindViewHolder = getBindViewHolder(position);
        if (bindViewHolder == null) {
            return 0;
        }
        return bindViewHolder.collapse(depth);
    }

    public final int expand(@IntRange(from = 0) int position, boolean scrollTop, @IntRange(from = -1) int depth) {
        BindingViewHolder bindViewHolder = getBindViewHolder(position);
        if (bindViewHolder == null) {
            return 0;
        }
        return bindViewHolder.expand(scrollTop, depth);
    }

    public final int expandOrCollapse(@IntRange(from = 0) int position, boolean scrollTop, @IntRange(from = -1) int depth) {
        BindingViewHolder bindViewHolder = getBindViewHolder(position);
        if (bindViewHolder == null) {
            return 0;
        }
        return bindViewHolder.expandOrCollapse(scrollTop, depth);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return getHeaderCount() + getModelCount() + getFooterCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        ItemStableId itemStableId = null;
        Object obj = null;
        Object obj2 = null;
        Object obj3 = null;
        if (isHeader(position)) {
            Object obj4 = getHeaders().get(position);
            if (obj4 instanceof ItemStableId) {
                obj = obj4;
            }
            itemStableId = (ItemStableId) obj;
        } else if (isFooter(position)) {
            Object obj5 = getFooters().get((position - getHeaderCount()) - getModelCount());
            if (obj5 instanceof ItemStableId) {
                obj2 = obj5;
            }
            itemStableId = (ItemStableId) obj2;
        } else {
            List<Object> models = getModels();
            if (models != null) {
                Object orNull = CollectionsKt.getOrNull(models, position - getHeaderCount());
                if (orNull instanceof ItemStableId) {
                    obj3 = orNull;
                }
                itemStableId = (ItemStableId) obj3;
            }
        }
        if (itemStableId == null) {
            return -1L;
        }
        return itemStableId.getItemId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Integer numInvoke;
        Function2<Object, Integer, Integer> value;
        Integer numInvoke2;
        Function2<Object, Integer, Integer> value2;
        Object model = getModel(position);
        Iterator<Map.Entry<KType, Function2<Object, Integer, Integer>>> it = this.typePool.entrySet().iterator();
        while (true) {
            numInvoke = null;
            if (it.hasNext()) {
                Map.Entry<KType, Function2<Object, Integer, Integer>> next = it.next();
                if (TypeListKt.equalInstance(next.getKey(), model)) {
                    value = next.getValue();
                } else {
                    value = null;
                }
                if (value != null) {
                    break;
                }
            } else {
                value = null;
                break;
            }
        }
        if (value == null) {
            numInvoke2 = null;
        } else {
            numInvoke2 = value.invoke(model, Integer.valueOf(position));
        }
        if (numInvoke2 == null) {
            Iterator<Map.Entry<KType, Function2<Object, Integer, Integer>>> it2 = this.interfacePool.entrySet().iterator();
            while (true) {
                if (it2.hasNext()) {
                    Map.Entry<KType, Function2<Object, Integer, Integer>> next2 = it2.next();
                    if (TypeListKt.isInstance(next2.getKey(), model)) {
                        value2 = next2.getValue();
                    } else {
                        value2 = null;
                    }
                    if (value2 != null) {
                        break;
                    }
                } else {
                    value2 = null;
                    break;
                }
            }
            if (value2 != null) {
                numInvoke = value2.invoke(model, Integer.valueOf(position));
            }
            if (numInvoke != null) {
                return numInvoke.intValue();
            }
            throw new NoSuchPropertyException("Please add item model type : addType<" + ((Object) model.getClass().getName()) + ">(R.layout.item)");
        }
        return numInvoke2.intValue();
    }

    public final <M> M getModel(@IntRange(from = 0) int position) {
        if (isHeader(position)) {
            return (M) this.headers.get(position);
        }
        if (isFooter(position)) {
            return (M) this.footers.get((position - getHeaderCount()) - getModelCount());
        }
        List<Object> models = getModels();
        Intrinsics.checkNotNull(models);
        return (M) models.get(position - getHeaderCount());
    }

    public final int getModelCount() {
        List<Object> models = getModels();
        if (models == null) {
            return 0;
        }
        return models.size();
    }

    public final /* synthetic */ <M> M getModelOrNull(int position) {
        if (isHeader(position)) {
            M m = (M) getHeaders().get(position);
            Intrinsics.reifiedOperationMarker(2, "M");
            return m;
        }
        if (isFooter(position)) {
            M m2 = (M) getFooters().get((position - getHeaderCount()) - getModelCount());
            Intrinsics.reifiedOperationMarker(2, "M");
            return m2;
        }
        List<Object> models = getModels();
        if (models == null) {
            return null;
        }
        M m3 = (M) CollectionsKt.getOrNull(models, position - getHeaderCount());
        Intrinsics.reifiedOperationMarker(2, "M");
        return m3;
    }

    public final boolean isCheckedAll() {
        if (getCheckedCount() == getCheckableCount()) {
            return true;
        }
        return false;
    }

    public final boolean isFooter(@IntRange(from = 0) int position) {
        if (getFooterCount() > 0 && position >= getHeaderCount() + getModelCount() && position < getItemCount()) {
            return true;
        }
        return false;
    }

    public final boolean isHeader(@IntRange(from = 0) int position) {
        if (getHeaderCount() > 0 && position < getHeaderCount()) {
            return true;
        }
        return false;
    }

    public final boolean isHover(int position) {
        ItemHover itemHover = null;
        Object obj = null;
        Object obj2 = null;
        Object obj3 = null;
        if (isHeader(position)) {
            Object obj4 = getHeaders().get(position);
            if (obj4 instanceof ItemHover) {
                obj = obj4;
            }
            itemHover = (ItemHover) obj;
        } else if (isFooter(position)) {
            Object obj5 = getFooters().get((position - getHeaderCount()) - getModelCount());
            if (obj5 instanceof ItemHover) {
                obj2 = obj5;
            }
            itemHover = (ItemHover) obj2;
        } else {
            List<Object> models = getModels();
            if (models != null) {
                Object orNull = CollectionsKt.getOrNull(models, position - getHeaderCount());
                if (orNull instanceof ItemHover) {
                    obj3 = orNull;
                }
                itemHover = (ItemHover) obj3;
            }
        }
        if (itemHover != null && itemHover.getItemHover() && this.hoverEnabled) {
            return true;
        }
        return false;
    }

    public final boolean isModel(@IntRange(from = 0) int position) {
        if (!isHeader(position) && !isFooter(position)) {
            return true;
        }
        return false;
    }

    public final boolean isSameGroup(@IntRange(from = 0) int position, @IntRange(from = 0) int otherPosition) {
        Object orNull;
        Object orNull2;
        int iMin;
        Object orNull3;
        ItemExpand itemExpand;
        List<Object> itemSublist;
        List<Object> itemSublist2;
        List<Object> models = getModels();
        if (models == null) {
            orNull = null;
        } else {
            orNull = CollectionsKt.getOrNull(models, otherPosition);
        }
        if (orNull == null) {
            return false;
        }
        List<Object> models2 = getModels();
        if (models2 == null) {
            orNull2 = null;
        } else {
            orNull2 = CollectionsKt.getOrNull(models2, otherPosition);
        }
        if (orNull2 != null && (iMin = Math.min(position, otherPosition) - 1) >= 0) {
            while (true) {
                int i = iMin - 1;
                List<Object> models3 = getModels();
                if (models3 == null) {
                    orNull3 = null;
                } else {
                    orNull3 = CollectionsKt.getOrNull(models3, iMin);
                }
                if (orNull3 == null) {
                    break;
                }
                if ((orNull3 instanceof ItemExpand) && (itemSublist = (itemExpand = (ItemExpand) orNull3).getItemSublist()) != null && itemSublist.contains(orNull) && (itemSublist2 = itemExpand.getItemSublist()) != null && itemSublist2.contains(orNull2)) {
                    return true;
                }
                if (i < 0) {
                    break;
                }
                iMin = i;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull BindingViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind$brv_release(getModel(position));
    }

    public final void removeFooter(@Nullable Object model, boolean animation) {
        if (getFooterCount() != 0 && this.footers.contains(model)) {
            int headerCount = getHeaderCount() + getModelCount() + this.footers.indexOf(model);
            TypeIntrinsics.asMutableList(this.footers).remove(model);
            if (animation) {
                notifyItemRemoved(headerCount);
            } else {
                notifyDataSetChanged();
            }
        }
    }

    public final void removeFooterAt(@IntRange(from = -1) int index, boolean animation) {
        if (getFooterCount() > 0 && getFooterCount() >= index) {
            if (index == -1) {
                TypeIntrinsics.asMutableList(this.footers).remove(0);
                if (animation) {
                    notifyItemRemoved(getHeaderCount() + getModelCount());
                }
            } else {
                TypeIntrinsics.asMutableList(this.footers).remove(index);
                if (animation) {
                    notifyItemRemoved(getHeaderCount() + getModelCount() + index);
                }
            }
            if (!animation) {
                notifyDataSetChanged();
            }
        }
    }

    public final void removeHeader(@Nullable Object model, boolean animation) {
        if (getHeaderCount() != 0 && this.headers.contains(model)) {
            int iIndexOf = this.headers.indexOf(model);
            TypeIntrinsics.asMutableList(this.headers).remove(model);
            if (animation) {
                notifyItemRemoved(iIndexOf);
            } else {
                notifyDataSetChanged();
            }
        }
    }

    public final void removeHeaderAt(@IntRange(from = 0) int index, boolean animation) {
        if (getHeaderCount() > 0 && getHeaderCount() >= index) {
            TypeIntrinsics.asMutableList(this.headers).remove(index);
            if (animation) {
                notifyItemRemoved(index);
            } else {
                notifyDataSetChanged();
            }
        }
    }

    public final void setAnimation(@NotNull AnimationType animationType) {
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        this.animationEnabled = true;
        int i = WhenMappings.$EnumSwitchMapping$0[animationType.ordinal()];
        if (i == 1) {
            this.itemAnimation = new AlphaItemAnimation(0.0f, 1, null);
            return;
        }
        if (i == 2) {
            this.itemAnimation = new ScaleItemAnimation(0.0f, 1, null);
            return;
        }
        if (i == 3) {
            this.itemAnimation = new SlideBottomItemAnimation();
        } else if (i == 4) {
            this.itemAnimation = new SlideLeftItemAnimation();
        } else {
            if (i != 5) {
                return;
            }
            this.itemAnimation = new SlideRightItemAnimation();
        }
    }

    public final int toModelPosition(int i) {
        return i - getHeaderCount();
    }

    public final /* synthetic */ <M> void addType(Function2<? super M, ? super Integer, Integer> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.reifiedOperationMarker(4, "M");
        if (Modifier.isInterface(Object.class.getModifiers())) {
            Map<KType, Function2<Object, Integer, Integer>> interfacePool = getInterfacePool();
            Intrinsics.reifiedOperationMarker(6, "M");
            interfacePool.put(null, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2));
        } else {
            Map<KType, Function2<Object, Integer, Integer>> typePool = getTypePool();
            Intrinsics.reifiedOperationMarker(6, "M");
            typePool.put(null, (Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2));
        }
    }

    public void onBindViewHolder(@NotNull BindingViewHolder holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (this.onPayload != null && !payloads.isEmpty()) {
            Function2<? super BindingViewHolder, ? super List<Object>, Unit> function2 = this.onPayload;
            if (function2 == null) {
                return;
            }
            function2.invoke(holder, payloads);
            return;
        }
        super.onBindViewHolder(holder, position, payloads);
    }

    public final void onClick(@IdRes int i, @NotNull Function2<? super BindingViewHolder, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickListeners.put(Integer.valueOf(i), new Pair<>(listener, Boolean.FALSE));
    }

    public final void onFastClick(@IdRes int i, @NotNull Function2<? super BindingViewHolder, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickListeners.put(Integer.valueOf(i), new Pair<>(listener, Boolean.TRUE));
    }

    public final void onLongClick(@IdRes int i, @NotNull Function2<? super BindingViewHolder, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.longClickListeners.put(Integer.valueOf(i), listener);
    }

    public final void toggle(boolean toggleMode) {
        if (toggleMode != this.toggleMode) {
            toggle();
        }
    }
}
